package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.enums.TransactionType;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Transaction {
    //5. Transactions (card_id,amount,terminal_id,type,created_date)
    private UUID id;
    private UUID card_id;
    private Double amount;
    private Long terminal_id;
    private TransactionType type;
    private LocalDateTime created_date;
}
