package org.example.projetofinal;

import java.io.IOException;
import java.math.BigDecimal;

/** Aqui eu fiz o resumo final.
 *Contei o total de transações e calculei o valor total movimentado.
 *Considerei crédito como soma e débito como subtração, e no final mostrei o resultado no console
 */

public class SumarioRelatorioConsole {

    public static void main(String[] args) throws IOException {

        int totalTransacoes = 0;
        BigDecimal total = BigDecimal.ZERO;

        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            totalTransacoes++;

            if (t.getType() == TransactionType.Credit) {
                total = total.add(t.getAmount());
            } else if (t.getType() == TransactionType.Debit) {
                total = total.subtract(t.getAmount());
            }
        }

        System.out.println("==============================================");
        System.out.println(" RELATÓRIO DE TRANSAÇÕES BANCÁRIAS - SUMÁRIO ");
        System.out.println("==============================================");
        System.out.println("Total de transações processadas: " + totalTransacoes);
        System.out.println("Valor total movimentado: R$ "
                + total.toString().replace(".", ","));
        System.out.println("==============================================");
    }
}
