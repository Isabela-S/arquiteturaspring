package Isabela_S.arquiteturaspring;

import org.springframework.boot.Banner;
import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ArquiteturaspringApplication {

    public static void main(String[] args) {

        new SpringApplicationBuilder(ArquiteturaspringApplication.class)
                .bannerMode(Banner.Mode.OFF)
                .profiles("producao", "homologacao")
                .run(args);
    }
}



