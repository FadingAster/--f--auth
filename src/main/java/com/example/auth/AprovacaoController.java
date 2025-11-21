package com.example.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/api/aprovacao")
public class AprovacaoController {

    private final Random random = new Random();

    @PostMapping
    public ResponseEntity<String> verificar() {

        int numero = random.nextInt(100);

        if (numero < 95) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("APROVADO");
        }

        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body("DESAPROVADO");
    }
}
