package com.carrental.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.carrental.entity.Car;
import com.carrental.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CAR RENTAL SYSTEM ---");
            System.out.println("1. Add Car");
            System.out.println("2. View Cars");
            System.out.println("3. Update Car");
            System.out.println("4. Delete Car");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addCar(sc);
                    break;

                case 2:
                    viewCars();
                    break;

                case 3:
                    updateCar(sc);
                    break;

                case 4:
                    deleteCar(sc);
                    break;

                case 5:
                    HibernateUtil.getSessionFactory().close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void addCar(Scanner sc) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Car car = new Car();

        sc.nextLine();
        System.out.print("Car Name: ");
        car.setCarName(sc.nextLine());

        System.out.print("Car Type: ");
        car.setCarType(sc.nextLine());

        System.out.print("Price Per Day: ");
        car.setPricePerDay(sc.nextDouble());

        car.setAvailabilityStatus("AVAILABLE");

        session.save(car);
        tx.commit();
        session.close();

        System.out.println("Car added successfully");
    }

    static void viewCars() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Car> cars = session.createQuery("from Car", Car.class).list();

        for (Car c : cars) {
            System.out.println(
                    c.getCarId() + " | " +
                    c.getCarName() + " | " +
                    c.getCarType() + " | " +
                    c.getPricePerDay() + " | " +
                    c.getAvailabilityStatus()
            );
        }

        session.close();
    }

    static void updateCar(Scanner sc) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Car ID to update: ");
        int id = sc.nextInt();

        Car car = session.get(Car.class, id);

        if (car != null) {
            sc.nextLine();
            System.out.print("New Price Per Day: ");
            car.setPricePerDay(sc.nextDouble());

            System.out.print("Availability (AVAILABLE/BOOKED): ");
            sc.nextLine();
            car.setAvailabilityStatus(sc.nextLine());

            session.update(car);
            tx.commit();
            System.out.println("Car updated");
        } else {
            System.out.println("Car not found");
        }

        session.close();
    }

    static void deleteCar(Scanner sc) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Car ID to delete: ");
        int id = sc.nextInt();

        Car car = session.get(Car.class, id);

        if (car != null) {
            session.delete(car);
            tx.commit();
            System.out.println("Car deleted");
        } else {
            System.out.println("Car not found");
        }

        session.close();
    }
}