package uz.pdp.repostory;

import com.fasterxml.jackson.core.type.TypeReference;
import uz.pdp.entity.Card;
import uz.pdp.util.JsonUtil;

import java.io.File;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CardRepository {

    private final String FILE_NAME = String.valueOf(new File("card.json"));

    public List<Card> findAll() {
        return JsonUtil.read(FILE_NAME, new TypeReference<List<Card>>() {});
    }

    public void saveAll(List<Card> list) {
        JsonUtil.write(FILE_NAME, list);
    }

    public Optional<Card> findByNumber(String number) {
        return findAll().stream()
                .filter(c -> c.getNumer().equals(number))
                .findFirst();
    }

    public void save(Card card) {
        List<Card> list = findAll();
        list.add(card);
        saveAll(list);
    }
}