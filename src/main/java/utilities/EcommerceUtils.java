package utilities;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EcommerceUtils {


    public static List<HashMap<String,String>> readJsonData(String path){
        try {
            String jsonContent =  FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
            });

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
