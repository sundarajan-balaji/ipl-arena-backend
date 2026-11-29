
package com.iplarena.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.iplarena")
public class IplArenaApplication {

    public static void main(String[] args) {
        SpringApplication.run(IplArenaApplication.class, args);
    }
}
