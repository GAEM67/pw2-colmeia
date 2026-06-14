package br.com.etechoracio.colmeia.Model;

import br.com.etechoracio.colmeia.Enums.TipoAbelha;

public class Abelha {
    private String nome;
    private int idade;
    private TipoAbelha tipo;


    private int horasDeVoo;
    private int ovosPorDia;
    private int voosAcasalamento;

    public Abelha(String nome, int idade, TipoAbelha tipo, int horasDeVoo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        this.horasDeVoo = horasDeVoo;
    }

    public Abelha(String nome, int idade, TipoAbelha tipo, int dadoEspecifico, boolean ehRainha) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        if (ehRainha) {
            this.ovosPorDia = dadoEspecifico;
        } else {
            this.voosAcasalamento = dadoEspecifico;
        }
    }

    public String getNome() {
        return nome;
    }

    public void executarAtividade() {
        if (tipo == TipoAbelha.OPERARIA) {
            System.out.println(nome + " está coletando néctar/cuidando da colmeia.");
        } else if (tipo == TipoAbelha.RAINHA) {
            System.out.println(nome + " está pondo ovos para aumentar a colônia.");
        } else if (tipo == TipoAbelha.ZANGAO) {
            System.out.println(nome + " está realizando voos de acasalamento.");
        }
    }

    public double calcularConsumo() {
        if (tipo == TipoAbelha.OPERARIA) {
            return 10.0 + (horasDeVoo * 2.0);
        } else if (tipo == TipoAbelha.RAINHA) {
            return 20.0 + (ovosPorDia * 0.01);
        } else if (tipo == TipoAbelha.ZANGAO) {
            return 15.0 + (voosAcasalamento * 3.0);
        }
        return 0.0;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome + " | Tipo: " + tipo + " | Idade: " + idade + " dias | Consumo: " + calcularConsumo() + " mg");
    }
}