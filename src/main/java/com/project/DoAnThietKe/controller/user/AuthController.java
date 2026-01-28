package com.project.DoAnThietKe.controller.user;

import com.project.DoAnThietKe.dto.Account.AccountDto;
import com.project.DoAnThietKe.entity.Account;
import com.project.DoAnThietKe.entity.Customer;
import com.project.DoAnThietKe.entity.Role;
import com.project.DoAnThietKe.entity.enumClass.RoleName;
import com.project.DoAnThietKe.exception.ShopApiException;
import com.project.DoAnThietKe.repository.AccountRepository;
import com.project.DoAnThietKe.repository.CustomerRepository;
import com.project.DoAnThietKe.repository.RoleRepository;
import com.project.DoAnThietKe.service.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.mail.MessagingException;
import java.time.LocalDateTime;

@Controller
public class AuthController {

    private final AccountService accountService;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final VerificationCodeService verificationCodeService;

    private final CustomerRepository customerRepository;
    private final RoleRepository roleRepository;

    public AuthController(AccountService accountService, AccountRepository accountRepository, PasswordEncoder passwordEncoder, SessionService sessionService, CookieService cookieService, VerificationCodeService verificationCodeService, CustomerRepository customerRepository, RoleRepository roleRepository) {
        this.accountService = accountService;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
        this.verificationCodeService = verificationCodeService;
        this.customerRepository = customerRepository;
        this.roleRepository = roleRepository;
    }

    @GetMapping("/user-login")
    public String viewLogin(Model model) {

        return "user/login";
    }

    @GetMapping("/forgot-pass")
    public String forgotPass(Model model){

        return "user/forgot-pass";
    }

    @GetMapping("/register")
    public String register(Model model,@ModelAttribute("Account") Account account){
        return "user/register";
    }

    @PostMapping("/register-save")
    @Transactional(rollbackFor = Exception.class)
    public String saveregister(Model model, @Validated @ModelAttribute AccountDto accountDto, RedirectAttributes redirectAttributes) throws MessagingException {
        if (accountDto.getEmail() == null || accountDto.getEmail().isBlank()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng nhập email.");
            return "redirect:/register";
        }
        if (accountDto.getPhoneNumber() == null || accountDto.getPhoneNumber().isBlank()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng nhập số điện thoại.");
            return "redirect:/register";
        }

        Account accountByEmail = accountService.findByEmail(accountDto.getEmail().trim());
        Account accountByPhone = accountRepository.findByCustomer_PhoneNumber(accountDto.getPhoneNumber().trim());

        if (accountByEmail != null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email đã tồn tại !");
            return "redirect:/register";
        }
        if (accountByPhone != null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Số điện thoại " + accountDto.getPhoneNumber() + " đã được đăng ký!");
            return "redirect:/register";
        }

        Role role = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new IllegalStateException("Không tìm thấy vai trò ROLE_USER. Kiểm tra bảng Role có bản ghi name = 'ROLE_USER'."));

        Customer customer;
        if (customerRepository.existsByPhoneNumber(accountDto.getPhoneNumber().trim())) {
            customer = customerRepository.findByPhoneNumber(accountDto.getPhoneNumber().trim());
            customer.setName(accountDto.getName() != null ? accountDto.getName().trim() : "");
        } else {
            customer = new Customer();
            customer.setName(accountDto.getName() != null ? accountDto.getName().trim() : "");
            customer.setPhoneNumber(accountDto.getPhoneNumber().trim());
            Customer customerCurrent = customerRepository.findTopByOrderByIdDesc();
            Long nextCodeAcc = (customerCurrent == null) ? 1 : customerCurrent.getId() + 1;
            customer.setCode("KH" + String.format("%04d", nextCodeAcc));
        }

        Account account = new Account();
        account.setEmail(accountDto.getEmail().trim());
        Account lastAccount = accountRepository.findTopByOrderByIdDesc();
        Long nextCode = (lastAccount == null) ? 1 : lastAccount.getId() + 1;
        account.setCode("TK" + String.format("%04d", nextCode));
        account.setPassword(passwordEncoder.encode(accountDto.getPassword()));
        account.setNonLocked(true);
        account.setRole(role);
        account.setCustomer(customer);
        account.setCreateDate(LocalDateTime.now());

        try {
            customerRepository.save(customer);
            accountService.save(account);
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Đăng ký thất bại: dữ liệu trùng (email/code/số điện thoại) hoặc ràng buộc không thỏa mãn. Vui lòng kiểm tra và thử lại.");
            return "redirect:/register";
        }

        redirectAttributes.addFlashAttribute("success", "Đăng ký tài khoản thành công");
        return "redirect:/user-login";
    }

        @PostMapping("/reset-page")
        public String viewResetPassPage(@RequestParam String email, RedirectAttributes redirectAttributes) throws MessagingException {
            try {
                verificationCodeService.createVerificationCode(email);
            }
            catch (ShopApiException exception) {
                redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
                return "redirect:/forgot-pass";
            }
            return "redirect:/reset-pass";
        }

        @GetMapping("/reset-pass")
        public String viewResetPassPage() {
            return "user/reset-pass";
        }


    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String verificationCode,
                                @RequestParam String newPassword,
                                RedirectAttributes model) {
        // Kiểm tra mã xác nhận và lấy người dùng liên kết
        Account account = verificationCodeService.verifyCode(verificationCode);

        if (account != null) {
            // Đặt lại mật khẩu và xóa mã xác nhận
            accountService.resetPassword(account, newPassword);
            model.addFlashAttribute("success", "Đặt lại mật khẩu thành công");
            return "redirect:/user-login";
        } else {
            // Mã xác nhận không hợp lệ
            model.addFlashAttribute("errorMessage", "Mã xác thực không hợp lệ");
            return "redirect:/reset-pass";
        }
    }
}
