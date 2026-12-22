package one.digitalinnovation.cofrinhos.service;

import one.digitalinnovation.cofrinhos.model.Cofrinho;
import one.digitalinnovation.cofrinhos.model.CofrinhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CofrinhoService {

    @Autowired
    private CofrinhoRepository repository;

    @Autowired
    private Map<String, RendimentoStrategy> estrategias;

    public Cofrinho criarCofrinho(String nome, double valorInicial, String tipoRendimento) {
        RendimentoStrategy strategy = estrategias.getOrDefault(
            tipoRendimento,
            estrategias.get("rendimentoCdiStrategy")
        );

        double rendimento = strategy.calcularRendimento(valorInicial);

        Cofrinho cofrinho = new Cofrinho();
        cofrinho.setNome(nome);
        cofrinho.setSaldo(valorInicial + rendimento);

        return repository.save(cofrinho);
    }

    public Iterable<Cofrinho> listarTodos() {
        return repository.findAll();
    }
}
