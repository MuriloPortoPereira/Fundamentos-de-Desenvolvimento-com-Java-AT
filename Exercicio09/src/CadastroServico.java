import java.util.ArrayList;
import java.util.List;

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

    }
}


//Explicacao (relatorio)
//
//Usar a interface Agendavel e mais adequado do que repetir if/else porque o codigo que percorre a lista nao precisa saber qual e o tipo de cada servico. Ele so chama estarDisponivel(), e cada objeto responde pela sua propria regra.
//
//Sem a interface, cada novo servico exigiria mais um if com verificacao de tipo em todos os lugares onde a disponibilidade e consultada. Com a interface, um servico novo so implementa o metodo e entra na lista sem mexer no laco.
//
// A lambda mostra que, como a interface tem um unico metodo abstrato, uma terceira implementacao pode ser criada em uma linha, sem uma nova classe.