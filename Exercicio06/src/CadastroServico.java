public class CadastroServico {
    public static void main(String[] args) {

        Servico banho = new Servico("Banho e tosa", "Banho Completo com tosa", 2023, "1245145414", Categoria.ESTETICA);
        Servico hotel = new Servico("Caotel 'Hotel'", "Diaria com 3 refeicoes", 2025, "231565444", Categoria.HOSPEDAGEM);
        Servico outro = new Servico("Transporte", "Leva e traz", 2022, "45612411", Categoria.OUTRO);
        Servico vacina = new Servico("Vacina Raiva", "Labovet - Com antirrabica inativada - Caes e gatos", 2020, "123124564", Categoria.VETERINARIO);

        System.out.println(banho.resumo());
        System.out.println(hotel.resumo());
        System.out.println(outro.resumo());
        System.out.println(vacina.resumo());

        // Teste
        System.out.println("\n");

        boolean testeDataValidaF = hotel.setAnoCriacao(1950);
        System.out.println("Data Alterada: " + hotel.getAnoCriacao() + " | Valida: " + testeDataValidaF);

        boolean testeDataValidaV = hotel.setAnoCriacao(2024);
        System.out.println("Data Alterada: " + hotel.getAnoCriacao() + " | Valida: " + testeDataValidaV);

    }
}
