package com.example.Multipart_FUD;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;

@Service
public class FileManagerService {
    static final String   STORAGE_DIRECTORY="C:\\Users\\anbalan\\Downloads\\Backend_Nov-Dec\\Multipart_FUD\\Storage";
//    private  UUID UID=UUID.randomUUID();

    // Upload File
    public  static String getsd()
    {
        return STORAGE_DIRECTORY;
    }
    public String saveFile(MultipartFile filetosvae) throws IOException {
        UUID UID = UUID.randomUUID();

//        System.out.println(UID);
        if (filetosvae==null) {
            throw new NullPointerException("File is null");
        }
        var targetfile = new File(STORAGE_DIRECTORY + File.separator +UID+"_"+filetosvae.getOriginalFilename());
        System.out.println("Target File : "+targetfile);
        System.out.println("Original file : "+ filetosvae.getOriginalFilename());

        if(!Objects.equals(STORAGE_DIRECTORY,targetfile.getParent())) {throw new SecurityException("unsupported Filename !");}
        System.out.println("Parent Directory : "+targetfile.getParent());

//        Obejct obj=Files.copy(filetosvae.getInputStream(),targetfile.toPath());
        System.out.println("Copy file "+Files.copy(filetosvae.getInputStream(),targetfile.toPath()));
//        System.out.println(UUID.randomUUID());
        System.out.println( targetfile.getName());

        return UID+"_"+filetosvae.getOriginalFilename();

    }

    // Download File
    public  File downloadfile(String filename) throws FileNotFoundException {
        if(filename==null  ) throw new NullPointerException("filename is null \n please enter the file  name");
        var filetodownload=new File(STORAGE_DIRECTORY + File.separator+filename);
        if(!Objects.equals(STORAGE_DIRECTORY,filetodownload.getParent())) {throw new SecurityException("unsupported Filename !");}
        if(!filetodownload.exists()) throw  new FileNotFoundException(filename+"file is not exist") ;


        return filetodownload;

    }
}
