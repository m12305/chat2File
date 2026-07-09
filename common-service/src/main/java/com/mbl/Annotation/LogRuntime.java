package com.mbl.Annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogRuntime {

    /**
     * 操作描述 用于标识业务的含义   接口名称
     */
    String value() default "";

    /**
     * 是否需要记录请求参数
     */
    boolean logRequest() default false;

    /**
     * 是否需要记录响应参数
     */
    boolean logResponse() default false;

    /**
     * 是否记录接口的调用耗时
     */
    boolean logExecutionTime() default true;
}
