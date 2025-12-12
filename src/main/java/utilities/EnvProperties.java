package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class EnvProperties {

    public static Properties load(){
        Properties prop = new Properties();
        try{
            FileInputStream fis = new FileInputStream("src/main/resources/globaldata.properties");
            prop.load(fis);
        }catch (IOException e){
            e.printStackTrace();
        }
        return prop;
    }
}
