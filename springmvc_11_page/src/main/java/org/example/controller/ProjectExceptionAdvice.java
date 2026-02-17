package org.example.controller;


import org.example.exception.BusinessException;
import org.example.exception.SystemException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProjectExceptionAdvice {

    @ExceptionHandler(SystemException.class)
    public Result doSystemeEXception(SystemException e) {
      //记录日志

        return new Result(e.getCode(),null,e.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public Result doBusinessEXception(BusinessException e) {
        return new Result(e.getCode(),null,e.getMessage());
    }




    @ExceptionHandler(Exception.class)
    public Result doEXception(Exception e) {
        System.out.println("捕获异常");
        return new Result(Code.SYSTEM_UNKNOW_ERR,"系统繁忙，请稍后再试！");
    }
}
