package com.example.filehandling.service;

import com.example.filehandling.entity.Attachment;
import com.example.filehandling.repository.AttachmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AttachServiceImpl implements AttachService{
    private AttachmentRepository attachmentRepository;
    public AttachServiceImpl(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    @Override
    public Attachment saveAttachment(MultipartFile file) throws Exception {
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        try {
            if (fileName.contains("..")){
                throw new Exception("File name contains invalid path sequence "+fileName);
            }
            Attachment attachment = new Attachment(
                    fileName,
                    file.getContentType(),
                    file.getBytes());
            return attachmentRepository.save(attachment);
        } catch (Exception e){
            throw new Exception("Could not save file: "+fileName);
        }
    }


    @Override
    public Attachment getAttachment(String fileId) throws Exception {
        return attachmentRepository
                .findById(fileId)
                .orElseThrow(() -> new Exception("File not found with Id: "+fileId));
    }
}
