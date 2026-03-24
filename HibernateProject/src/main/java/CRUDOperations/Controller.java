package CRUDOperations;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Controller {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int ch;
        while (true) {
            System.out.println("1. Insert Faculty");
            System.out.println("Enter your choice: ");
            ch = s.nextInt();
            switch (ch) {
                case 1: insertfaculty();
                        break;
              
            default: System.out.println("Invalid Choice Chosen Please try again...!!!");
                s.close();
                System.exit(0);
                }
              }
            }

            public static void insertfaculty() {
            
                Configuration cfg = new Configuration();
               
                cfg.configure("hibernate.cfg.xml");
       
                SessionFactory sf = cfg.buildSessionFactory();
               
                Session session = sf.openSession();
                Transaction t = session.beginTransaction();

                Faculty f = new Faculty();
                Scanner sc = new Scanner(System.in);

                System.out.println("Enter Faculty Name:");
                String name = sc.nextLine();

                System.out.println("Enter Faculty Gender:");
                String gender = sc.next();

                System.out.println("Enter Faculty Department:");
                String dept = sc.next();

                System.out.println("Enter Faculty Salary:");
                double sal = sc.nextDouble();

         

                f.setName(name);
                f.setGender(gender);
                f.setSalary(sal);
                f.setDepartment(dept);
                session.persist(f);
                t.commit();
                System.out.println("Faculty Inserted Successfully");
                session.close();
                sf.close();
            }
}

