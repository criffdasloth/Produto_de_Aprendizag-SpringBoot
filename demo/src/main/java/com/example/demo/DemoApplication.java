package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/hello")
    public String getHello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }
    
    @GetMapping("/nome")
    public String getNome() {
    return "João da Silva";
    }

    @GetMapping("/cpf")
    public String getCpf() {
    return "123.456.789-00";
    }    

    @GetMapping("/endereco")
    public String getEndereco() {
    return "João da Silva - Rua das Flores, 123";
    }    
    
    @GetMapping("/soma")
    public Integer getSoma (@RequestParam Integer num1, @RequestParam Integer num2) {
    return num1 + num2;								
    }     
    
    @GetMapping("/aluno")
    public String getAluno() {
       return "Nome: João da Silva\nCurso: Sistemas de Informação";						
    }  
    
    @GetMapping("/professor")
    public String getProfessor() {
    return "Professor: Ana Paula Canal\nDisciplina: Sistemas Operacionais";
    }   
    
    @GetMapping("/calculadora")
    public String getCalculadora(
            @RequestParam double a,
            @RequestParam double b,
            @RequestParam String operacao) {

        double resultado;

        switch (operacao.toLowerCase()) {
            case "soma":
                resultado = a + b;
                break;
            case "subtracao":
                resultado = a - b;
                break;
            case "multiplicacao":
                resultado = a * b;
                break;
            case "divisao":
                if (b == 0) {
                    return "Erro: divisão por zero não é permitida";
                }
                resultado = a / b;
                break;
            default:
                return "Erro: operação inválida. Use soma, subtracao, multiplicacao ou divisao";
        }

        return "Resultado: " + resultado;
    }
    
    
    
}