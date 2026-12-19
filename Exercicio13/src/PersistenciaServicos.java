import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaServicos {

    public static void salvar(List<Servico> servicos) {
        List<DadosServicos> dados = new ArrayList<>();

        for (Servico servico : servicos) {
            String tipo = servico.getCategoria().name();

            if (servico instanceof ServicosEstetica) {

                ServicosEstetica estetica = (ServicosEstetica) servico;

                dados.add(new DadosServicos(tipo, servico.getNome(), servico.getDescricao(), servico.getAnoCriacao(), servico.getCodigo(),
                        estetica.getDuracaoMinutos(), estetica.getMaxVagas(), 0, 0, 0, 0));

            } else if (servico instanceof ServicosHospedagem) {
                ServicosHospedagem hospedagem = (ServicosHospedagem) servico;

                dados.add(new DadosServicos(tipo, servico.getNome(), servico.getDescricao(), servico.getAnoCriacao(), servico.getCodigo(), 0, 0,
                        hospedagem.getDuracaoDiaria(), hospedagem.getMaxConjuntoCanil(), 0, 0));

            } else if (servico instanceof ServicosOutro) {
                ServicosOutro outro = (ServicosOutro) servico;

                dados.add(new DadosServicos(tipo, servico.getNome(), servico.getDescricao(), servico.getAnoCriacao(), servico.getCodigo(), 0, 0, 0, 0, outro.getDistanciaKm(), 0));

            } else if (servico instanceof ServicosVeterinario) {
                ServicosVeterinario veterinario = (ServicosVeterinario) servico;
                dados.add(new DadosServicos(tipo, servico.getNome(), servico.getDescricao(), servico.getAnoCriacao(), servico.getCodigo(),
                        0, 0, 0, 0, 0, veterinario.getIntervaloRetornoDias()
                ));
            }
        }



        try {ObjectMapper mapper = new ObjectMapper();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File("Exercicio13/servicos.json"), dados);
            System.out.println("Serviços salvos com sucesso");

        } catch (IOException erro) {
            System.out.println("Erro ao salvar, erro: " + erro.getMessage());
        }
    }

    public static List<Servico> carregar() {
        List<Servico> servicos = new ArrayList<>();

        try {ObjectMapper mapper = new ObjectMapper();
            DadosServicos[] dados = mapper.readValue(new File("Exercicio13/servicos.json"), DadosServicos[].class);

            for (DadosServicos dado : dados) {
                if ("ESTETICA".equals(dado.tipo())) {servicos.add(new ServicosEstetica(dado.nome(), dado.descricao(),
                        dado.anoCriacao(), dado.codigo(), dado.duracaoMinutos(), dado.maxVagas()));

                } else if ("HOSPEDAGEM".equals(dado.tipo())) {
                    servicos.add(new ServicosHospedagem(dado.nome(), dado.descricao(), dado.anoCriacao(),
                            dado.codigo(), dado.duracaoDiaria(), dado.maxConjuntoCanil()));

                } else if ("OUTRO".equals(dado.tipo())) {
                    servicos.add(new ServicosOutro(dado.nome(), dado.descricao(), dado.anoCriacao(),
                            dado.codigo(), dado.distanciaKm()));

                } else if ("VETERINARIO".equals(dado.tipo())) {
                    servicos.add(new ServicosVeterinario(dado.nome(), dado.descricao(), dado.anoCriacao(), dado.codigo(), dado.intervaloRetornoDias()));
                }
            }

            System.out.println("Servicos carregados com sucesso");

        } catch (IOException erro) {
            System.out.println("Erro ao carregar, erro: " + erro.getMessage());
        }

        return servicos;
    }

}
