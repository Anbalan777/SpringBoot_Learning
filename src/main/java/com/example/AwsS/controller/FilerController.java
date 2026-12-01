package com.example.AwsS.controller;


import com.example.AwsS.service.AwsS3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FilerController {
    @Autowired
    private AwsS3Service awsS3Service;

    @PostMapping("/upf")
    public ResponseEntity  uploadfile(MultipartFile file)
    {
        String filekey= awsS3Service.uploadFile(file);
        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(filekey+" \n"+
                      "File upladoded sucessfuly");

    }

    // Downlaod
    @GetMapping("/download/{key}")
    public ResponseEntity<Resource> getFile(@PathVariable String key) {
        byte[] data = awsS3Service.downloadfile(key);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + key + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new ByteArrayResource(data));
    }
}
