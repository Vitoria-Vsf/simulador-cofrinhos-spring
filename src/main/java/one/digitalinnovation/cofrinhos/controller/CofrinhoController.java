package one.digitalinnovation.cofrinhos.controller;

import one.digitalinnovation.cofrinhos.model.Cofrinho;
import one.digitalinnovation.cofrinhos.service.CofrinhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/cofrinhos")
public class CofrinhoController {

    @Autowired
    private CofrinhoService cofrinhoService;

    @PostMapping
    public ResponseEntity<Cofrinho> criar(
            @RequestParam String nome,
            @RequestParam double valorInicial,
            @RequestParam(defaultValue = "rendimentoCdiStrategy") String tipoRendimento) {
        Cofrinho novoCofrinho = cofrinhoService.criarCofrinho(nome, valorInicial, tipoRendimento);
        return ResponseEntity.ok(novoCofrinho);
    }

    @GetMapping
    public ResponseEntity<Iterable<Cofrinho>> listar() {
        return ResponseEntity.ok(cofrinhoService.listarTodos());
    }
}
