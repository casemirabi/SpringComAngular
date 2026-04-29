package br.com.projeto.api.controle;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Controle {

    // Metódo que retorna o Hello Word
    @GetMapping("/")
    public String teste() {
        return "Hello World";
    }
    
}
