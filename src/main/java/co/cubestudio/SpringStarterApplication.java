package co.cubestudio;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
    scanBasePackages = "co.cubestudio"
)
public class SpringStarterApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(SpringStarterApplication.class);
        app.run(args);
        Logger logger = LoggerFactory.getLogger(SpringStarterApplication.class);
        logger.info("= SPRING BOOT APPLICATION SERVER STARTED =======================================");
    }
}
