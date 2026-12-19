import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroServico {
    public static void main(String[] args) {

        ServicosEstetica banho = new ServicosEstetica("Banho e tosa", "Banho Completo com tosa", 2023, "1245145414", 60, 4);
        ServicosHospedagem hotel = new ServicosHospedagem("Caotel 'Hotel'", "Diaria com 3 refeicoes", 2025, "231565444", 15, 3);
        Servico outro = new ServicosOutro("Transporte", "Leva e traz", 2022, "45612411", 10);
        Servico veterinario = new ServicosVeterinario("Vacina Raiva", "Labovet - Com antirrabica inativada - Caes e gatos", 2020, "123124564", 30);

        System.out.println(banho.resumo());
        System.out.println(hotel.resumo());
        System.out.println(outro.resumo());
        System.out.println(veterinario.resumo());

        // Teste
        System.out.println("\n");

        boolean testeDataValidaF = hotel.setAnoCriacao(1950);
        System.out.println("Data Alterada: " + hotel.getAnoCriacao() + " | Valida: " + testeDataValidaF);

        boolean testeDataValidaV = hotel.setAnoCriacao(2024);
        System.out.println("Data Alterada: " + hotel.getAnoCriacao() + " | Valida: " + testeDataValidaV);

        // Print Resumo
        System.out.println("\n");
        System.out.println(banho.regraAtendimento());
        System.out.println(hotel.regraAtendimento());
        System.out.println(outro.regraAtendimento());
        System.out.println(veterinario.regraAtendimento());

        // Agendamento
        System.out.println("\n");
        Agendavel plantao = () -> true;

        List<Agendavel> agenda = new ArrayList<>();
        agenda.add(banho);
        agenda.add(hotel);
        agenda.add(plantao);

        for (Agendavel atendimento : agenda) {
            System.out.println("Situacao: " + atendimento.situacao() + " | Esta disponivel: " + atendimento.estarDisponivel());
        }

        System.out.println("\n");


        //Reserva
        int tentativas = 0;
        List<String> historico = new ArrayList<>();

        try{

            banho.reservar();
            System.out.println("Reserva do banho feita.");
            System.out.println("Vagas Livres: " + banho.getVagasLivres());
            historico.add("Reserva feita: " + banho.getNome());

        } catch (AtendimentoAgendadoException erro) {

            System.out.println("Nao foi possivel: " + erro.getMessage());
            historico.add("Nao foi possivel agendar:" + banho.getNome() + " - " + erro.getMessage());

        } finally {

            tentativas++;

        }



        int pedidosReservas = hotel.getConjuntoLivre() + 1;

        for (int i = 1; i <= pedidosReservas; i++) {

            try{

                hotel.reservar();
                System.out.println("Reserva do hospedagem feita.");
                System.out.println("Vagas Livres: " + hotel.getConjuntoLivre());
                historico.add("Reserva feita: " + hotel.getNome());

            } catch (AtendimentoAgendadoException erro) {

                System.out.println("Nao foi possivel: " + erro.getMessage());
                historico.add("Nao foi possivel agendar:" + hotel.getNome() + " - " + erro.getMessage());

            } finally {

                tentativas++;

            }

        }

        System.out.println("\n ------------------------------------");

        System.out.println("Tentativas: " + tentativas);
        Historico.modificarSalvar("historico.txt" , historico);


        System.out.println("\n ------------------------------------");

        int[][] buscaOtimizada = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15, 16, 17, 18, 19, 20}
        };

        int posicao = BuscaBinaria.buscaBinaria(buscaOtimizada[0], 5);

        if (posicao == -1) {
            System.out.println("Ficha 5: nao encontrada");
        } else {
            System.out.println("Ficha 5: linha 1, posicao " + posicao);
        }

        posicao = BuscaBinaria.buscaBinaria(buscaOtimizada[1], 17);

        if (posicao == -1) {
            System.out.println("Ficha 17: nao encontrada");
        } else {
            System.out.println("Ficha 17: linha 2, posicao " + posicao);
        }

        posicao = BuscaBinaria.buscaBinaria(buscaOtimizada[1], 25);

        if (posicao == -1) {
            System.out.println("Ficha 25: nao encontrada");
        } else {
            System.out.println("Ficha 25: linha 2, posicao " + posicao);
        }

        Scanner in  = new Scanner(System.in);

        System.out.println("Qual linha? (1 ou 2): ");
        int linhaEscolhida = in.nextInt();

        System.out.println("Qual numero voce quer procurar? ");
        int fichaBuscada = in.nextInt();

        if (linhaEscolhida == 1 || linhaEscolhida == 2) {
            posicao = BuscaBinaria.buscaBinaria(
                    buscaOtimizada[linhaEscolhida - 1], fichaBuscada);

            if (posicao == -1) {
                System.out.println("Ficha " + fichaBuscada + ": nao encontrada");
            } else {
                System.out.println("Ficha " + fichaBuscada + ": linha " + linhaEscolhida + ", posicao " + posicao);
            }
        } else {
            System.out.println("Linha invalida. Escolha 1 ou 2.");
        }

        in.close();
    }
}

