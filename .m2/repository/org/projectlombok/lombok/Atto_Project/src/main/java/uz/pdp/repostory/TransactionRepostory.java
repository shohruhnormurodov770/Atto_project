package uz.pdp.repostory;

import com.fasterxml.jackson.core.type.TypeReference;
import uz.pdp.entity.Transaction;
import uz.pdp.util.JsonUtil;

import java.util.List;

public class TransactionRepostory {
    private final String fileName = "transaction.json";

    public List<Transaction> findAll() {
        return JsonUtil.read(fileName, new TypeReference<List<Transaction>>() {});
    }

    public void saveAll(List<Transaction> list) {
        JsonUtil.write(fileName, list);
    }

    public void save(Transaction transaction) {
        List<Transaction> list = findAll();
        list.add(transaction);
        saveAll(list);
    }
}