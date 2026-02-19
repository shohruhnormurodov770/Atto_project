package uz.pdp.service;

import com.fasterxml.jackson.core.type.TypeReference;
import uz.pdp.entity.Terminal;
import uz.pdp.enums.TerminalStatus;
import uz.pdp.repostory.TerminalRepostory;
import uz.pdp.util.JsonUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TerminalService {
    private final TerminalRepostory terminalRepostory = new TerminalRepostory();

    public void createTerminal(String code, String address){
        if(terminalRepostory.findByCode(code).isPresent()){
            System.out.println("Bu terminal alaqachon qo`shilagan");
            return;
        }
        Terminal terminal = new Terminal();
        terminal.setId(UUID.randomUUID());
        terminal.setCode(code);
        terminal.setAddress(address);
        terminal.setTerminalStatus(TerminalStatus.ACTIVE);
        terminal.setVisible(true);
        terminal.setCreated_date(LocalDateTime.now());

        terminalRepostory.save(terminal);
        System.out.println("Terminal created");
    }
    public List<Terminal> getTerminalList(){
        return terminalRepostory.findAll();
    }
}