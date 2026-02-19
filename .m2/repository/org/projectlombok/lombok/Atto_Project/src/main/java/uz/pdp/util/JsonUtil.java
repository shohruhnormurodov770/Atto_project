package uz.pdp.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import uz.pdp.entity.Card;
import uz.pdp.entity.Profile;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

public class JsonUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        objectMapper.findAndRegisterModules();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }
    /// /////////////WRITE
    public static <T> void write(String fileName, List<T> data){
        try {
            objectMapper.writeValue(new File(fileName), data);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    /// ///////////READ
    public static <T> List<T> read(String fileName, TypeReference<List<T>> type){
        try {
            File file = new File(fileName);
            if(!file.exists()||file.length()==0){
                return new LinkedList<>();
            }

            return objectMapper.readValue(file, type);
        }catch (Exception e){
            return new LinkedList<>();
        }
    }


}
