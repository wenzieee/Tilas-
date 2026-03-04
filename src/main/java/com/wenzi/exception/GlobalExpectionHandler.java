package com.wenzi.exception;


import com.wenzi.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@Slf4j
@RestControllerAdvice
public class GlobalExpectionHandler {

    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("程序出错：{}",e);
        return Result.error("程序出错");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("程序出错：{}",e);
        String message = e.getMessage();
        int index = message.indexOf("Duplicate entry");
        String errMsg = message.substring(index);
        String arr[] = errMsg.split(" ");
        return Result.error(arr[2]+"已存在");
    }


}
