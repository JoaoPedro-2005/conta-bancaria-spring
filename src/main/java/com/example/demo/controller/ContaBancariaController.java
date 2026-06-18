package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ContaBancaria;
import com.example.demo.service.ContaBancariaService;

@RestController
@RequestMapping("/contas")
public class ContaBancariaController {

    private final ContaBancariaService service;

    public ContaBancariaController(ContaBancariaService service) {
        this.service = service;
    }

    @PostMapping
    public ContaBancaria criarConta(@RequestBody ContaBancaria conta) {
        return service.criarConta(conta);
    }

    @GetMapping
    public List<ContaBancaria> buscarTodasContas() {
        return service.buscarTodasContas();
    }

    @GetMapping("/{id}")
    public ContaBancaria buscarContaPorId(@PathVariable Long id) {
        return service.buscarContaPorId(id);
    }

    @PutMapping("/{id}/depositar")
    public ContaBancaria depositar(@PathVariable Long id, @RequestBody Map<String, Double> payload) {
        Double valor = payload.get("valor");
        return service.depositar(id, valor);
    }

    @PutMapping("/{id}/sacar")
    public ContaBancaria sacar(@PathVariable Long id, @RequestBody Map<String, Double> payload) {
        Double valor = payload.get("valor");
        return service.sacar(id, valor);
    }

    @PutMapping("/{id}/status")
    public ContaBancaria ativarDesativarConta(@PathVariable Long id, @RequestParam boolean ativa) {
        return service.ativarDesativarConta(id, ativa);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> tratarErro(RuntimeException erro) {
        return ResponseEntity.badRequest().body(erro.getMessage());
    }
}
