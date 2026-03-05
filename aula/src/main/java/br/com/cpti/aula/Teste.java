package br.com.cpti.aula;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/exemplos")
public class Teste {
    
    @GetMapping
    public String mensagem(){
        return "Hello!";
    }
@GetMapping ("/mensagem2")
public String mensagem2 () {
    return "bem vindo a API";
}


}
