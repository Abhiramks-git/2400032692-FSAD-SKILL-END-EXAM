package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ClientDemo{
    public static void main(String[] args) {
        Session session = null;
        Transaction transaction = null;
        
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            Client client1 = new Client("Abhiram", "25-12-2025", "Good");
            Client client2 = new Client("Ram", "24-11-2025", "Average");
            Client client3 = new Client("Abhi", "21-09-2025", "Bad");
            session.save(client1);
            session.save(client2);
            session.save(client3);
            List<Client> clients = session.createQuery("FROM Client", Client.class).list();
            clients.forEach(client -> 
                System.out.println("ID: " + client.getId() + 
                                 ", Name: " + client.getName() + 
                                 ", Date: " + client.getDate() + 
                                 ", Status: " + client.getStatus())
            );
            Client clientToUpdate = session.get(Client.class, client1.getId());
            clientToUpdate.setName("K S Abhiram");
            clientToUpdate.setStatus("Very Good");
            session.update(clientToUpdate);
            clientToUpdate = session.get(Client.class, client1.getId());
            System.out.println("Updated Name: " + clientToUpdate.getName() + ", Updated Status: " + clientToUpdate.getStatus());
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}