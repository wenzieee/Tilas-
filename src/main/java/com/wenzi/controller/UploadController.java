package com.wenzi.controller;


import com.aliyun.oss.model.MultipartUpload;
import com.wenzi.pojo.Result;
import com.wenzi.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @RequestMapping("/upload")
    public Result upload(MultipartFile  file) throws Exception {

        log.info("文件上传:{}", file.getOriginalFilename());

        //将文件交给OSS存储
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传完成:{}", url);
        return Result.success(url);
    }


}
