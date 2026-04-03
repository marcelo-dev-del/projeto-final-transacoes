package org.example.projetofinal;

import java.io.IOException;
import java.math.BigDecimal;

/**Aqui eu identifiquei possíveis fraudes considerando duas regras mais de 3 tentativas de login e valor acima de 1000
 * Depois filtrei essas transações e mostrei no console
 */

public class RelatorioFraude     {

    public static void main(String[] args) throws IOException {

        LeitorCSV.lerTransacoes()
                .filter(t -> t.getLoginAttempts() > 3
                        && t.getAmount().compareTo(new BigDecimal("1000")) > 0)
                .forEach(System.out::println);
    }
}

