package com.springBoot.prashant;

import com.springBoot.prashant.entity.FileUploadHelper;
import jakarta.servlet.Servlet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.util.List;


@RestController
public class FileUploadController {

    @Autowired
    FileUploadHelper fileUploadHelper;

    @PostMapping("/file-upload")
    public ResponseEntity<String> fileUpload(@RequestParam("file")MultipartFile file) throws IOException {

//        System.out.println(" file upload by user original file name : " + file.getOriginalFilename());
//        System.out.println("File param name set as postman : " + file.getName());
//        System.out.println(" File IS Empty ? : "+ file.isEmpty());
//        System.out.println(" File Size is : " + file.getSize());
//        System.out.println(" File Context type : " + file.getContentType());
//        System.out.println(" --------------------------------- ");

        try {

            if (file.isEmpty()) {

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(" please upload file and File should be mandatory to upload ");
            } else if (!file.getContentType().equals("image/png")) {

                return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(" only png file allowed ");
             }
            else {

                // file upload code

              boolean f=  fileUploadHelper.uploadFile(file);

              if(f==true){

//                  return ResponseEntity.ok(" File uploaded Successfully ");

                  // for return image path URL.so, we can use in other APIs
                  return ResponseEntity.ok(ServletUriComponentsBuilder.fromCurrentContextPath().path("/image/").path(file.getOriginalFilename()).toUriString());

              }



            }
        }catch(Exception e){
            e.printStackTrace();

            }

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(" something went wrong !! Try Again ");




    }
}
