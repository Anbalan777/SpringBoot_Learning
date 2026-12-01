package com.example.AwsS.service;

import ch.qos.logback.core.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.internal.handlers.ObjectMetadataInterceptor;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;


@Service
public class AwsS3Service  implements FileService{
    @Value("${cloud.aws.s3.bucketname}")
    private   String BucketName;

    private  final  S3Client s3Client;

    public AwsS3Service(  S3Client s3Client) {
        this.s3Client = s3Client;
    }


    @Override
    public String uploadFile(MultipartFile file) {
        String extension= StringUtils.getFilenameExtension(file.getOriginalFilename());
//        String key= UUID.randomUUID().toString()+"_"+extension;
        String key = UUID.randomUUID() + (extension != null ? "." + extension : "");
       try
       {
           PutObjectRequest putObjectRequest=PutObjectRequest.builder()
                   .bucket(BucketName)
                   .key(key)
                   .contentType(file.getContentType()).build();

           s3Client.putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));

       }
       catch (IOException re)
       {
           throw  new RuntimeException("Error Upload file to S3 Bucket");
       }
       return key;
    }


    public  byte[]  downloadfile(String key)
    {
        try {
            GetObjectRequest getObjectRequest=GetObjectRequest.builder()
                    .bucket(BucketName)
                    .key(key)
                    .build();
            ResponseBytes<GetObjectResponse> getObjectRequestResponseBytes= s3Client.getObjectAsBytes(getObjectRequest);
            return getObjectRequestResponseBytes.asByteArray();
        } catch (AwsServiceException e) {
            throw new RuntimeException("Error your file not download");
        } catch (SdkClientException e) {
            throw new RuntimeException(e);
        }
    }
}
