package service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Produto;
import observer.ObservadorDisponibilidade;

public class AgenteLogistica implements ObservadorDisponibilidade {
    private List<String> regioesAtendidas;
    // Armazena: ID do Produto -> (Região -> Melhor Opção de Entrega)
    private Map<String, Map<String, String>> melhoresOpcoesPorProduto;

    public AgenteLogistica(List<String> regioesAtendidas) {
        this.regioesAtendidas = regioesAtendidas;
        this.melhoresOpcoesPorProduto = new HashMap<>();
    }

    public void monitorarProduto(Produto produto) {
        if (produto != null) {
            produto.adicionarObsDisponibilidade(this);
        }
    }

    @Override
    public void aoFicarDisponivel(Produto produto) {
        calcularMelhorEntrega(produto);
    }

    public void calcularMelhorEntrega(Produto produto) {
        Map<String, String> opcoesPorRegiao = new HashMap<>();

        for (String regiao : this.regioesAtendidas) {
            // Simulação do cálculo da melhor transportadora/prazo com base no frete base do produto
            double freteCalculado = calcularFreteRegional(produto.getFrete(), regiao);
            String opcao = String.format("Transportadora Expressa (%s) - R$ %.2f", regiao, freteCalculado);
            opcoesPorRegiao.put(regiao, opcao);
        }

        this.melhoresOpcoesPorProduto.put(produto.getId(), opcoesPorRegiao);

        System.out.println("[Agente de Logística]: Opções de entrega recalculadas para '" 
                + produto.getNome() + "' nas regiões: " + opcoesPorRegiao);
    }

    private double calcularFreteRegional(double freteBase, String regiao) {
        return switch (regiao.toUpperCase()) {
            case "NORDESTE" -> freteBase * 1.0;
            case "SUDESTE" -> freteBase * 1.1;
            case "SUL" -> freteBase * 1.2;
            case "CENTRO-OESTE" -> freteBase * 1.25;
            case "NORTE" -> freteBase * 1.4;
            default -> freteBase * 1.3;
        };
    }

    public Map<String, String> getOpcoesEntrega(String produtoId) {
        return Collections.unmodifiableMap(
            this.melhoresOpcoesPorProduto.getOrDefault(produtoId, Collections.emptyMap())
        );
    }
}
