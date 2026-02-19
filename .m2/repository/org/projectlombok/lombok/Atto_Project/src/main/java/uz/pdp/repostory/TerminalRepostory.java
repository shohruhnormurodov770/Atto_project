package uz.pdp.repostory;

import com.fasterxml.jackson.core.type.TypeReference;
import uz.pdp.entity.Terminal;
import uz.pdp.util.JsonUtil;

import java.util.List;
import java.util.Optional;

public class TerminalRepostory {
    private final String fileName = "terminal.json";

    public List<Terminal> findAll() {
        return JsonUtil.read(fileName, new TypeReference<List<Terminal>>() {});
    }

    public void saveAll(List<Terminal> list) {
        JsonUtil.write(fileName, list);
    }

    public Optional<Terminal> findByCode(String code) {
        return findAll().stream()
                .filter(t -> t.getCode().equals(code))
                .findFirst();
    }

    public void save(Terminal terminal) {
        List<Terminal> list = findAll();
        list.add(terminal);
        saveAll(list);
    }
}
