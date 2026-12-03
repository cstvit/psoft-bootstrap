package model;

import java.util.UUID;
import observer.ObservadorDisponibilidade;
import observer.ObservadorPromocao;

public class Alerta implements ObservadorDisponibilidade, ObservadorPromocao {
    private String id;
    private Usuario usuario;
    private Produto produto;
    private boolean monitorandoDisponibilidade;
    private boolean monitorandoPromocao;

    public Alerta(Usuario usuario, Produto produto, boolean monitorarDisponibilidade, boolean monitorarPromocao) {
        this.id = UUID.randomUUID().toString();
        this.usuario = usuario;
        this.produto = produto;
        this.monitorandoDisponibilidade = monitorarDisponibilidade;
        this.monitorandoPromocao = monitorarPromocao;

        registrarNoProduto();
    }

    private void registrarNoProduto() {
        if (this.monitorandoDisponibilidade) {
            this.produto.adicionarObsDisponibilidade(this);
        }
        if (this.monitorandoPromocao) {
            this.produto.adicionarObsPromocao(this);
        }
    }

    public void cancelar() {
        if (this.monitorandoDisponibilidade) {
            this.produto.removerObsDisponibilidade(this);
            this.monitorandoDisponibilidade = false;
        }
        if (this.monitorandoPromocao) {
            this.produto.removerObsPromocao(this);
            this.monitorandoPromocao = false;
        }
    }

    // --- Reações aos Eventos do Produto ---

    @Override
    public void aoFicarDisponivel(Produto produto) {
        String mensagem = String.format(
            "O produto '%s' voltou a ficar disponível na loja %s! Acesse em: %s",
            produto.getNome(),
            produto.getLoja(),
            produto.getLinkAcesso()
        );
        this.usuario.receberNotificacao(mensagem);
    }

    @Override
    public void aoEntrarEmPromocao(Produto produto) {
        String mensagem = String.format(
            "O produto '%s' entrou em promoção na loja %s por R$ %.2f! Acesse em: %s | Código promocional: %s",
            produto.getNome(),
            produto.getLoja(),
            produto.getPreco(),
            produto.getLinkAcesso(),
            produto.getCodigoPromocional()
        );
        this.usuario.receberNotificacao(mensagem);
    }

    // --- Getters ---

    public String getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Produto getProduto() {
        return produto;
    }

    public boolean isMonitorandoDisponibilidade() {
        return monitorandoDisponibilidade;
    }

    public boolean isMonitorandoPromocao() {
        return monitorandoPromocao;
    }
}