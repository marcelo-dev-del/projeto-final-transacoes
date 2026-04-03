package org.example.projetofinal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe que representa uma transação bancária.
 * Cada objeto corresponde a uma linha do arquivo CSV.
 */

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    private String transactionId;
    private String accountId;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private TransactionType type;
    private Channel channel;
    private String occupation;
    private int loginAttempts;
    private BigDecimal balance;

    public static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static Transaction fromCSV(String row) {
        String[] campos = row.split(",");

        return Transaction.builder()
                .transactionId(campos[0])
                .accountId(campos[1])
                .amount(new BigDecimal(campos[2]))
                .timestamp(LocalDateTime.parse(campos[3], FORMATTER))
                .type(TransactionType.valueOf(campos[4]))
                .channel(Channel.valueOf(campos[9]))
                .occupation(campos[11])
                .loginAttempts(Integer.parseInt(campos[13]))
                .balance(new BigDecimal(campos[14]))
                .build();
    }
}