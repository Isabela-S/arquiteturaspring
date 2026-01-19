package Isabela_S.arquiteturaspring.montadora.configuration;

import Isabela_S.arquiteturaspring.montadora.Motor;
import Isabela_S.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MontadoraConfiguration {

    //@Primary
    @Bean(name = "motorAspirado")
    public Motor motorAspirado() {
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(4);
        motor.setTipoMotor(TipoMotor.ASPIRADO);
        motor.setModelo("XPTO-0");
        motor.setLitragem(2.0);
        return motor;
    }

    @Bean(name = "motorEletrico")
    public Motor motorEletrico() {
        var motor = new Motor();
        motor.setCavalos(110);
        motor.setCilindros(3);
        motor.setTipoMotor(TipoMotor.ELETRICO);
        motor.setModelo("TH-40");
        motor.setLitragem(1.4);
        return motor;
    }

    @Bean(name = "motorTurbo")
    public Motor motorTurbo() {
        var motor = new Motor();
        motor.setCavalos(180);
        motor.setCilindros(4);
        motor.setTipoMotor(TipoMotor.TURBO);
        motor.setModelo("XPTO-0");
        motor.setLitragem(1.5);
        return motor;
    }
}
