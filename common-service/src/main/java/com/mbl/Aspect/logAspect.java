package com.mbl.Aspect;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.mbl.Annotation.LogRuntime;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
@Slf4j
public class logAspect {

    private final ObjectMapper objectMapper;

    public logAspect(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Around("@annotation(com.mbl.Annotation.LogRuntime)")
    public Object logRuntime(ProceedingJoinPoint joinPoint){

        long startTime = System.currentTimeMillis();
        //获取切点方法签名，包含方法名、参数、返回值类型
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        //通过签名获取具体的 Method 对象
        Method method = signature.getMethod();
        //方法名
        String name = signature.getName();
        LogRuntime logAnnotation = method.getAnnotation(LogRuntime.class);
        String logMsg = logAnnotation.value().isEmpty()?name:logAnnotation.value();

        try {
            Object result = joinPoint.proceed();
            logResponse(logMsg,startTime,logAnnotation.logExecutionTime());
            return result;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 记录响应参数的日志
     * @param logMsg 操作描述
     * @param startTime 起始时间戳
     * @param logTime 是否记录耗时
     */
    private void logResponse( String logMsg,  long startTime, boolean logTime) {
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("[").append(logMsg).append("] 响应结果：");

        // 加上访问耗时
        if (logTime) {
            logBuilder.append("， 访问耗时=").append(System.currentTimeMillis() - startTime).append("ms");
        }
        log.info(logBuilder.toString());
    }

}
