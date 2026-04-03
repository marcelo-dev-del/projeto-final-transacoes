package org.example.projetofinal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Classe que serve para identificar transações suspeitas.
 * Considera suspeitas aquelas com mais de 3 tentativas de login.
 */

public class DetectaAlertasAcesso {

    public static void main(String[] args) throws IOException {

        // Lê o arquivo CSV linha por linha
        Files.lines(Path.of("src/main/resources/bank_transactions_data_2.csv"))

                .skip(1) // pula cabeçalho

                // transforma cada linha em objeto
                .map(Transaction::fromCSV)

                // filtra apenas transações com mais de 3 tentativas de login
                .filter(transaction -> transaction.getLoginAttempts() > 3)

                .map(Transaction::getTransactionId) // pega só o ID
                .forEach(System.out::println);
    }
}