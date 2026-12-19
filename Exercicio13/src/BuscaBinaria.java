public class BuscaBinaria {
    public static int buscaBinaria(int[] linha, int id) {
        int inicio = 0;
        int fim = linha.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (linha[meio] == id) {
                return meio;
            } else if (linha[meio] < id) {
                inicio = meio + 1;
            } else  {
                fim = meio - 1;
            }
        }

        return -1;
    }
}
