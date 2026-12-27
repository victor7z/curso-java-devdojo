package academy.devdojo.maratonajava.javacore.Oexeption.runtime.teste;

public class RuntimeExceptionTeste03 {
    static void main(String[] args) {
        abreConexao();
    }

    private static String abreConexao() {
        try {
            System.out.println("Abrindo Arquivo");
            System.out.println("Escrevendo dados no Arquivo");
            return "Conexão aberta";
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("Fechando recurso liberado pelo SO");
        }
        return null;
    }

    private static void abreConexao2() {
        try {
            System.out.println("Abrindo Arquivo");
            System.out.println("Escrevendo dados no Arquivo");
        }
        finally{
            System.out.println("Fechando recurso liberado pelo SO");
        }

    }

}
