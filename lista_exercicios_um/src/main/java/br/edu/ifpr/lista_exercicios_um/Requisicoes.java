package br.edu.ifpr.lista_exercicios_um;

import java.net.http.HttpRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletRequest;


@Controller
@RequestMapping("/ex2")
public class Requisicoes {

@GetMapping("/requisicao")
@ResponseBody
public String requisicao(HttpServletRequest request) {
    
    String metodo = request.getMethod();
    String URI = request.getRequestURI();
    String URL = request.getRequestURL().toString();
    String protocolo = request.getProtocol();

    String resultado = metodo + "<br>" + URI + "<br>" + URL + "<br>" + protocolo;

    
    return resultado;
}

@GetMapping("/cabecalhos")
@ResponseBody
public String cabecalhos(HttpServletRequest request) {
    
    String host = request.getHeader("host");
    String agent = request.getHeader( "user-agent");
    String encoding = request.getHeader("accept-encoding");
    String language = request.getHeader("accept-language");
    
    return host + "<br>" + agent + "<br>" + encoding + "<br>" + language;
}

@GetMapping("/saudacao")
@ResponseBody
public String saudacao(@RequestParam String nome) {
    
    return "Olá, " + nome + "!";
}


}


