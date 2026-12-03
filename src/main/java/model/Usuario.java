package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario {
    private String id;
    private String nome;
    private String email;
    private List<Alerta> alertas;
    private List<String> notificacoesRecebidas;

    public Usuario(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.alertas = new ArrayList<>();
        this.notificacoesRecebidas = new ArrayList<>();
    }

    // --- Gerenciamento de Alertas ---

    public Alerta criarAlerta(Produto produto, boolean monitorarDisponibilidade, boolean monitorarPromocao) {
        Alerta novoAlerta = new Alerta(this, produto, monitorarDisponibilidade, monitorarPromocao);
        this.alertas.add(novoAlerta);
        return novoAlerta;
    }

    public void removerAlerta(Alerta alerta) {
        if (this.alertas.remove(alerta)) {
            alerta.cancelar();
        }
    }

    // --- Recebimento de Notificações ---

    public void receberNotificacao(String mensagem) {
        this.notificacoesRecebidas.add(mensagem);
        System.out.println("[Notificação para " + this.nome + " (" + this.email + ")]: " + mensagem);
    }

    // --- Getters ---

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public List<Alerta> getAlertas() {
        return Collections.unmodifiableList(this.alertas);
    }

    public List<String> getNotificacoesRecebidas() {
        return Collections.unmodifiableList(this.notificacoesRecebidas);
    }
}