package br.com.etechoracio.colmeia.Test;

import br.com.etechoracio.colmeia.Model.Abelha;
import br.com.etechoracio.colmeia.Model.Operaria;
import br.com.etechoracio.colmeia.Model.Rainha;
import br.com.etechoracio.colmeia.Model.Zangao;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Abelha> colmeia = new ArrayList<>();


        colmeia.add(new Operaria("Maya", 15, 4));
        colmeia.add(new Rainha("Elizabeth", 45, 500));
        colmeia.add(new Zangao("Buzz", 20, 2));

        double consumoTotalColmeia = 0;

        System.out.println("=== ROTINA DIÁRIA DA COLMEIA ===");

        for (Abelha abelhaAtual : colmeia) {
            abelhaAtual.executarAtividade();
            abelhaAtual.exibirInformacoes();

            consumoTotalColmeia += abelhaAtual.calcularConsumo();
            System.out.println("------------------------------------");
        }

        System.out.println("CONSUMO TOTAL DIÁRIO DA COLMEIA: " + consumoTotalColmeia + " mg");
    }
}