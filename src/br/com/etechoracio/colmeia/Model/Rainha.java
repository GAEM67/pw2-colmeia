package br.com.etechoracio.colmeia.Model;

import br.com.etechoracio.colmeia.Enums.TipoAbelha;

public class Rainha extends Abelha {
    private int ovosPorDia;

    public Rainha(String nome, int idade, int ovosPorDia) {
        super(nome, idade, TipoAbelha.RAINHA);
        this.ovosPorDia = ovosPorDia;
    }

    @Override
    public void executarAtividade() {
        System.out.println(getNome() + " está pondo ovos para aumentar a colônia.");
    }

    @Override
    public double calcularConsumo() {
        return 20.0 + (ovosPorDia * 0.01);
    }
}
