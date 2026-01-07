package com.mytests.spring.messageSourceTest;

import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Locale;

@Controller
public class AppModuleController {

    private final ResourceModuleService resourceModuleService;

    public AppModuleController(ResourceModuleService resourceModuleService) {
        this.resourceModuleService = resourceModuleService;
    }

    @GetMapping
    public ResponseEntity<String> getMessages() {
       String messages = resourceModuleService.getMessages();
        return ResponseEntity.ok(
                messages
        );
    }
}