package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropReader {

    private Properties properties;

    public PropReader(String filePath){
        try{
            FileInputStream fls=new FileInputStream(filePath);
            properties=new Properties();
            properties.load(fls);
        }
        catch (IOException e){
            throw new RuntimeException("Could not read property file");
        }
    }

    public String get(String property){
        return properties.getProperty(property);
    }
}
