package br.com.fiap.cpmicroservice1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping
@RestController
public class FabricaController {
    

@GetMapping ("/pecas")
public String pecas () {

    return "temos 20 de cada";
}//marca



}
