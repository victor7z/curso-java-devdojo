package academy.devdojo.maratonajava.javacore.Oexeption.exception.teste;


import academy.devdojo.maratonajava.javacore.Oexeption.exception.dominio.Funcionario;
import academy.devdojo.maratonajava.javacore.Oexeption.exception.dominio.LoginInvalidoException;
import academy.devdojo.maratonajava.javacore.Oexeption.exception.dominio.Pessoa;

import java.io.FileNotFoundException;

public class SobrescritaComExceptionTeste01 {
    static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        Funcionario funcionario = new Funcionario();

        try {
            funcionario.salvar();
        } catch (LoginInvalidoException e) {
            e.printStackTrace();
        }
    }
}
