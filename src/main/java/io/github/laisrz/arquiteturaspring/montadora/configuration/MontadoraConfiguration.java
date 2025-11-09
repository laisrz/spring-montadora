package io.github.laisrz.arquiteturaspring.montadora.configuration;

import io.github.laisrz.arquiteturaspring.montadora.Motor;
import io.github.laisrz.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration //essa anotação indica que teremos nessa classe alguns beans
                // que serão configurados e precisam ser registrados
public class MontadoraConfiguration {

    @Bean // para poder usá-lo em uma injeção de dependência
    public Motor motor() {
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(4);
        motor.setModelo("XPTO-0");
        motor.setLitragem(2.0);
        motor.setTipo(TipoMotor.ASPIRADO);
        return motor;
    }
}
