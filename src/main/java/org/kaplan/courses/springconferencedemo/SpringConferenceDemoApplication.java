package org.kaplan.courses.springconferencedemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Clock;

@SpringBootApplication
public class SpringConferenceDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringConferenceDemoApplication.class, args);
    }

    /** The one place the app asks for "now". Tests swap in a fixed clock. */
    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }
}
