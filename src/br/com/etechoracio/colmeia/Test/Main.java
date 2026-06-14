package br.com.etechoracio.colmeia.Test;

import br.com.etechoracio.colmeia.Model.Abelha;
import br.com.etechoracio.colmeia.Enums.TipoAbelha;

import java.util.ArrayList;

public class Main{
    public static void main(String[] args) {
        ArrayList<Abelha> colmeia = new ArrayList<>();


        colmeia.add(new Abelha("Maya", 15, TipoAbelha.OPERARIA, 4));
        colmeia.add(new Abelha("Elizabeth", 45, TipoAbelha.RAINHA, 500, true));
        colmeia.add(new Abelha("Buzz", 20, TipoAbelha.ZANGAO, 2, false));

        double consumoTotalColmeia = 0;

        System.out.println("=== ROTINA DIÁRIA DA COLMEIA ===");

        for (int i = 0; i < colmeia.size(); i++) {
            Abelha abelhaAtual = colmeia.get(i);

            abelhaAtual.executarAtividade();
            abelhaAtual.exibirInformacoes();

            consumoTotalColmeia += abelhaAtual.calcularConsumo();
            System.out.println("------------------------------------");
        }

        System.out.println("CONSUMO TOTAL DIÁRIO DA COLMEIA: " + consumoTotalColmeia + " mg");
    }
}
