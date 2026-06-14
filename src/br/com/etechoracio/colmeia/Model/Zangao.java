package br.com.etechoracio.colmeia.Model;

import br.com.etechoracio.colmeia.Enums.TipoAbelha;

public class Zangao extends Abelha {
    private int voosAcasalamento;

    public Zangao(String nome, int idade, int voosAcasalamento) {
        super(nome, idade, TipoAbelha.ZANGAO);
        this.voosAcasalamento = voosAcasalamento;
    }

    @Override
    public void executarAtividade() {
        System.out.println(getNome() + " está realizando voos de acasalamento.");
    }

    @Override
    public double calcularConsumo() {
        return 15.0 + (voosAcasalamento * 3.0);
    }
}