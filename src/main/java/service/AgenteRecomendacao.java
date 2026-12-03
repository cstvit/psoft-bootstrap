package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Produto;
import observer.ObservadorPromocao;

public class AgenteRecomendacao implements ObservadorPromocao {
    // Armazena: Categoria -> Lista de Produtos Recomendados
    private Map<String, List<Produto>> recomendadosPorCategoria;

    public AgenteRecomendacao() {
        this.recomendadosPorCategoria = new HashMap<>();
    }

    public void monitorarProduto(Produto produto) {
        if (produto != null) {
            produto.adicionarObsPromocao(this);
        }
    }

    @Override
    public void aoEntrarEmPromocao(Produto produto) {
        atualizarRecomendados(produto.getCategoria(), produto);
    }

    public void atualizarRecomendados(String categoria, Produto produto) {
        this.recomendadosPorCategoria.putIfAbsent(categoria, new ArrayList<>());
        List<Produto> listaCategoria = this.recomendadosPorCategoria.get(categoria);

        if (!listaCategoria.contains(produto)) {
            listaCategoria.add(produto);
        }

        System.out.println("[Agente de Recomendação]: Lista da categoria '" + categoria 
                + "' atualizada com o produto em promoção '" + produto.getNome() + "' (R$ " 
                + String.format("%.2f", produto.getPreco()) + ").");
    }

    public List<Produto> getRecomendadosPorCategoria(String categoria) {
        return Collections.unmodifiableList(
            this.recomendadosPorCategoria.getOrDefault(categoria, Collections.emptyList())
        );
    }
}
