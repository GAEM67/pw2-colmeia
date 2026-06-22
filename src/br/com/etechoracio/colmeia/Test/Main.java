package br.com.etechoracio.colmeia.Test;

import br.com.etechoracio.colmeia.Model.Abelha;
import br.com.etechoracio.colmeia.Model.Operaria;
import br.com.etechoracio.colmeia.Model.Rainha;
import br.com.etechoracio.colmeia.Model.Zangao;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       Operaria operaria = new Operaria("Flora", 15, 4);
       Rainha rainha = new Rainha("Aurora", 45, 500);
       Zangao zangao = new Zangao("Zeca", 20, 2);
        double consumoTotalColmeia = 0;

        System.out.println("=== ROTINA DIÁRIA DA COLMEIA ===");
        operaria.executarAtividade();
        operaria.exibirInformacoes();
        operaria.coletarRecursos();
        operaria.defenderColmeia();
        consumoTotalColmeia += operaria.calcularConsumo();
        System.out.println("----------------------------------");
        rainha.executarAtividade();
        rainha.exibirInformacoes();
        consumoTotalColmeia += rainha.calcularConsumo();
        System.out.println("----------------------------------");
        zangao.executarAtividade();
        zangao.exibirInformacoes();
        zangao.defenderColmeia();
        consumoTotalColmeia += zangao.calcularConsumo();
        System.out.println("----------------------------------");

        System.out.println("CONSUMO TOTAL DIÁRIO DA COLMEIA: " + consumoTotalColmeia + " mg");
    }
}