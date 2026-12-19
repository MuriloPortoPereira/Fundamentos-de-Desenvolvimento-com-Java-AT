import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CadastroServico {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        List<Servico> servicos = new ArrayList<>();
        servicos.add(new ServicosEstetica("Banho e tosa", "Banho Completo com tosa", 2023, "1245145414", 60, 4));
        servicos.add(new ServicosHospedagem("Caotel 'Hotel'", "Diaria com 3 refeicoes", 2025, "231565444", 15, 3));
        servicos.add(new ServicosOutro("Transporte", "Leva e traz", 2022, "45612411", 10));
        servicos.add(new ServicosVeterinario("Vacina Raiva", "Labovet - Com antirrabica inativada - Caes e gatos", 2020, "123124564", 30));

        int[][] matriz = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15, 16, 17, 18, 19, 20}
        };

        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro(in, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarServico(in, servicos);
                    break;
                case 2:
                    listarServicos(servicos);
                    break;
                case 3:
                    reservarAtendimento(in, servicos);
                    break;
                case 4:
                    demonstrarExcecao(servicos);
                    break;
                case 5:
                    buscarFicha(in, matriz);
                    break;
                case 6:
                    mostrarResumo(servicos);
                    break;
                case 7:
                    mostrarFiltros(servicos);
                    break;
                case 8:
                    mostrarDestaque(servicos);
                    break;
                case 9:
                    PersistenciaServicos.salvar(servicos);
                    break;
                case 10:
                    List<Servico> servicosCarregados = PersistenciaServicos.carregar();
                    if (servicosCarregados.isEmpty()) {
                        System.out.println("Nenhum servico foi carregado. A lista atual foi mantida.");
                    } else {
                        servicos = servicosCarregados;
                    }
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }

            System.out.println();
        } while (opcao != 0);

        in.close();
    }

    private static void mostrarMenu() {
        System.out.println("---------------- Pet Shop ----------------");
        System.out.println("1. Cadastrar servico");
        System.out.println("2. Listar servicos");
        System.out.println("3. Fazer reserva");
        System.out.println("4. Demonstrar excecao de lotacao");
        System.out.println("5. Buscar ficha na matriz");
        System.out.println("6. Consultar resumo");
        System.out.println("7. Filtrar servicos");
        System.out.println("8. Mostrar destaque");
        System.out.println("9. Salvar JSON");
        System.out.println("10. Carregar JSON");
        System.out.println("0. Sair");
    }

    private static int lerInteiro(Scanner in, String mensagem) {
        System.out.print(mensagem);
        int valor = in.nextInt();
        in.nextLine();
        return valor;
    }

    private static void cadastrarServico(Scanner in, List<Servico> servicos) {
        System.out.println("1. Estetica");
        System.out.println("2. Hospedagem");
        int tipo = lerInteiro(in, "Tipo de servico: ");

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo invalido.");
            return;
        }

        System.out.print("Nome: ");
        String nome = in.nextLine();
        System.out.print("Descricao: ");
        String descricao = in.nextLine();
        int anoCriacao = lerInteiro(in, "Ano de criacao: ");
        System.out.print("Codigo: ");
        String codigo = in.nextLine();

        if (tipo == 1) {
            int duracaoMinutos = lerInteiro(in, "Duracao em minutos: ");
            int maxVagas = lerInteiro(in, "Quantidade de vagas: ");
            servicos.add(new ServicosEstetica(nome, descricao, anoCriacao, codigo, duracaoMinutos, maxVagas));
        } else {
            int duracaoDiaria = lerInteiro(in, "Duracao diaria: ");
            int maxConjuntoCanil = lerInteiro(in, "Quantidade de canis: ");
            servicos.add(new ServicosHospedagem(nome, descricao, anoCriacao, codigo, duracaoDiaria, maxConjuntoCanil));
        }

        System.out.println("Servico cadastrado: " + nome);
    }

    private static void listarServicos(List<Servico> servicos) {
        System.out.println("Servicos cadastrados:");
        for (Servico servico : servicos) {
            System.out.println(servico.resumo());
        }

        List<String> nomes = new ArrayList<>();
        for (Servico servico : servicos) {
            nomes.add(servico.getNome());
        }
        Collections.sort(nomes);
        System.out.println("Nomes em ordem alfabetica: " + nomes);
    }

    private static void reservarAtendimento(Scanner in, List<Servico> servicos) {
        List<Servico> agendaveis = new ArrayList<>();
        for (Servico servico : servicos) {
            if (servico instanceof ServicosEstetica || servico instanceof ServicosHospedagem) {
                agendaveis.add(servico);
            }
        }

        if (agendaveis.isEmpty()) {
            System.out.println("Nao ha servicos para reserva.");
            return;
        }

        for (int i = 0; i < agendaveis.size(); i++) {
            System.out.println((i + 1) + ". " + agendaveis.get(i).resumo());
        }

        int escolha = lerInteiro(in, "Escolha o servico: ");
        if (escolha < 1 || escolha > agendaveis.size()) {
            System.out.println("Opcao invalida.");
            return;
        }

        Servico escolhido = agendaveis.get(escolha - 1);
        try {
            if (escolhido instanceof ServicosEstetica estetica) {
                estetica.reservar();
                System.out.println("Reserva feita. Vagas livres: " + estetica.getVagasLivres());
            } else if (escolhido instanceof ServicosHospedagem hospedagem) {
                hospedagem.reservar();
                System.out.println("Reserva feita. Canis livres: " + hospedagem.getConjuntoLivre());
            }
        } catch (AtendimentoAgendadoException erro) {
            System.out.println("Nao foi possivel: " + erro.getMessage());
        }
    }

    private static void demonstrarExcecao(List<Servico> servicos) {
        for (Servico servico : servicos) {
            if (servico instanceof ServicosHospedagem hospedagem) {
                try {
                    while (hospedagem.getConjuntoLivre() > 0) {
                        hospedagem.reservar();
                    }
                    hospedagem.reservar();
                } catch (AtendimentoAgendadoException erro) {
                    System.out.println("Excecao demonstrada: " + erro.getMessage());
                }
                return;
            }
        }

        System.out.println("Cadastre uma hospedagem para demonstrar a excecao.");
    }

    private static void buscarFicha(Scanner in, int[][] matriz) {
        int linha = lerInteiro(in, "Linha (1 ou 2): ");
        int identificador = lerInteiro(in, "Identificador: ");

        if (linha < 1 || linha > matriz.length) {
            System.out.println("Linha invalida.");
            return;
        }

        int posicao = BuscaBinaria.buscaBinaria(matriz[linha - 1], identificador);
        if (posicao == -1) {
            System.out.println("Identificador nao encontrado.");
        } else {
            System.out.println("Identificador encontrado na linha " + linha + ", posicao " + (posicao + 1) + ".");
        }
    }

    private static void mostrarResumo(List<Servico> servicos) {
        System.out.println("Total de servicos: " + servicos.size());
        for (Categoria categoria : Categoria.values()) {
            System.out.println(categoria + ": " + obterTotalCategoria(servicos, categoria));
        }
    }

    private static void mostrarFiltros(List<Servico> servicos) {
        CriterioServico criterioHospedagem = servico -> servico.getCategoria() == Categoria.HOSPEDAGEM;
        CriterioServico criterioAno = servico -> servico.getAnoCriacao() >= 2023;

        System.out.println("Filtro HOSPEDAGEM:");
        for (Servico servico : filtrar(servicos, criterioHospedagem)) {
            System.out.println(servico.resumo());
        }

        System.out.println("Filtro ano >= 2023:");
        for (Servico servico : filtrar(servicos, criterioAno)) {
            System.out.println(servico.resumo());
        }
    }

    private static void mostrarDestaque(List<Servico> servicos) {
        if (servicos.isEmpty()) {
            System.out.println("Nao ha servicos para destacar.");
            return;
        }

        Destaque destaque = escolherDestaque(servicos);
        String subtipo;

        if (destaque.servico() instanceof ServicosEstetica) {
            subtipo = "estetica";
        } else if (destaque.servico() instanceof ServicosHospedagem) {
            subtipo = "hospedagem";
        } else if (destaque.servico() instanceof ServicosOutro) {
            subtipo = "transporte";
        } else if (destaque.servico() instanceof ServicosVeterinario) {
            subtipo = "veterinario";
        } else {
            subtipo = "servico";
        }

        System.out.println("Destaque: " + destaque.servico().getNome() + " (" + subtipo + "), criado em "
                + destaque.servico().getAnoCriacao() + ".");
        System.out.println("Motivo: " + destaque.justificativa());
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

/*

    Cadastrar um serviço

            1
            1
            Tosa de teste
            Servico criado para teste
            2024
            TESTE01
            45
            2

    Testar reserva e exceção

            3
            3
            4
            3
            2

    Testar busca, filtros e destaque

            5
            1
            5
            7
            8

     Json

            9
            10

*/


