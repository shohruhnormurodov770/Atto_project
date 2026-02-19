package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.enums.ProfileRole;
import uz.pdp.enums.ProfileStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Profile {
    //name,surname,phone unique,pswd,created_date,visible,status,role
    private UUID id;
    private String name;
    private String surname;
    private String phone_unique;
    private String password;
    private LocalDateTime create_data;
    private boolean visible = true;
    private ProfileStatus profileStatus;
    private ProfileRole profileRole;
}
