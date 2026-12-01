package com.example.Multipart_FUD;


import org.apache.tomcat.util.json.JSONFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;



@RestController
public class FileManagerController {
//
    @Autowired
    private  FileManagerService fmservice;
    private static final Logger log=Logger.getLogger(FileManagerService.class.getName());
    ArrayList<String> filenames=new ArrayList<>();

    @PostMapping("/uploadfile")
    public String  uploadfile(@RequestParam("file") MultipartFile file ) {
        System.out.println(log);

        try
        {

            filenames.add(fmservice.saveFile(file));
//                fmservice.saveFile(file);
            return "The file  Uploaded";


        }
        catch (IOException io)
        {
            log.log(Level.SEVERE,"Exception during upload",io);
        }
        return "The file is not Uploaded";
    }
    @GetMapping("/allfileslists")
            public ArrayList<String> fileslists()
    {
            return  filenames;
    }
    @DeleteMapping("deleteallfilelists")
            public String  delallfilelist()
    {
        filenames.clear();
        return "All file name are deleted successfully";
    }
    @GetMapping("/allfileslistss")
    public List<String> getAllFiles() {

        File folder = new File(FileManagerService.getsd());

        File[] files = folder.listFiles();

        if (files == null) {
            return List.of();
        }

        return Arrays.stream(files)
                .filter(File::isFile)
                .map(File::getName)
                .toList();
    }
    // Download File
    @GetMapping("/filedownload")
    public ResponseEntity<Resource> downloadfile(@RequestParam("file") String filename)
    {
            try
            {
                var filetodownload=fmservice.downloadfile(filename);
                return ResponseEntity.ok()
                        .header(
                                HttpHeaders.CONTENT_DISPOSITION,
                                "attachment; filename=\"" + filetodownload.getName() + "\""
                        )
                        .contentLength(filetodownload.length())
                        .contentType(MediaType.APPLICATION_OCTET_STREAM)
                        .body(new InputStreamResource(Files.newInputStream(filetodownload.toPath())));
            }
            catch (Exception e)
            {
                return ResponseEntity.notFound().build();

            }
    }

    // fastdownloader -----------------------------------------
    @GetMapping("/fastfiledownload")
    public ResponseEntity<Resource> fastdownloadfile(@RequestParam("file") String filename)
    {
        log.log(Level.INFO,"[Normal] Download with/ download-faster");
        try
        {
            var filetodownload=fmservice.downloadfile(filename);
            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + filetodownload.getName() + "\""
                    )
                    .contentLength(filetodownload.length())
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(new FileSystemResource(filetodownload));
        }
        catch (Exception e)
        {
            return ResponseEntity.notFound().build();

        }
    }

}
