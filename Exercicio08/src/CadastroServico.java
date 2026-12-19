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

    }
}

// Explicacao (relatorio)
// O codigo percorre a lista e nao precisa conhecer o tipo de cada serviço.
// Ele chama estarDisponivel() pela interface Agendavel, e cada classe implementa sua propria regra.
// Ai o @Override implementa o metodo da interface
// Ai o super e usado nos construtores das subclasses para linkar com os dados herdados da classe mae.

