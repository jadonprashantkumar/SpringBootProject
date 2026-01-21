package com.springBoot.prashant.entity;

import org.apache.tomcat.util.http.fileupload.FileUpload;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;


@Component
public class FileUploadHelper {


    // For static path image Directory location.
//    public final String Upload_Dir="/home/rivigo/IdeaProjects/SpringBootProject/src/main/resources/static/images";



    // ******  for Dynamic Path in Directory.
    public final String Upload_Dir= new ClassPathResource("static/images/").getFile().getAbsolutePath();


    // Default constructor for handle Exception
    public FileUploadHelper() throws IOException {
    }


    public boolean uploadFile(MultipartFile multipartFile ){

        boolean f=false;

        try {

//            // from old way to do this work
//           InputStream is= multipartFile.getInputStream();
//           byte[] data=new byte[is.available()];
//           is.read(data);
//
//           // Write
//            FileOutputStream fos=new FileOutputStream(Upload_Dir+ File.separator+multipartFile.getOriginalFilename());
//            fos.write(data);
//            fos.flush();
//            fos.close();

            // from nio package or new way " import java.nio.file.Files; ".

            Files.copy(multipartFile.getInputStream(), Paths.get(Upload_Dir + File.separator + multipartFile.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);


            f=true;

        } catch ( Exception e){
            e.printStackTrace();
        }
        return f;
    }

}
