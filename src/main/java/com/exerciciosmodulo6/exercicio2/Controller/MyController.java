package com.exerciciosmodulo6.exercicio2.controller;

import com.exerciciosmodulo6.exercicio2.dto.req.ProdutoDTOReq;
import com.exerciciosmodulo6.exercicio2.dto.req.ProdutoDTOPatchReq;
import com.exerciciosmodulo6.exercicio2.dto.res.ProdutoDTORes;
import com.exerciciosmodulo6.exercicio2.service.MyService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class MyController {

    private final MyService myService;

    public MyController(MyService myService) {
        this.myService = myService;
    }

    @GetMapping
    public ResponseEntity<List<ProdutoDTORes>> findAll(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime de,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime ate) {
        return ResponseEntity.ok(myService.findAll(de, ate));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTORes> findById(@PathVariable Long id) {
        return ResponseEntity.ok(myService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProdutoDTORes> create(
            @RequestBody ProdutoDTOReq produtoDTOReq,
            UriComponentsBuilder uriBuilder) {
        ProdutoDTORes novoProduto = myService.create(produtoDTOReq);
        URI uri = uriBuilder.path("/produtos/{id}")
                .buildAndExpand(novoProduto.id()).toUri();
        return ResponseEntity.created(uri).body(novoProduto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProdutoDTORes> update(
            @PathVariable Long id,
            @RequestBody ProdutoDTOPatchReq patch) {
        return ResponseEntity.ok(myService.update(id, patch));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        myService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
