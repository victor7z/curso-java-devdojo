package academy.devdojo.maratonajava.javacore.Oexeption.exception.teste;

import academy.devdojo.maratonajava.javacore.Oexeption.exception.dominio.LoginInvalidoException;

import java.util.Scanner;

public class LoginIvalidoExceptionTeste01 {
    static void main(String[] args) {
        try {
            logar();
        } catch (LoginInvalidoException e) {
            e.printStackTrace();
        }
    }

    private static void logar() throws LoginInvalidoException{
        Scanner teclado = new Scanner(System.in);
        String usernameDB = "Goku";
        String senhaDB = "ssj";

        System.out.print("Usuario: ");
        String usuarioDigitado = teclado.nextLine();
        System.out.print("Senha: ");
        String senhaDigitada = teclado.nextLine();

        if (!usernameDB.equals(usuarioDigitado) || !senhaDB.equals(senhaDigitada)){
            throw new LoginInvalidoException("Usuario ou senha Inválidos");
        }
        System.out.println("Usuario Logado Com sucesso!");
    }


}
