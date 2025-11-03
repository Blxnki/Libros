package com.xd.libreriahibernate;

import com.xd.entidades.Autor;
import com.xd.entidades.Libro;
import java.io.Serializable;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

/**
 *
 * @author Matías
 */
public class main {

  public static void main(String[] args) {
    System.out.println("Iniciando libreria...");

    InsertarAutorLibro();
    ConsultarLibro();
  }

  public static void InsertarAutorLibro() {
    Session session = null;
    Transaction  transaction = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      System.out.println("Insertando autores:");
      Autor a = new Autor();
      a.setNombre("Sui Shida");
      a.setNacionalidad("Japonés");

      Autor b = new Autor();
      b.setNombre("Vegetta");
      b.setNacionalidad("Español");

      
      session.save(a);
      session.save(b);

      System.out.println("Insertando Libros:");
      Libro l = new Libro();
      l.setTitulo("Tokyo Ghoul");
      l.setIsbn("a1"); 
      l.setAnioPublicacion(2011);
      l.setAutor(a);

      Libro l2 = new Libro();
      l2.setTitulo("ChounjiX");
      l2.setIsbn("a121");
      l2.setAnioPublicacion(2022);
      l2.setAutor(a);

      Libro l3 = new Libro();
      l3.setTitulo("Wiggetta");
      l3.setIsbn("adad");
      l3.setAnioPublicacion(2011);
      l3.setAutor(b);

      Libro l4 = new Libro();
      l4.setTitulo("Bakugan");
      l4.setIsbn("a4"); 
      l4.setAnioPublicacion(2001);
      l4.setAutor(b);

      session.save(l);
      session.save(l2);
      session.save(l3);
      session.save(l4);

      transaction.commit();
      System.out.println("Autores y Libros añadidos a la base de datos");

    } catch (Exception e) {
      if (transaction != null) {
        transaction.rollback();
      }
      System.err.println("Error al insertar los autores: " + e.getMessage());
    } finally {
      if (session != null) {
        session.close();
      }
    }
  }

  public static void ConsultarLibro() {
    Session session = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      String hql = "FROM Libro";
      Query<Libro> query = session.createQuery(hql, Libro.class);
      List<Libro> libros = query.list();

      if (libros.isEmpty()) {
        System.out.println("No se han encontrado libros en la base de datos.");
      } else {
        for (Libro libro : libros) {
          System.out.println(libro.toString());
        }
      }

    } catch (Exception e) {
      System.err.println("Error al consultar los datos: " + e.getMessage());
    } finally {
      if (session != null) {
        session.close();
      }
    }
  }
}
