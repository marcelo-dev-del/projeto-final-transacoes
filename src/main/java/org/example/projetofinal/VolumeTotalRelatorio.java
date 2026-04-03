package org.example.projetofinal;

import java.io.IOException;
import java.math.BigDecimal;

public class VolumeTotalRelatorio {

    public static void main(String[] args) throws IOException {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            if (t.getType() == TransactionType.Credit) {
                total = total.add(t.getAmount());
            } else if (t.getType() == TransactionType.Debit) {
                total = total.subtract(t.getAmount());
            }
        }

        System.out.println("Valor total movimentado: R$ "
                + total.toString().replace(".", ","));
    }
}