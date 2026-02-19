package uz.pdp.controller;

import uz.pdp.service.CardService;
import uz.pdp.service.ProfileService;
import uz.pdp.service.TerminalService;
import uz.pdp.service.TransactionService;

import java.util.Scanner;

public class AdminController {
    private final CardService cardService = new CardService();
    private final ProfileService profileService = new ProfileService();
    private final TerminalService terminalService = new TerminalService();
    private final TransactionService transactionService = new TransactionService();
    private final Scanner scannerInt = new Scanner(System.in);
    private final Scanner scannerStr = new Scanner(System.in);

    public void adminMeyu(){
        while (true){
            System.out.println("""
                    *** ADMIN MENU ***
                    
                      (Card)
                    1. Create Card
                    2. Card List
                    3. Update Card
                    4. Change Card Status
                    5. Delete Card
                     (Terminal)
                    6. Create Terminal
                    7. Terminal List
                    8. Update Terminal
                    9. Change Terminal Status
                    10. Delete Terminal
                     (Profile)
                    11. Profile List
                    12. Change Profile Status
                     (Transaction)
                    13. Transaction List
                    14. Company Card Balance
                     (Statistic)
                    15. Bugungi to'lovlar
                    16. Kunlik to'lovlar
                    17. Oraliq to'lovlar
                    18. Transaction by Terminal
                    19. Transaction by Card
                    0. Exit""");
            System.out.print("Choose one=> ");
            String choose = scannerStr.nextLine();

            switch (choose){
                case "1"-> createCard();
                case "2"-> cardService.getCardList();
                case "3"-> updateCard();
                case "4"-> changeCardtaStus();
                case "5"-> deleteCard();
                case "6"-> createTerminal();
                case "7"-> terminalService.getTerminalList();
                case "8"-> updateTerminal();
                case "9"-> chaneTerminalStatus();
                case "10"->deleteTerminal();
                case "11"->profileService.profileList();
                case "12"-> changeProfileStatus();
                case "13"->transactionService.transactionList();
                case "14"->transactionService.companyBalance();
                case "16"->dailyPayments();
                case "17" -> intervalPayments();
                case "18" -> transactionByTerminal();
                case "19" -> transactionByCard();

                case "0" -> {
                    return;
                }
                default -> System.out.println("Wrong choice!");
            }

        }
    }

    private void transactionByCard() {
    }

    private void transactionByTerminal() {

    }

    private void intervalPayments() {



    }

    private void dailyPayments() {
    }

    private void changeProfileStatus() {
    }

    private void deleteTerminal() {
    }

    private void chaneTerminalStatus() {
    }

    private void updateTerminal() {
    }

    private void createTerminal() {
    }

    private void deleteCard() {
    }

    private void changeCardtaStus() {
    }

    private void updateCard() {
    }


    //Mothods
    private void createCard() {
        System.out.print("Raqamini kiriting=> ");
        String numer = scannerStr.nextLine();
        System.out.print("Enter exp date (MM/yy)=> ");
        String expdata = scannerStr.nextLine();
        cardService.createCard(numer,expdata);

    }

}
