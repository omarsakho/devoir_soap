package com.samanecorporation.metier.config;

import java.util.Properties;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.samanecorporation.metier.entity.SectorEntity;
import com.samanecorporation.metier.entity.ClassEntity;

public class HibernateUtil {

	private static SessionFactory sessionFactory;
	private static final Logger LOG = LoggerFactory.getLogger(HibernateUtil.class);

	private HibernateUtil() {}

	public static SessionFactory getSessionFactory() {
		if (sessionFactory == null) {
			try {
				PropertiesReader reader = new PropertiesReader("database.properties");
				Configuration configuration = new Configuration();
				Properties settings = new Properties();

				settings.put(AvailableSettings.DRIVER, "com.mysql.cj.jdbc.Driver");
				settings.put(AvailableSettings.URL, reader.getProperty("db.urlDev"));
				settings.put(AvailableSettings.USER, reader.getProperty("db.username"));
				settings.put(AvailableSettings.PASS, reader.getProperty("db.password"));
				settings.put(AvailableSettings.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
				settings.put(AvailableSettings.HBM2DDL_AUTO, "update"); // création automatique des tables
				settings.put(AvailableSettings.SHOW_SQL, "true");
				settings.put(AvailableSettings.FORMAT_SQL, "true");
				settings.put(AvailableSettings.CURRENT_SESSION_CONTEXT_CLASS, "thread");

				configuration.setProperties(settings);

				// Enregistre les entités
				configuration.addAnnotatedClass(SectorEntity.class);
				configuration.addAnnotatedClass(ClassEntity.class);

				ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
						.applySettings(configuration.getProperties()).build();

				sessionFactory = configuration.buildSessionFactory(serviceRegistry);

			} catch (Exception e) {
				LOG.error("Erreur lors de la création de SessionFactory : {}", e.getMessage(), e);
			}
		}
		return sessionFactory;
	}
}
