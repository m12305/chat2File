package com.mbl.user.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SendCodeRequest {
    @NotNull
    String email;
}
