package com.mbl.user.dto.response;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SendCodeResponse {

    @NotNull
    String sendTo;

    long expireTime=60*5;

}
