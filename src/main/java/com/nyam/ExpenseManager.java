package com.nyam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExpenseManager {
    public void addExpense(double amount, String category){
        Expenses expenses = new Expenses(amount , category);
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(expenses);
            tx.commit();
        }
    }
    public double total(){
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Double total = session.createQuery("select sum(e.amount) from Expenses e", Double.class)
                    .uniqueResult();
            return total != null ? total : 0.00;
        }
    }
    public void view(){
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Expenses> expenseslist = session.createQuery("from Expenses", Expenses.class).list();
            for(Expenses e : expenseslist){
                System.out.println("id : " + e.getId());
                System.out.println("amount : " + e.getAmount());
                System.out.println("category : " + e.getCategory());
                System.out.println("-----");
            }
        }
    }
    public void updateExences(int id , double newamount, String newcategory){
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction tx = session.beginTransaction();
            Expenses e = session.find(Expenses.class , id);
            if(e != null){
                e.setAmount(newamount);
                e.setCategory(newcategory);
            }else {
                System.out.println("Expenses ID not found : " + id);
            }
            tx.commit();
        }

    }
    public boolean delete(int id){
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Expenses e =session.find(Expenses.class , id);
            if(e!= null){
                session.remove(e);
                tx.commit();
                return true;
            }
            tx.commit();
            return false;
        }
    }
}