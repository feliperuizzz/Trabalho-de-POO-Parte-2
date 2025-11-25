package br.com.felipepoo.spring.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RestMapping(path = "/produtos")
public  class ProdutoControler  {

    @GetMapping
    public  ResponseEntity<List<Object>> listar() {
        return  ResponseEntity.ok(List.of("Camiseta", "Camisa", "Blusa"));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<String> vizualizar( {
        @PathVariable String id ) { return  ResponseEntity.ok("ID do Produto: " + id) }
    }

    @PostMapping
    public  ResponseEntity<Object> criar(
        @RequestBody Map<String, String> body ) { return  ResponseEntity.ok("Criar Produto: " + body) }

    @PutMapping(path = "/{id}")
    public  ResponseEntity<Object> atualizar (
            @PathVariable String id,
            @RequestBody Map<String, String> body ) { return  ResponseEntity.ok("Produto atualizado para: " + body) }

    @DeleteMapping(path = "/{id}")
    public  ResponseEntity<Void> deletar (
            @PathVariable String id ) { return  ResponseEntity.noContent().build() }

}
