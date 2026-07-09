package com.mbl.user.service;

import com.mbl.user.dto.request.AuthRequest;
import com.mbl.user.dto.request.ChangePasswordRequest;
import com.mbl.user.dto.response.AuthResponse;
import com.mbl.user.dto.response.ChangePasswordResponse;
import com.mbl.user.dto.response.UserInfoResponse;

public interface UserService {

    AuthResponse auth(AuthRequest authRequest);

    UserInfoResponse getUserInfo(String authorization);

    ChangePasswordResponse changePassword(ChangePasswordRequest request, String token);

    void logout(String authorization);
}
