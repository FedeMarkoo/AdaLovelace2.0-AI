package com.example.appsistentedecocina.data;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class BDInterfaz {

	private static SessionFactory factory;
	private static Session session = conectar();

	public static Session conectar() {
		boolean conectado = false;
		while (!conectado)
			try {
				Configuration conf = new Configuration();
				conf.configure("BaseDeDatos/hibernate.cfg.xml");
				factory = conf.buildSessionFactory();
				session = factory.openSession();
				conectado = true;
				return session;
			} catch (Exception e) {
				e.printStackTrace();
				conectado = false;
			}
		return null;
	}

}
