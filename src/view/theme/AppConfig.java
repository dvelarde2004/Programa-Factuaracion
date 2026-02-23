package view.theme;

import java.io.*;
import java.util.Properties;

public class AppConfig {

    private static final String FILE = "config.properties";
    private static Properties props = new Properties();

    static {
        try {
            File f = new File(FILE);
            if (f.exists()) {
                props.load(new FileInputStream(f));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getLogoPath() {
        return props.getProperty("logoPath", null);
    }

    public static void setLogoPath(String path) {
        props.setProperty("logoPath", path);
        save();
    }

    private static void save() {
        try {
            props.store(new FileOutputStream(FILE), "Configuración de la aplicación");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
