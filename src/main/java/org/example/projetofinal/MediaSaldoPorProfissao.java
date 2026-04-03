package org.example.projetofinal;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/** Aqui eu somei os saldos por profissão, contei quantas transações tem e depois dividi pra calcular a média
 *
 */
public class MediaSaldoPorProfissao {

    public static void main(String[] args) throws IOException {

        Map<String, BigDecimal> soma = new HashMap<>();
        Map<String, Integer> quantidade = new HashMap<>();


        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            String profissao = t.getOccupation();


            if (!soma.containsKey(profissao)) {
                soma.put(profissao, BigDecimal.ZERO);
                quantidade.put(profissao, 0);
            }

            soma.put(profissao, soma.get(profissao).add(t.getBalance()));
            quantidade.put(profissao, quantidade.get(profissao) + 1);
        }

        for (String profissao : soma.keySet()) {

            BigDecimal media = soma.get(profissao).divide(
                    BigDecimal.valueOf(quantidade.get(profissao)),
                    2,
                    java.math.RoundingMode.HALF_UP
            );

            System.out.println(profissao + ": R$ " + media);
        }
    }
}


