package com.example.filehandling.service;

import com.example.filehandling.entity.Attachment;
import org.springframework.web.multipart.MultipartFile;

public interface AttachService {
    Attachment saveAttachment(MultipartFile file) throws Exception;

    Attachment getAttachment(String fileId) throws Exception;
}

