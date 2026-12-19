public class CadastroServico {
    public static void main(String[] args) {

        Servico banho = new ServicosEstetica("Banho e tosa", "Banho Completo com tosa", 2023, "1245145414", 60);
        Servico hotel = new ServicosHospedagem("Caotel 'Hotel'", "Diaria com 3 refeicoes", 2025, "231565444", 15);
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

    }
}
