package com.mbl.Service;

public interface EmailService {

    //向指定用户发送验证码
    boolean sendValCode(String to,String code);

    boolean sendEmail();
}
