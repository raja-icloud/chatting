package in.guvi.chatting.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class HttpController {

    @Value("${spring.application.name}")
    String appName;

    @GetMapping("get-app-name")
    public ResponseEntity<?> getMethodName() {
       try {
         return ResponseEntity.status(HttpStatus.OK).body(appName);
       } catch (Exception e) {
         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getLocalizedMessage());
       }
    }
    
}
