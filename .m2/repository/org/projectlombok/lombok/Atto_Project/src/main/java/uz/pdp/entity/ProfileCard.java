package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class ProfileCard {
    //3. ProfileCard(id,cardId,profileId,visible,created_date)
    private UUID id;
    private UUID cardid;
    private UUID profileid;
    private Boolean visible = true;
    private LocalDateTime created_date;
}
