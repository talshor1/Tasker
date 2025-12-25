package org.example;

import org.example.services.taskcreator.OpenMeteoTaskCreator;
import org.example.services.taskcreator.RestCountriesTaskCreator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

//    @Bean
//    CommandLineRunner createReqResTaskAtStartup(RestCountriesTaskCreator creator) {
//        return args -> {
//            System.out.println("Starting...");
//            creator.createSyncAllTask(5);
//        };
//    }
}
