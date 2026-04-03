package org.example.projetofinal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
/**
 * Classe responsável por ler o arquivo CSV
 * e converter cada linha em um objeto Transaction.
 */
public class LeitorCSV {

    private static final String CAMINHO_CSV = "src/main/resources/bank_transactions_data_2.csv";

    public static Stream<Transaction> lerTransacoes() throws IOException {
        return Files.lines(Path.of(CAMINHO_CSV))
                .skip(1) // pula o cabeçalho do arquivo.
                .map(Transaction::fromCSV); // converte cada linha em objeto
    }
}