package com.project.DoAnThietKe.service;

import com.project.DoAnThietKe.dto.MailInfo;

import javax.mail.MessagingException;

public interface MailerService {
    void send(MailInfo mail) throws MessagingException;

    void queue(MailInfo mail);
}
