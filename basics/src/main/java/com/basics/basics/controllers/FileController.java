package com.basics.basics.controllers;

import com.basics.basics.utils.ResponseHelper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/files")
public class FileController {

    private static final String UPLOAD_DIR = "uploads/";

    @PostMapping("/upload")
    public ResponseHelper<String> uploadFile(@RequestParam("file") MultipartFile file) {

        try {
            File directory = new File(UPLOAD_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            String filePath = UPLOAD_DIR + file.getOriginalFilename();
            file.transferTo(new File(filePath));
            return ResponseHelper.success(filePath, "File uploaded successfully");
        } catch (IOException e) {
            return ResponseHelper.error("File upload failed: " + e.getMessage());
        }
    }

    @PostMapping("/upload-multiple")
    public ResponseHelper<String> uploadMultiple(
            @RequestParam("files") MultipartFile[] files) {

        try {
            for (MultipartFile file : files) {
                String filePath = "uploads/" + file.getOriginalFilename();
                file.transferTo(new File(filePath));
            }
            return ResponseHelper.success("All files uploaded", "Success");

        } catch (IOException e) {
            return ResponseHelper.error("Upload failed");
        }
    }
}