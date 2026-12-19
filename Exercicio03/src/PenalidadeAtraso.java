import java.util.Scanner;

public class PenalidadeAtraso {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        int quantidade = 0;
        double totalPenalidades = 0;

        while(true) {

            System.out.println("Digite a quantidade de atrasados atual: ");
            int diasAtraso = in.nextInt();

            if (diasAtraso == -1) {
                break;
            }

            System.out.println("Digite a quantidade de atrasos anteriores: ");
            int anterioresAtrasos = in.nextInt();

            double penalidade = diasAtraso * 5.0;

            if (diasAtraso > 0 && anterioresAtrasos >= 2) {
                penalidade = penalidade * 2;
            }

            String situacao;
            if (diasAtraso <= 0) {
                situacao = "regular";
            } else if (penalidade <= 30) {
                situacao = "em alerta";
            } else {
                situacao = "suspenso de novos agendamentos";
            }

            System.out.println("Penalidade: " + penalidade);
            System.out.println("Situacao: " + situacao);

            quantidade++;
            totalPenalidades += penalidade;
        }

        System.out.println("Retiradas: " + quantidade);
        System.out.println("Total: " + totalPenalidades);


    }
}
