package uz.pdp.service;

import uz.pdp.entity.Card;
import uz.pdp.entity.Terminal;
import uz.pdp.entity.Transaction;
import uz.pdp.enums.CardStatus;
import uz.pdp.enums.TerminalStatus;
import uz.pdp.enums.TransactionType;
import uz.pdp.repostory.CardRepository;
import uz.pdp.repostory.TerminalRepostory;
import uz.pdp.repostory.TransactionRepostory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CardService {
    private final CardRepository cardRepository = new CardRepository();
    private final TerminalRepostory terminalRepostory = new TerminalRepostory();
    private final TransactionRepostory transactionRepostory = new TransactionRepostory();

    private final String COMPANY_CARD = "9999999999999999";


    public void createCard(String numer, String expData){
        if(cardRepository.findByNumber(numer).isPresent()){
            System.out.println("Karta oldin qo`shilgan");
            return;
        }

        Card card = new Card();
        card.setId(UUID.randomUUID());
        card.setNumer(numer);
        card.setExp_data(expData);
        card.setBalance((double) 0);
        card.setCardStatus(CardStatus.ACTIVE);
        card.setVisible(true);
        card.setCreated_date(LocalDateTime.now());
        cardRepository.save(card);
        System.out.println("Carta yaratildi");
    }
    public List<Card> getCardList(){
        return cardRepository.findAll();
    }

    public void cardList(){
        List<Card> list = cardRepository.findAll();

        for(Card card: list){
            if(!card.isVisible())continue;
            System.out.println(
                    "Numer: "+card.getNumer()+
                    ", Balance: "+card.getBalance()+
                    ", Status: "+card.getCardStatus()+
                    ", Created: "+card.getCreated_date()
            );
        }
    }

    public void updateCard(String numer, String expData){
        Optional<Card> optionalCard = cardRepository.findByNumber(numer);

        if(optionalCard.isEmpty()){
            System.out.println("Card not found");
            return;
        }

        Card card = optionalCard.get();
        card.setExp_data(expData);

        cardRepository.saveAll(cardRepository.findAll());
        System.out.println("Card updated");
    }

    public void changeStatus(String numer){
        Optional<Card> optionalCard = cardRepository.findByNumber(numer);

        if(optionalCard.isEmpty()){
            System.out.println("Card not found");
            return;
        }

        Card card = optionalCard.get();

        if(card.getCardStatus()==CardStatus.ACTIVE){
            card.setCardStatus(CardStatus.BLOCK);
        }else {
            card.setCardStatus(CardStatus.ACTIVE);
        }

        cardRepository.saveAll(cardRepository.findAll());
        System.out.println("Status changed");
    }

    public void deleteCard(String numer){
        Optional<Card> optionalCard = cardRepository.findByNumber(numer);

        if(optionalCard.isEmpty()){
            System.out.println("Card not found");
        }

        Card card = optionalCard.get();
        card.setVisible(false);

        cardRepository.saveAll(cardRepository.findAll());
        System.out.println("Card deleted");
    }

    public void refill(String number, double amount) {

        Optional<Card> optional = cardRepository.findByNumber(number);

        if (optional.isEmpty()) {
            System.out.println("Card not found!");
            return;
        }

        Card card = optional.get();

        if (card.getCardStatus() != CardStatus.ACTIVE) {
            System.out.println("Card is blocked!");
            return;
        }

        card.setBalance(card.getBalance() + amount);

        Transaction transaction = new Transaction();
        transaction.setId(UUID.randomUUID());
        transaction.setCard_id(card.getId());
        transaction.setAmount(amount);
        transaction.setType(TransactionType.ReFill);
        transaction.setCreated_date(LocalDateTime.now());

        transactionRepostory.save(transaction);
        cardRepository.saveAll(cardRepository.findAll());

        System.out.println("Balance refilled!");
    }
    public void makePayment(String number, String terminalCode, double amount) {

        Optional<Card> cardOptional = cardRepository.findByNumber(number);
        Optional<Terminal> terminalOptional = terminalRepostory.findByCode(terminalCode);

        if (cardOptional.isEmpty()) {
            System.out.println("Card not found!");
            return;
        }

        if (terminalOptional.isEmpty()) {
            System.out.println("Terminal not found!");
            return;
        }

        Card card = cardOptional.get();
        Terminal terminal = terminalOptional.get();

        if (card.getCardStatus() != CardStatus.ACTIVE) {
            System.out.println("Card blocked!");
            return;
        }

        if (terminal.getTerminalStatus() != TerminalStatus.ACTIVE) {
            System.out.println("Terminal blocked!");
            return;
        }

        if (card.getBalance() < amount) {
            System.out.println("Not enough balance!");
            return;
        }

        // user balance kamayadi
        card.setBalance(card.getBalance() - amount);

        // company balance oshadi
        Card companyCard = cardRepository.findByNumber(COMPANY_CARD).orElse(null);

        if (companyCard != null) {
            companyCard.setBalance(companyCard.getBalance() + amount);
        }

        // transaction yoziladi
        Transaction transaction = new Transaction();
        transaction.setId(UUID.randomUUID());
        transaction.setCard_id(card.getId());
        transaction.setTerminal_id(terminal.getId());
        transaction.setAmount(amount);
        transaction.setType(TransactionType.Payment);
        transaction.setCreated_date(LocalDateTime.now());

        transactionRepostory.save(transaction);
        cardRepository.saveAll(cardRepository.findAll());

        System.out.println("Payment successful!");
    }
}

