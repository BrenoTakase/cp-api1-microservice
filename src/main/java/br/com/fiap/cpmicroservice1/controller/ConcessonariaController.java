package br.com.fiap.cpmicroservice1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class ConcessonariaController {
    
@GetMapping ("/marca")
public String marca () {

    return "honda";
}//marca

@GetMapping ("/preco")
public String preco () {

    return "180 mil";
}//marca





}
