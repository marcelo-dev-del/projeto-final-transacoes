package org.example.projetofinal;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

/** Aqui eu ordenei as transações pelo valor do maior para o menor, peguei as três maiores e exibi no console com os dados formatados
 */

public class TopTransacoesRelatorio {

    public static void main(String[] args) throws IOException {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int contador = 1;

        for (Transaction t : LeitorCSV.lerTransacoes()
                .sorted((a, b) -> b.getAmount().compareTo(a.getAmount()))
                .limit(3)
                .toList()) {

            System.out.println(
                    contador + ". ID: " + t.getTransactionId()
                            + " | Valor: R$ " + t.getAmount().toString().replace(".", ",")
                            + " | Conta: " + t.getAccountId()
                            + " | Data: " + t.getTimestamp().format(formatter)
            );

            contador++;
        }
    }
}