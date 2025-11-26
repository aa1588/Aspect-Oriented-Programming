package com.adigitallab.example;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class TransactionAspect {

    @Pointcut("execution(* com.adigitallab.example.EmployeeService.saveEmployee(com.adigitallab.example.Employee))")
    public void p1(){

    }

    //@Before("p1()")
    @Before("execution(* com.adigitallab.example.EmployeeService.saveEmployee(com.adigitallab.example.Employee))")
    public void beginTransaction(JoinPoint joinPoint) {
        System.out.println("Begin Transaction" + joinPoint.getSignature());
    }

    @After("p1()")
    public void endTransaction(JoinPoint joinPoint) {
        System.out.println("End Transaction" + joinPoint.getSignature());
    }
}
