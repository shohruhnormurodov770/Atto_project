package uz.pdp.service;

import uz.pdp.entity.Card;
import uz.pdp.entity.Profile;
import uz.pdp.enums.ProfileRole;
import uz.pdp.enums.ProfileStatus;
import uz.pdp.repostory.ProfileRepository;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ProfileService {
    private final ProfileRepository profileRepository = new ProfileRepository();

    public void registration(String name, String surname, String phoneNumer, String password){
        if(profileRepository.findByPhone(phoneNumer).isPresent()){
            System.out.println("This phoneNumer already exists");
        }

        Profile profile = new Profile();
        profile.setId(UUID.randomUUID());
        profile.setName(name);
        profile.setSurname(surname);
        profile.setPhone_unique(phoneNumer);
        profile.setPassword(password);
        profile.setVisible(true);
        profile.setProfileRole(ProfileRole.USER);
        profile.setProfileStatus(ProfileStatus.ACTIVE);
        profile.setCreate_data(LocalDateTime.now());
        profileRepository.save(profile);
        System.out.println("Registration successfully");
    }

    public Profile login(String phoneNumer, String psw){

        Optional<Profile> optionalProfile = profileRepository.findByPhone(phoneNumer);

        if(optionalProfile.isEmpty()){
            System.out.println("User not found");
        }

        Profile profile = optionalProfile.get();

        if(!profile.getPassword().equals(psw)){
            System.out.println("Xato password");
            return null;
        }
        return profile;
    }
    public void profileList() {

        List<Profile> list = profileRepository.findAll();

        if (list.isEmpty()) {
            System.out.println("Profile list empty!");
            return;
        }

        for (Profile profile : list) {

            if (!profile.isVisible()) {
                continue; // o'chirilganlarni ko'rsatmaymiz
            }

            System.out.println("ID: " + profile.getId());
            System.out.println("Name: " + profile.getName());
            System.out.println("Surname: " + profile.getSurname());
            System.out.println("Phone: " + profile.getPhone_unique());
            System.out.println("Status: " + profile.getProfileStatus());
            System.out.println("Role: " + profile.getProfileRole());
            System.out.println("Created: " + profile.getCreate_data());
            System.out.println("------------------------------");
        }
    }


}
