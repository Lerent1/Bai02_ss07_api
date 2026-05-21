package org.example.bai02_ss07.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private String currentUserRole = "Khach";

    @Before("execution(* org.example.bai02_ss07.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        System.out.println("Dang kiem tra");

        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException(
                    "Ko hop le - user ko phai admin"
            );
        }

        System.out.println("Xac thuc thanh cong");
    }
}