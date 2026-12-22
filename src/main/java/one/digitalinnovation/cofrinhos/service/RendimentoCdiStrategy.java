package one.digitalinnovation.cofrinhos.service;

import org.springframework.stereotype.Component;

@Component
public class RendimentoCdiStrategy implements RendimentoStrategy {

    @Override
    public double calcularRendimento(double valor) {
        return valor * 0.01;
    }
}
