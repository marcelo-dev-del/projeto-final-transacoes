package org.example.projetofinal;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Classe responsável por gerar dois arquivos em paralelo:
 * um com transações de crédito e outro com transações de débito.
 */
public class AnalisadorAssincronoDataset {

    public static void main(String[] args) throws IOException {

        List<Transaction> transacoes = LeitorCSV.lerTransacoes().toList();

        CompletableFuture<Void> salvarCreditos =
                CompletableFuture.runAsync(() ->
                        salvarArquivo("transacoes_credito.txt", transacoes, TransactionType.Credit)
                );

        CompletableFuture<Void> salvarDebitos =
                CompletableFuture.runAsync(() ->
                        salvarArquivo("transacoes_debito.txt", transacoes, TransactionType.Debit)
                );

        // Espera os dois arquivos serem gerados
        CompletableFuture.allOf(salvarCreditos, salvarDebitos).join();

        System.out.println("Arquivos gerados: transacoes_credito.txt, transacoes_debito.txt");
    }

    /**
     * Salva em arquivo apenas as transações do tipo informado.
     */
    public static void salvarArquivo(String nomeArquivo, List<Transaction> transacoes, TransactionType tipo) {
        try (PrintWriter writer = new PrintWriter(nomeArquivo)) {

            for (Transaction t : transacoes) {
                if (t.getType() == tipo) {
                    writer.println(
                            t.getTransactionId() + "," +
                                    t.getTimestamp() + "," +
                                    t.getAmount()
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




