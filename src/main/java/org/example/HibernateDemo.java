package org.example;

import org.hibernate.SessionFactory;

public class HibernateDemo {
    public static void main(String[] args) {
        System.out.println();
        try (SessionFactory factory = DBConfig.SESSION_FACTORY) {

        }
    }
}
