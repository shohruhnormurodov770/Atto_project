package uz.pdp.service;

import uz.pdp.entity.*;
import uz.pdp.enums.CardStatus;
import uz.pdp.repostory.CardRepository;
import uz.pdp.repostory.ProfileRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class UserService {

    private final CardRepository cardRepository = new CardRepository();
    private final ProfileRepository profileCardRepository = new ProfileRepository();
    private final CardService cardService = new CardService();

    // ================= ADD CARD =================
    public void addCard(Profile profile, String number) {

        Optional<Card> optional = cardRepository.findByNumber(number);

        if (optional.isEmpty()) {
            System.out.println("Card not found!");
            return;
        }

        Card card = optional.get();

        if (card.getCardStatus() != CardStatus.ACTIVE) {
            System.out.println("Card blocked!");
            return;
        }


        ProfileCard profileCard = new ProfileCard();
        profileCard.setId(UUID.randomUUID());
        profileCard.setProfileid(profile.getId());
        profileCard.setCardid(card.getId());
        profileCard.setVisible(true);
        profileCard.setCreated_date(LocalDateTime.now());

        profileCardRepository.save(profileCard);

        System.out.println("Card added successfully!");
    }

    // ================= CARD LIST =================
    public void cardList(Profile profile) {

        Optional<Profile> list = profileCardRepository.findByPhone(profile.getPhone_unique());

        for (profileCardRepository pc : list) {

            Card card = cardRepository.findAll().stream()
                    .filter(c -> c.getId().equals(pc.getCardid()))
                    .findFirst().orElse(null);

            if (card == null) continue;

            System.out.println(
                    "Number: " + card.getNumer() +
                            ", Balance: " + card.getBalance() +
                            ", Status: " + card.getCardStatus() +
                            ", Joined: " + pc.getCreated_date()
            );
        }
    }

    // ================= DELETE CARD =================
    public void deleteCard(Profile profile, String number) {

        Optional<Card> optional = cardRepository.findByNumber(number);

        if (optional.isEmpty()) {
            System.out.println("Card not found!");
            return;
        }

        Card card = optional.get();

        List<Profile> list = profileCardRepository.findAll();

        for (ProfileCard pc : list) {
            if (pc.getProfileid().equals(profile.getId())
                    && pc.getCardid().equals(card.getId())) {

                pc.setVisible(false);
                profileCardRepository.saveAll(list);
                System.out.println("Card removed from profile!");
                return;
            }
        }

        System.out.println("Card not attached to you!");
    }

    // ================= REFILL =================
    public void refill(Profile profile, String number, double amount) {

        if (!isCardBelongsToUser(profile, number)) {
            System.out.println("Card does not belong to you!");
            return;
        }

        cardService.refill(number, amount);
    }

    // ================= MAKE PAYMENT =================
    public void makePayment(Profile profile, String number, String terminalCode, double amount) {

        if (!isCardBelongsToUser(profile, number)) {
            System.out.println("Card does not belong to you!");
            return;
        }

        cardService.makePayment(number, terminalCode, amount);
    }

    // ================= CHECK OWNERSHIP =================
    private boolean isCardBelongsToUser(Profile profile, String number) {

        Optional<Card> optional = cardRepository.findByNumber(number);

        if (optional.isEmpty()) return false;

        Card card = optional.get();

        return profileCardRepository.findByPhone(profile.getPhone_unique())
                .stream()
                .anyMatch(pc -> pc.getId().equals(card.getId()));
    }
}
