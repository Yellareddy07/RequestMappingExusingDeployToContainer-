package com.example.RequestMapping.Controller;


import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
public class RequestController {

    @RequestMapping("/hello")
    public String hello(){
        return "this is the REQUEST_MAPPING eXample ";
    }

    @RequestMapping("/hobby")
    public String hobby(){
        return "Playing cricket is my hobby";
    }

    @RequestMapping("/htmlpage")
    @ResponseBody
    public ResponseEntity<String> htmlpage(){
        String html= """
                <!DOCTYPE html>
                            <html>
                                <head><title>My Page</title></head>
                                <body>
                                    <h1>Hello from Spring Boot!</h1>
                                </body>
                            </html>
                """;
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(html);
    }

    @RequestMapping("/tasks")
    public List<String> tasks(){
        List<String> myTasks = new ArrayList<String>();
        myTasks.add("Write 5 articles on GeeksforGeeks Today");
        myTasks.add("Run 5 kilometers");
        myTasks.add("Do Laundry");

        return myTasks;
    }

}
