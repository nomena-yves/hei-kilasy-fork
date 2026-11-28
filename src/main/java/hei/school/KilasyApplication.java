package hei.school;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KilasyApplication {
    public interface SmsSender {
        void send(String phone, String message);
    }

    @Bean
    public SmsSender smsSender() {
        return (phone, message) -> { throw new RuntimeException("Panne SMS simulée"); };
    }
    public static void main(String[] args) {
        SpringApplication.run(KilasyApplication.class, args);
    }
}
