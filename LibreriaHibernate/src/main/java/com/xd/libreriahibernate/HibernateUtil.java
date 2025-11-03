package com.xd.libreriahibernate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author Matías
 */
public class HibernateUtil {
  private static final SessionFactory sessionFactory;
  static{
    try{
      sessionFactory = new Configuration().configure().buildSessionFactory();
    }catch(Throwable ex){
      System.err.println("Session Factory error"+ex);
      throw new ExceptionInInitializerError(ex);
    }
  }
  
  
  public static SessionFactory getSessionFactory(){
    return sessionFactory;
  }
  
  public static void shutdown(){
    getSessionFactory().close();
  }
}
