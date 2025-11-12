package br.com.carolpontara.todolist.user;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
 * Modificador:
 * public
 * private
 * protected
 */
@RestController
@RequestMapping("/users")
public class UserController {
    
    /**
     * String(texto)
     * Integer(número inteiro)
     * Double(número com ponto flutuante)
     * Float(número com ponto flutuante)
     * char(caractere) A C
     * Boolean(true/false)
     * Date(data)
     * void(nada) - > Logica
     */

     /*
      * Body - corpo da requisição
      */
    @PostMapping("/")
    public void createUser(@RequestBody UserModel userModel) {
        // Lógica para criar um usuário
        System.out.println("Criando usuário: " + userModel.name);
    }
}