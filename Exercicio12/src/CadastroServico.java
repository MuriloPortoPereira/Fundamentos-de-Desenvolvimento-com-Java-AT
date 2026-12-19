import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;

public class CadastroServico {
    public static void main(String[] args) {

        ServicosEstetica banho = new ServicosEstetica("Banho e tosa", "Banho Completo com tosa", 2023, "1245145414", 60, 4);
        ServicosHospedagem hotel = new ServicosHospedagem("Caotel 'Hotel'", "Diaria com 3 refeicoes", 2025, "231565444", 15, 3);
        Servico outro = new ServicosOutro("Transporte", "Leva e traz", 2022, "45612411", 10);
        Servico veterinario = new ServicosVeterinario("Vacina Raiva", "Labovet - Com antirrabica inativada - Caes e gatos", 2020, "123124564", 30);

        System.out.println("\n ---------------- Ex 11: Colecoes e JSON ----------------\n");

        List<Servico> servicos = new ArrayList<>();
        servicos.add(banho);
        servicos.add(hotel);
        servicos.add(outro);
        servicos.add(veterinario);

        System.out.println("Servicos cadastrados:");
        System.out.println(banho.resumo());
        System.out.println(hotel.resumo());
        System.out.println(outro.resumo());
        System.out.println(veterinario.resumo());

        List<String> nomesServicos = new ArrayList<>();

        for (Servico servico : servicos) {
            nomesServicos.add(servico.getNome());
        }

        Collections.sort(nomesServicos);
        System.out.println("\nServicos em ordem alfabetica: " + nomesServicos);

        System.out.println("\nTotal por categoria:");
            for (Categoria categoria : Categoria.values()) {
                int total = obterTotalCategoria(servicos, categoria);
                System.out.println(categoria + ": " + total);
        }

        System.out.println("\nPersistencia JSON:");

        PersistenciaServicos.salvar(servicos);

        List<Servico> servicosCarregados = PersistenciaServicos.carregar();

        System.out.println("\nServicos lidos do JSON:");
        for (Servico servico : servicosCarregados) {
            System.out.println(servico.resumo());
        }

        List<Servico> servicosEstetica = servicosCarregados.stream()
                .filter(servico -> servico.getCategoria() == Categoria.ESTETICA)
                .toList();

        System.out.println("\nFiltro ESTETICA:");
        for (Servico servico : servicosEstetica) {
            System.out.println(servico.resumo());
        }

        System.out.println("\n ---------------- Ex 12: Filtros e destaque ----------------\n");

        CriterioServico criterioHospedagem = servico -> servico.getCategoria() == Categoria.HOSPEDAGEM;

        List<Servico> hospedagens = filtrar(servicosCarregados, criterioHospedagem);

        System.out.println("Filtro HOSPEDAGEM:");
        for (Servico servico : hospedagens) {
            System.out.println(servico.resumo());
        }

        CriterioServico criterioAno = servico -> servico.getAnoCriacao() >= 2023;

        List<Servico> servicosRecentes = filtrar(servicosCarregados, criterioAno);

        System.out.println("\nFiltro ano >= 2023:");

        for (Servico servico : servicosRecentes) {
            System.out.println(servico.resumo());
        }

        System.out.println();

        Destaque destaque = escolherDestaque(servicosCarregados);

        String subtipoDestaque;
        if (destaque.servico() instanceof ServicosEstetica estetica) {
            subtipoDestaque = "estetica";
        } else if (destaque.servico() instanceof ServicosHospedagem hospedagem) {
            subtipoDestaque = "hospedagem";
        } else if (destaque.servico() instanceof ServicosOutro servicoOutro) {
            subtipoDestaque = "transporte";
        } else if (destaque.servico() instanceof ServicosVeterinario servicoVeterinario) {
            subtipoDestaque = "veterinario";
        } else {
            subtipoDestaque = "servico";
        }

        System.out.println("Destaque: " + destaque.servico().getNome() + " (" + subtipoDestaque + "), criado em " + destaque.servico().getAnoCriacao() + ".");
        System.out.println("Motivo: " + destaque.justificativa());

        System.out.println("\n ---------------- Ex 06: Validacao e regras ----------------\n");

        boolean testeDataValidaF = hotel.setAnoCriacao(1950);
        System.out.println("Data Alterada: " + hotel.getAnoCriacao() + " | Valida: " + testeDataValidaF);

        boolean testeDataValidaV = hotel.setAnoCriacao(2024);
        System.out.println("Data Alterada: " + hotel.getAnoCriacao() + " | Valida: " + testeDataValidaV);

        System.out.println("\nRegras de atendimento:");
        System.out.println(banho.regraAtendimento());
        System.out.println(hotel.regraAtendimento());
        System.out.println(outro.regraAtendimento());
        System.out.println(veterinario.regraAtendimento());

        System.out.println("\nDisponibilidade:");
        Agendavel plantao = () -> true;

        List<Agendavel> agenda = new ArrayList<>();
        agenda.add(banho);
        agenda.add(hotel);
        agenda.add(plantao);

        for (Agendavel atendimento : agenda) {
            System.out.println("Situacao: " + atendimento.situacao() + " | Esta disponivel: " + atendimento.estarDisponivel());
        }

        System.out.println();


        System.out.println("Reservas:");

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
                System.out.println("Vagas Livres: " + hotel.getConjuntoLivre() + "\n");
                historico.add("Reserva feita: " + hotel.getNome());

            } catch (AtendimentoAgendadoException erro) {

                System.out.println("Nao foi possivel: " + erro.getMessage());
                historico.add("Nao foi possivel agendar:" + hotel.getNome() + " - " + erro.getMessage());

            } finally {

                tentativas++;

            }

        }

        System.out.println("\n ---------------- Ex 09: Historico de reservas ----------------");

        System.out.println("Tentativas: " + tentativas);
        Historico.modificarSalvar("historico.txt" , historico);

        int[][] buscaOtimizada = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15, 16, 17, 18, 19, 20}
        };

        System.out.println("\n ---------------- Ex 10: Busca binaria ----------------");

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

        Scanner in = new Scanner(System.in);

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

        System.out.println("\n ---------------- Ex 10: Fim da busca ----------------\n");
    }

    public static int obterTotalCategoria(List<Servico> servicos, Categoria categoria) {
        int total = 0;

        for (Servico servico : servicos) {

            if (servico.getCategoria() == categoria) {
                total++;

            }
        }
        return total;
    }

    public static List<Servico> filtrar(List<Servico> servicos, CriterioServico criterio) {
        List<Servico> resultado = new ArrayList<>();

        for (Servico servico : servicos) {
            if (criterio.testar(servico)) {
                resultado.add(servico);
            }
        }

        return resultado;
    }

    public static Destaque escolherDestaque(List<Servico> servicos) {
        Servico maisRecente = servicos.get(0);

        for (Servico servico : servicos) {
            if (servico.getAnoCriacao() > maisRecente.getAnoCriacao()) {
                maisRecente = servico;
            }
        }

        return new Destaque(maisRecente, "Servico mais recente");
    }
}
