package com.mbl.Service.impl;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService implements com.mbl.Service.EmailService {

    @Autowired
    private JavaMailSender javaMailSender;


    /**
     * 发送方邮箱的地址
     */
    @Value("${spring.mail.username}")
    private String fromEmail;

    /**
     * 构建发送邮件验证码的正文
     * @param code 验证码
     * @return 正文
     */
    private String getContent(String code) {
        return String.format("您好！"+
                        "您的验证码是: %s\n\n"+
                        "验证码的有效期是5分钟，请及时使用",
                code
        );
    }

    /**
     * 发送验证码
     * @param to 向谁发送
     * @param code 验证码
     * @return
     */
    @Override
    public boolean sendValCode(String to, String code) {
        // 发送邮件的逻辑

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);

        String subject = "系统验证码";
        String content = getContent(code);

        message.setSubject(subject);
        message.setText(content);
        javaMailSender.send(message);
        log.info("[发送邮件] 验证码 {}  已发送至 {}", code, to);
        return true;
    }

    @Override
    public boolean sendEmail() {
        return false;
    }


}
