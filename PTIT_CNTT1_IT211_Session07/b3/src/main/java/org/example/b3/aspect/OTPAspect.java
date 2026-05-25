package org.example.b3.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.b3.annotation.RequiresOTP;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OTPAspect {

    @Before("@annotation(requiresOTP)")
    public void verifyOTP(JoinPoint joinPoint, RequiresOTP requiresOTP) {

        Object[] args = joinPoint.getArgs();

        String otp = null;

        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
            }
        }
        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("OTP không được để trống");
        }
        if (!otp.equals("123456")) {
            throw new RuntimeException("OTP không hợp lệ");
        }
    }
}