package com.mytests.spring.messageSourceTest;

import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ResourceModuleService {

    private final MessageSource messageSource;

    ResourceModuleService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String getMessages() {
        String m1= "";
        try {
            m1 = messageSource.getMessage("app.message1", null, Locale.getDefault());
        } catch (final NoSuchMessageException e) {
            m1 = "the message is not found";
        }

        String m2 = "";
        try {
            m2 = messageSource.getMessage("app.message2", null, Locale.getDefault());
        } catch (final NoSuchMessageException e) {
            m2 = "the message is not found";
        }


        return
                m1 + "; " + m2
        ;
    }
}