package com.example.list_maker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class ListMakerApplication {

    @RequestMapping("/")
    String home(){
        return "This is my home page and this is working :)";
    }

    @RequestMapping("/settings")
    String settings(){
        return "This is my settings page and this is working :)";
    }

    @RequestMapping("/shop")
    String shop(){
        return "This is my shop page and this is working :)";
    }

    @RequestMapping("/profile")
    String profile(){
        return "This is my profile page and this is working :)";
    }

	public static void main(String[] args) {
		SpringApplication.run(ListMakerApplication.class, args);
	}

}
