package uz.pdp.repostory;
import com.fasterxml.jackson.core.type.TypeReference;
import uz.pdp.entity.Profile;
import uz.pdp.util.JsonUtil;

import java.io.File;
import java.util.List;
import java.util.Optional;

public class ProfileRepository {

    private final String fileName = "profile.json";

    public List<Profile> findAll() {
        return JsonUtil.read(fileName, new TypeReference<List<Profile>>() {});
    }

    public void saveAll(List<Profile> list) {
        JsonUtil.write(fileName, list);
    }

    public Optional<Profile> findByPhone(String phone) {
        return findAll().stream()
                .filter(p -> p.getPhone_unique().equals(phone))
                .findFirst();
    }

    public void save(Profile profile) {
        List<Profile> list = findAll();
        list.add(profile);
        saveAll(list);
    }
}
