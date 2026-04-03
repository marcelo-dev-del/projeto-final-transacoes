package org.example.projetofinal;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe responsável por gerar um relatório estatístico em arquivo TXT.
 * Aqui eu gerei um relatório estatístico em um arquivo.
 * Primeiro contei quantas transações existem por canal.
 * Depois calculei a média de saldo por profissão.
 * No final, escrevi tudo em um arquivo .txt.
 */
public class EscritaRelatorioEstatistico {

    public static void main(String[] args) throws IOException {

        PrintWriter writer = new PrintWriter("relatorio_estatistico.txt");

        // -------------------------
        // Parte 7 - Volume por canal
        // -------------------------

        Map<Channel, Integer> contador = new HashMap<>();

        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            Channel canal = t.getChannel();

            if (contador.containsKey(canal)) {
                contador.put(canal, contador.get(canal) + 1);
            } else {
                contador.put(canal, 1);
            }
        }

        writer.println("Volume por Canal:");

        for (Channel canal : contador.keySet()) {
            writer.println(canal + ": " + contador.get(canal) + " transações");
        }

        writer.println();

        // -------------------------
        // Parte 8 - Média por profissão
        // -------------------------

        Map<String, BigDecimal> soma = new HashMap<>();
        Map<String, Integer> qtd = new HashMap<>();

        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            String prof = t.getOccupation();

            if (soma.containsKey(prof)) {
                soma.put(prof, soma.get(prof).add(t.getBalance()));
                qtd.put(prof, qtd.get(prof) + 1);
            } else {
                soma.put(prof, t.getBalance());
                qtd.put(prof, 1);
            }
        }

        writer.println("Média de Saldo por Profissão:");

        for (String prof : soma.keySet()) {

            BigDecimal media = soma.get(prof).divide(
                    BigDecimal.valueOf(qtd.get(prof)),
                    2,
                    java.math.RoundingMode.HALF_UP
            );

            writer.println(
                    prof + ": R$ " + media.toString().replace(".", ",")
            );
        }

        writer.close();

        System.out.println("Arquivo relatorio_estatistico.txt gerado com sucesso!");
    }
}
