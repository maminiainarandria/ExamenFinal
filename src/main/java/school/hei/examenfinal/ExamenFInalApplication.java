package school.hei.examenfinal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import school.hei.examenfinal.Repository.UserRepository;

@SpringBootApplication
public class ExamenFInalApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExamenFInalApplication.class, args);
    }


}