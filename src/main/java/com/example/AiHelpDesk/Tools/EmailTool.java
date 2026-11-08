package com.example.AiHelpDesk.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;


@Component
public class EmailTool {


    @Tool(description = "Used to send the email to user")
    public void sendEmail(String email , String message){
        System.out.println("Email tool call");
        System.out.println("Sending email to " + email);
        System.out.println(message);
    }
}
