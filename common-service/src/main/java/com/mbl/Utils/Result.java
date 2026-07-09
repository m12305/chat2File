package com.mbl.Utils;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T>{
    private Integer code;

    private String message;

    private T data;

    public enum resultCode {
        SUCCESS(200,"成功"),

        BAD_REQUEST(400, " 请求参数错误"),
        UNAUTHORIZED(401, "未授权"),
        NOT_FOUND(404, "资源不存在"),

        SERVER_ERROR(500, "服务报错"),
        GATEWAY_ERROR(502, "网关报错"),
        SERVER_UNAVAILABLE(503, "服务不可用"),
        ;
        private final Integer code;
        private final String message;

        public Integer getCode(){return code;}
        public String getMessage(){
            return message;
        }

        resultCode(Integer code, String message){
            this.code = code;
            this.message = message;
        }
    }

    public static <T> Result<T> success(String message, T data){
        return new Result<T>(resultCode.SUCCESS.getCode(), message,data);
    }

    public static <T> Result<T> error(resultCode resultCode, String message){
        return new Result<T>(resultCode.getCode(), message,null);
    }

    public static <T> Result<T> badRequest(String message){
        return new Result<T>(resultCode.BAD_REQUEST.getCode(), message,null);
    }

    public static <T> Result<T> severError(String message){
        return new Result<T>(resultCode.SERVER_ERROR.getCode(), message,null);
    }


}
