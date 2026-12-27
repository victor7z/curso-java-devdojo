package academy.devdojo.maratonajava.javacore.Oexeption.runtime.teste;

import java.io.FileNotFoundException;
import java.sql.SQLException;

public class RuntimeExceptionTeste04 {
    static void main(String[] args) {
     try {
        throw new RuntimeException();
     }
     catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | ArithmeticException e){
         System.out.println("Dentro do ArrayIndexOutOfBoundsException | IllegalArgumentException | ArithmeticException");
     }
     catch (RuntimeException e){
         System.out.println("Dentro do RuntimeException");
     }

     try {
         talvezLanceException();
     } catch (SQLException | FileNotFoundException e){
         e.printStackTrace();
     }

    }


    private static void talvezLanceException() throws SQLException, FileNotFoundException{

    }

}

