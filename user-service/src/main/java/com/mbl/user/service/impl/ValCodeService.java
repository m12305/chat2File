package com.mbl.user.service.impl;


import com.mbl.Service.impl.EmailService;
import com.mbl.Service.impl.RedisService;
import com.mbl.user.entity.UserInfo;
import com.mbl.user.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ValCodeService implements com.mbl.user.service.ValCodeService {

    @Autowired
    private RedisService redisService;

    @Autowired
    private EmailService emailService;
    @Autowired
    private UserMapper userMapper;

    @Override
    public int sendCode(String email) {
        // 1. 生成验证码
        String code = String.valueOf((int) (Math.random() * 900000) + 100000);

        // 2. 发送验证码
        boolean ifSendSuccess = emailService.sendValCode(email, code);

        // 3. 查询数据库的判断逻辑 (根据邮箱去查询users表，存在即为登录，不存在即为注册)
        UserInfo user = userMapper.findByLoginKey(email);

        // 新注册
        if (user == null) {
            user = new UserInfo();
            user.setId(0L);
            user.setUserName(email);
        }

        // 验证码信息写到redis缓存
        redisService.storeVerificationCode(code, user.getId(), user.getUserName());

        if (ifSendSuccess) {
            log.info("[验证码发送成功], 验证码{} 已经发送至{}", code, email);
            return 300;
        } else {
            log.error("[验证码发送失败], 验证码{} 没有发送至{}", code, email);
            return -1;
        }
    }

    @Override
    public boolean verifyCode(String email, String code) {
        return redisService.isCodeValid(code);
    }

    @Override
    public Long getUserId(String code) {
        return redisService.getUserIdByCode(code);
    }

    @Override
    public void remove(String code) {
        redisService.remove(code);
    }
}
