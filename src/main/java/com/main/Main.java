package com.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;
import com.entity.Student;
import com.entity.Product;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Configuration cfg = new Configuration().configure();
    static SessionFactory factory = cfg.buildSessionFactory();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HIBERNATE CRUD =====");
            System.out.println("1. Employee");
            System.out.println("2. Student");
            System.out.println("3. Product");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    employeeMenu();
                    break;
                case 2:
                    studentMenu();
                    break;
                case 3:
                    productMenu();
                    break;
                case 0:
                    System.out.println("Program closed.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        factory.close();
        sc.close();
    }

    // ================= EMPLOYEE CRUD =================

    public static void employeeMenu() {
        int choice;

        do {
            System.out.println("\n--- EMPLOYEE MENU ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: displayEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
            }
        } while (choice != 0);
    }

    public static void addEmployee() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Employee e = new Employee();

        sc.nextLine();
        System.out.print("Enter name: ");
        e.setName(sc.nextLine());

        System.out.print("Enter department: ");
        e.setDepartment(sc.nextLine());

        System.out.print("Enter salary: ");
        e.setSalary(sc.nextDouble());

        session.save(e);
        tx.commit();
        session.close();

        System.out.println("Employee added successfully.");
    }

    public static void displayEmployees() {
        Session session = factory.openSession();

        List<Employee> list = session.createQuery("from Employee", Employee.class).list();

        for (Employee e : list) {
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Department: " + e.getDepartment());
            System.out.println("Salary: " + e.getSalary());
            System.out.println("--------------------");
        }

        session.close();
    }

    public static void searchEmployee() {
        Session session = factory.openSession();

        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);

        if (e != null) {
            System.out.println(e.getId() + " " + e.getName() + " " +
                    e.getDepartment() + " " + e.getSalary());
        } else {
            System.out.println("Employee not found.");
        }

        session.close();
    }

    public static void updateEmployee() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);

        if (e != null) {
            sc.nextLine();
            System.out.print("Enter new name: ");
            e.setName(sc.nextLine());

            System.out.print("Enter new department: ");
            e.setDepartment(sc.nextLine());

            System.out.print("Enter new salary: ");
            e.setSalary(sc.nextDouble());

            session.update(e);
            tx.commit();
            System.out.println("Employee updated successfully.");
        } else {
            tx.rollback();
            System.out.println("Employee not found.");
        }

        session.close();
    }

    public static void deleteEmployee() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);

        if (e != null) {
            session.delete(e);
            tx.commit();
            System.out.println("Employee deleted successfully.");
        } else {
            tx.rollback();
            System.out.println("Employee not found.");
        }

        session.close();
    }

    // ================= STUDENT CRUD =================

    public static void studentMenu() {
        int choice;

        do {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
            }
        } while (choice != 0);
    }

    public static void addStudent() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Student s = new Student();

        sc.nextLine();
        System.out.print("Enter name: ");
        s.setName(sc.nextLine());

        System.out.print("Enter email: ");
        s.setEmail(sc.nextLine());

        System.out.print("Enter course: ");
        s.setCourse(sc.nextLine());

        session.save(s);
        tx.commit();
        session.close();

        System.out.println("Student added successfully.");
    }

    public static void displayStudents() {
        Session session = factory.openSession();

        List<Student> list = session.createQuery("from Student", Student.class).list();

        for (Student s : list) {
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Email: " + s.getEmail());
            System.out.println("Course: " + s.getCourse());
            System.out.println("--------------------");
        }

        session.close();
    }

    public static void searchStudent() {
        Session session = factory.openSession();

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        Student s = session.get(Student.class, id);

        if (s != null) {
            System.out.println(s.getId() + " " + s.getName() + " " +
                    s.getEmail() + " " + s.getCourse());
        } else {
            System.out.println("Student not found.");
        }

        session.close();
    }

    public static void updateStudent() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        Student s = session.get(Student.class, id);

        if (s != null) {
            sc.nextLine();
            System.out.print("Enter new name: ");
            s.setName(sc.nextLine());

            System.out.print("Enter new email: ");
            s.setEmail(sc.nextLine());

            System.out.print("Enter new course: ");
            s.setCourse(sc.nextLine());

            session.update(s);
            tx.commit();
            System.out.println("Student updated successfully.");
        } else {
            tx.rollback();
            System.out.println("Student not found.");
        }

        session.close();
    }

    public static void deleteStudent() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        Student s = session.get(Student.class, id);

        if (s != null) {
            session.delete(s);
            tx.commit();
            System.out.println("Student deleted successfully.");
        } else {
            tx.rollback();
            System.out.println("Student not found.");
        }

        session.close();
    }

    // ================= PRODUCT CRUD =================

    public static void productMenu() {
        int choice;

        do {
            System.out.println("\n--- PRODUCT MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product By ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: displayProducts(); break;
                case 3: searchProduct(); break;
                case 4: updateProduct(); break;
                case 5: deleteProduct(); break;
            }
        } while (choice != 0);
    }

    public static void addProduct() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();

        sc.nextLine();
        System.out.print("Enter product name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter category: ");
        p.setCategory(sc.nextLine());

        System.out.print("Enter price: ");
        p.setPrice(sc.nextDouble());

        System.out.print("Enter quantity: ");
        p.setQuantity(sc.nextInt());

        session.save(p);
        tx.commit();
        session.close();

        System.out.println("Product added successfully.");
    }

    public static void displayProducts() {
        Session session = factory.openSession();

        List<Product> list = session.createQuery("from Product", Product.class).list();

        for (Product p : list) {
            System.out.println("ID: " + p.getId());
            System.out.println("Name: " + p.getName());
            System.out.println("Category: " + p.getCategory());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Quantity: " + p.getQuantity());
            System.out.println("--------------------");
        }

        session.close();
    }

    public static void searchProduct() {
        Session session = factory.openSession();

        System.out.print("Enter product ID: ");
        int id = sc.nextInt();

        Product p = session.get(Product.class, id);

        if (p != null) {
            System.out.println(p.getId() + " " + p.getName() + " " +
                    p.getCategory() + " " + p.getPrice() + " " + p.getQuantity());
        } else {
            System.out.println("Product not found.");
        }

        session.close();
    }

    public static void updateProduct() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter product ID: ");
        int id = sc.nextInt();

        Product p = session.get(Product.class, id);

        if (p != null) {
            sc.nextLine();
            System.out.print("Enter new product name: ");
            p.setName(sc.nextLine());

            System.out.print("Enter new category: ");
            p.setCategory(sc.nextLine());

            System.out.print("Enter new price: ");
            p.setPrice(sc.nextDouble());

            System.out.print("Enter new quantity: ");
            p.setQuantity(sc.nextInt());

            session.update(p);
            tx.commit();
            System.out.println("Product updated successfully.");
        } else {
            tx.rollback();
            System.out.println("Product not found.");
        }

        session.close();
    }

    public static void deleteProduct() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter product ID: ");
        int id = sc.nextInt();

        Product p = session.get(Product.class, id);

        if (p != null) {
            session.delete(p);
            tx.commit();
            System.out.println("Product deleted successfully.");
        } else {
            tx.rollback();
            System.out.println("Product not found.");
        }

        session.close();
    }
}
