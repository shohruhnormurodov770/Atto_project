package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.enums.CardStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Card {
    //2. Card (number,exp_date,balance,status,visible,created_date)
    private UUID id;
    private String numer;
    private String exp_data;
    private Double balance;
    private CardStatus cardStatus;
    private boolean visible = true;
    private LocalDateTime created_date;
}
