import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Historico {

    public static void modificarSalvar(String arquivo, List<String> operacoes){
        try (PrintWriter arquivoAberto = new PrintWriter(new FileWriter(arquivo))) {
            for (String operacao : operacoes) {
                arquivoAberto.println(operacao);
            }

        } catch (IOException erro) {
            System.err.println("Erro ao salvar o historico: " + erro.getMessage());
        }
    }
}
