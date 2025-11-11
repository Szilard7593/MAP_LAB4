package Repository;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private final Properties props = new Properties();

    public ConfigLoader(String path) {
        try (FileInputStream fis = new FileInputStream(path)) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Eroare la citirea fisierului de configurare: " + path, e);
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
}
