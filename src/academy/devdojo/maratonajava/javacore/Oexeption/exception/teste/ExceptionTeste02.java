package academy.devdojo.maratonajava.javacore.Oexeption.exception.teste;

import java.io.File;
import java.io.IOException;

public class ExceptionTeste02 {
    static void main(String[] args) throws IOException {
        criarNovoArquivo();
    }

    private static void criarNovoArquivo() throws IOException{
        File file = new File("arquivo\\teste.txt");
        try{ // tenta execultar
            boolean isCriado = file.createNewFile();
            System.out.println("Arquivo Criado " + isCriado);

        }catch (IOException e){ // pega a excesao
            e.printStackTrace(); // imprime a excesao da stack
            throw e;
        }
    }
}
