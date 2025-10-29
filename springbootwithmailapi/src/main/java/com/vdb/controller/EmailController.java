package com.vdb.controller;

import com.vdb.model.EmailModel;
import com.vdb.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
@Slf4j
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailModel emailModel) {
        emailService.sendEmail(emailModel);
        return ResponseEntity.ok("✅ Email sent successfully to: " + emailModel.getToEmail());
    }
}
