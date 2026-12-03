package model;

import java.util.ArrayList;
import java.util.List;
import observer.ObservadorDisponibilidade;
import observer.ObservadorPromocao;

public class Produto {
    private String id;
    private String nome;
    private String categoria;
    private String loja;
    private String linkAcesso;
    private double preco;
    private double frete;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    private List<ObservadorDisponibilidade> observadoresDisponibilidade;
    private List<ObservadorPromocao> observadoresPromocao;

    public Produto(String id, String nome, String categoria, String loja, String linkAcesso,
                   double preco, double frete, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.loja = loja;
        this.linkAcesso = linkAcesso;
        this.preco = preco;
        this.frete = frete;
        this.disponivel = disponivel;
        this.emPromocao = false;
        this.codigoPromocional = null;
        this.observadoresDisponibilidade = new ArrayList<>();
        this.observadoresPromocao = new ArrayList<>();
    }

    // --- Gerenciamento de Observadores ---

    public void adicionarObsDisponibilidade(ObservadorDisponibilidade obs) {
        if (obs != null && !this.observadoresDisponibilidade.contains(obs)) {
            this.observadoresDisponibilidade.add(obs);
        }
    }

    public void removerObsDisponibilidade(ObservadorDisponibilidade obs) {
        this.observadoresDisponibilidade.remove(obs);
    }

    public void adicionarObsPromocao(ObservadorPromocao obs) {
        if (obs != null && !this.observadoresPromocao.contains(obs)) {
            this.observadoresPromocao.add(obs);
        }
    }

    public void removerObsPromocao(ObservadorPromocao obs) {
        this.observadoresPromocao.remove(obs);
    }

    // --- Métodos de Mudança de Estado (Gatilhos) ---

    public void atualizarDisponibilidade(boolean novaDisponibilidade) {
        boolean estavaIndisponivel = !this.disponivel;
        this.disponivel = novaDisponibilidade;

        // Dispara a notificação apenas quando o produto passa a estar disponível
        if (estavaIndisponivel && this.disponivel) {
            notificarDisponibilidade();
        }
    }

    public void ativarPromocao(double novoPreco, String codigoPromocional) {
        this.preco = novoPreco;
        this.codigoPromocional = codigoPromocional;
        this.emPromocao = true;

        notificarPromocao();
    }

    public void encerrarPromocao(double precoOriginal) {
        this.preco = precoOriginal;
        this.codigoPromocional = null;
        this.emPromocao = false;
    }

    // --- Métodos de Notificação ---

    private void notificarDisponibilidade() {
        // Cria uma cópia da lista para evitar ConcurrentModificationException
        for (ObservadorDisponibilidade obs : new ArrayList<>(this.observadoresDisponibilidade)) {
            obs.aoFicarDisponivel(this);
        }
    }

    private void notificarPromocao() {
        for (ObservadorPromocao obs : new ArrayList<>(this.observadoresPromocao)) {
            obs.aoEntrarEmPromocao(this);
        }
    }

    // --- Getters e Setters auxiliares ---

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getLoja() {
        return loja;
    }

    public String getLinkAcesso() {
        return linkAcesso;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getFrete() {
        return frete;
    }

    public void setFrete(double frete) {
        this.frete = frete;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}