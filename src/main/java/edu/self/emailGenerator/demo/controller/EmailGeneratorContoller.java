package edu.self.emailGenerator.demo.controller;

import edu.self.emailGenerator.demo.EmailGeneratorApplication;
import edu.self.emailGenerator.demo.entity.EmailRequest;
import edu.self.emailGenerator.demo.service.EmailGeneratorService;
import lombok.AllArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
public class EmailGeneratorContoller {

    private final EmailGeneratorService emailGeneratorService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest){
        String response=emailGeneratorService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(response);
    }
}
