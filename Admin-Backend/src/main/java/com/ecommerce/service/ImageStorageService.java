package com.ecommerce.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
//import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Path;

@Service 
public class ImageStorageService {
    private final Path uploadDir=Path.of("uploads");
    public String storeImage(MultipartFile file) throws IOException
    {
        if (file.isEmpty())
        {
            throw new IllegalArgumentException("Image is empty!!");
        }
        String contentType=file.getContentType();
        if(contentType==null||!java.util.Set.of("image/jpeg","image/png","image/webp").contains(contentType))
        {
            throw new IllegalArgumentException("Invalid Image type!!");
        }
        Files.createDirectories(uploadDir);
        String extension=switch(contentType){
            case "image/jpeg"->".jpg";
            case "image/png"->".png";
            case "image/webp"->".webp";
            default -> throw new IllegalArgumentException("Invalid image type");
        };
        String filename=UUID.randomUUID()+extension;
        Path destination=uploadDir.resolve(filename);
        Files.copy(file.getInputStream(),destination,StandardCopyOption.REPLACE_EXISTING);
        return "uploads/"+filename;
    }
    
}
