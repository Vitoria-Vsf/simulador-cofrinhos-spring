package one.digitalinnovation.cofrinhos.service;

import org.springframework.stereotype.Component;

@Component
public class RendimentoDolarStrategy implements RendimentoStrategy {

    @Override
    public double calcularRendimento(double valor) {
        double taxaDolar = 0.005;
        return valor * taxaDolar;
    }
}
