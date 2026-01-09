package com.project1.Hibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Execution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User u1=new User();
		u1.setuId(101);
		u1.setuName("cookie");
		u1.setuDept("Computers");
		u1.setUsalary(99999.99);
		u1.setUphNo(9874563210L);
		
		Configuration cfg=new Configuration();
		cfg.configure("com\\project1\\Hibernate1\\Hibernate.cfg.xml");
		cfg.addAnnotatedClass(User.class);
		SessionFactory sf=cfg.buildSessionFactory();
		Session ses=sf.openSession();
		Transaction tx=ses.beginTransaction();
		ses.save(u1);
		tx.commit();
        ses.clear();
        sf.close();
        
	}

}
