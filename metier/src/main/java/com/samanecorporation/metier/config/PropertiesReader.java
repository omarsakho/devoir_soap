package com.samanecorporation.metier.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesReader {
    private Properties properties;

    public PropertiesReader(String propertyFileName) throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream(propertyFileName);
        if(is == null) throw new IOException("Fichier properties introuvable : " + propertyFileName);
        properties = new Properties();
        properties.load(is);
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
