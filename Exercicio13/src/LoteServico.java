
public class LoteServico {

    public static void imprimirLinha(String servico, String categoria, String ano, String codigo, String situacao){
        System.out.printf("%-16s %-12s %-5s %-14s %s%n", servico, categoria, ano, codigo, situacao);
    }

    public static void main(String[] args){

        String[] lote = {
                "Banho e tosa;Estetica;2021;1234567890123",
                "Hotel pet;Hospedagem;2020;98765432101",
                "Consulta;Veterinario;2022",
                "",
                "Vacina; Veterinario ;2023; 1234.5678-90123",
                "Tosa higienica;Estetica;2022;12345678901AB"
        };

        int validos = 0;
        int invalidos = 0;

        imprimirLinha("Servico", "Categoria", "Ano", "Codigo", "Situacao");

        for (int i = 0; i < lote.length; i++) {
            String[] campos = Validador.separarCampos(lote[i]);

            if (campos == null) {
                imprimirLinha("Linha " + (i + 1), "", "", "", "descartada");
                invalidos++;
                continue;
            }

            String codigo = Validador.normalizarCodigo(campos[3]);

            if (Validador.verificarCodigo(codigo)) {
                imprimirLinha(campos[0], campos[1], campos[2], codigo, "valido");
                validos++;
            } else {
                imprimirLinha(campos[0], campos[1], campos[2], codigo, "invalido");
                invalidos++;
            }
        }

        // reprocessa o lote usando a versao do metodo que recebe um array
        String[] codigos = new String[lote.length];

        for (int i = 0; i < lote.length; i++) {
            String[] campos = Validador.separarCampos(lote[i]);

            if (campos == null) {
                codigos[i] = "";
            } else {
                codigos[i] = Validador.normalizarCodigo(campos[3]);
            }
        }

        boolean[] resultados = Validador.verificarCodigo(codigos);

        int validosArray = 0;
        for (int i = 0; i < resultados.length; i++) {
            if (resultados[i]) {
                validosArray++;
            }
        }

        System.out.println();
        System.out.println("Registros validos: " + validos);
        System.out.println("Registros invalidos: " + invalidos);
        System.out.println("Validos pela versao com array: " + validosArray);
    }
}