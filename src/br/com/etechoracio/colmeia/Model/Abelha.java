package br.com.etechoracio.colmeia.Model;

import br.com.etechoracio.colmeia.Enums.TipoAbelha;

public abstract class Abelha {
    private String nome;
    private int idade;
    private TipoAbelha tipo;


    public Abelha(String nome, int idade, TipoAbelha tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public TipoAbelha getTipo() {
        return tipo;
    }

    public abstract void executarAtividade();
    public abstract double calcularConsumo();

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome + " | Tipo: " + tipo + " | Idade: " + idade + " dias | Consumo: " + calcularConsumo() + " mg");
    }
}