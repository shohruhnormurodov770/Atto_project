package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.enums.TerminalStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Terminal {
    //4. Terminal (code,address,status,visible,created_date)
    private Long id;
    private String code;
    private String address;
    private TerminalStatus terminalStatus;
    private Boolean visible = true;
    private LocalDateTime created_date;
}
