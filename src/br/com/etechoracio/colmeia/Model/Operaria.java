package br.com.etechoracio.colmeia.Model;

import br.com.etechoracio.colmeia.Enums.TipoAbelha;

public class Operaria extends Abelha implements Coletor, Defensor {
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

    @Override
    public void coletarRecursos() {
        System.out.println("Coletando néctar");
    }

    @Override
    public void defenderColmeia() {
        System.out.println("Defendendo a colmeia");
    }
}
