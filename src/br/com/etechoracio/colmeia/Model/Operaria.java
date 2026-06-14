package br.com.etechoracio.colmeia.Model;

import br.com.etechoracio.colmeia.Enums.TipoAbelha;

public class Operaria extends Abelha {
    private int horasDeVoo;

    public Operaria(String nome, int idade, int horasDeVoo) {
        super(nome, idade, TipoAbelha.OPERARIA);
        this.horasDeVoo = horasDeVoo;
    }

    @Override
    public void executarAtividade() {
        System.out.println(getNome() + " está coletando néctar/cuidando da colmeia.");
    }

    @Override
    public double calcularConsumo() {
        return 10.0 + (horasDeVoo * 2.0);
    }
}
