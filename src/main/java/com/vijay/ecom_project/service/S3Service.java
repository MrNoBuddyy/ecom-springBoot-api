package com.vijay.ecom_project.service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
public class S3Service {
    private final AmazonS3 amazonS3;
    @Value("${aws.s3.bucket}")
    private final String bucketName = "vijay-ecom-project-images";


    public S3Service(AmazonS3 amazonS3) {
        this.amazonS3 = amazonS3;
    }
    public String uploadFile(MultipartFile file) throws IOException{
        String keyName = file.getOriginalFilename();
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(file.getContentType());
        objectMetadata.setContentLength(file.getSize());
        try (InputStream inputStream = file.getInputStream()){
            amazonS3.putObject(new PutObjectRequest(bucketName,keyName,inputStream,objectMetadata));
            return amazonS3.getUrl(bucketName,keyName).toString();
        }
    }
    public S3Object downloadFile(String fileName){
        return amazonS3.getObject(bucketName,fileName);
    }

}
