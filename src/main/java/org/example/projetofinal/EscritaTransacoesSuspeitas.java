package org.example.projetofinal;

import java.io.IOException;
import java.io.PrintWriter;

/** Aqui eu filtrei as transações suspeitas, considerando mais de 3 tentativas de login
 *  salvei essas informações em um arquivo CSV
 */
public class EscritaTransacoesSuspeitas {

    public static void main(String[] args) throws IOException {

        PrintWriter writer = new PrintWriter("transacoes_suspeitas.csv");

        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            if (t.getLoginAttempts() > 3) {

                writer.print(t.getTransactionId());
                writer.print(",");
                writer.print(t.getTimestamp());
                writer.print(",");
                writer.print(t.getLoginAttempts());
                writer.print(",");
                writer.println(t.getAmount());
            }
        }

        writer.close();

        System.out.println("Arquivo gerado!");
    }
}