package com.project.DoAnThietKe.service;

import com.project.DoAnThietKe.entity.Account;
import com.project.DoAnThietKe.entity.VerificationCode;

import javax.mail.MessagingException;

public interface VerificationCodeService {
    VerificationCode createVerificationCode(String email) throws MessagingException;

    Account verifyCode( String code);
}