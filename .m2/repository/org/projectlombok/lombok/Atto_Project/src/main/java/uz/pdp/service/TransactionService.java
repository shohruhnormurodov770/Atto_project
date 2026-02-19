package uz.pdp.service;
import uz.pdp.entity.Card;
import uz.pdp.entity.Terminal;
import uz.pdp.entity.Transaction;
import uz.pdp.repostory.CardRepository;
import uz.pdp.repostory.ProfileRepository;
import uz.pdp.repostory.TerminalRepostory;
import uz.pdp.repostory.TransactionRepostory;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionService {

    private final TransactionRepostory transactionRepository = new TransactionRepostory();
    private final CardRepository cardRepository = new CardRepository();
    private final TerminalRepostory terminalRepository = new TerminalRepostory();

    // ================= 13. Transaction List =================
    public void transactionList() {

        List<Transaction> list = transactionRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Transaction::getCreated_date).reversed())
                .collect(Collectors.toList());

        for (Transaction t : list) {

            Card card = cardRepository.findAll().stream()
                    .filter(c -> c.getId().equals(t.getCard_id()))
                    .findFirst().orElse(null);

            Terminal terminal = terminalRepository.findAll().stream()
                    .filter(tr -> tr.getId().equals(t.getTerminal_id()))
                    .findFirst().orElse(null);

            System.out.println(
                    "Card: " + (card != null ? card.getNumer() : "") +
                            ", Terminal: " + (terminal != null ? terminal.getCode() : "") +
                            ", Address: " + (terminal != null ? terminal.getAddress() : "") +
                            ", Amount: " + t.getAmount() +
                            ", Date: " + t.getCreated_date()
            );
        }
    }

    // ================= 14. Company Balance =================
    public void companyBalance() {

        String COMPANY_CARD = "9999999999999999";

        Card companyCard = cardRepository.findByNumber(COMPANY_CARD).orElse(null);

        if (companyCard == null) {
            System.out.println("Company card not found!");
            return;
        }

        System.out.println("Company Balance: " + companyCard.getBalance());
    }



}

