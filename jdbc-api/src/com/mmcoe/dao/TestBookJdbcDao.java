package com.mmcoe.dao;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.mmcoe.pojo.Book;

public class TestBookJdbcDao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDao dao = new BookDaoJdbcImpl();

        int choice;

        do {
            System.out.println("\nWelcome");
            System.out.println("1. Add Book");
            System.out.println("2. Find Book");
            System.out.println("3. Delete Book");
            System.out.println("4. List all Books");
            System.out.println("5. Find Book By Price");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Book b = new Book();

                    System.out.print("Enter ISBN: ");
                    b.setIsbn(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    b.setTitle(sc.nextLine());

                    System.out.print("Enter Author: ");
                    b.setAuthor(sc.nextLine());

                    System.out.print("Enter Price: ");
                    b.setPrice(sc.nextDouble());

                    if (dao.save(b)) {
                        System.out.println("Book saved successfully");
                    } else {
                        System.out.println("Book not saved");
                    }
                    break;

                case 2:
                    System.out.print("Enter ISBN: ");
                    int findIsbn = sc.nextInt();

                    Optional<Book> book = dao.find(findIsbn);

                    if (book.isPresent()) {
                        System.out.println("Book Found:");
                        System.out.println(book.get());
                    } else {
                        System.out.println("Book Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter ISBN to delete: ");
                    int deleteIsbn = sc.nextInt();

                    if (dao.delete(deleteIsbn)) {
                        System.out.println("Book Deleted");
                    } else {
                        System.out.println("Book Not Deleted");
                    }
                    break;

                case 4:
                    List<Book> books = dao.list();

                    for (Book bk : books) {
                        System.out.println(bk);
                    }
                    break;

                case 5:
                    System.out.print("Enter min price: ");
                    double min = sc.nextDouble();

                    System.out.print("Enter max price: ");
                    double max = sc.nextDouble();

                    List<Book> priceBooks = dao.findByPrice(min, max);

                    for (Book bk : priceBooks) {
                        System.out.println(bk);
                    }
                    break;

                case 6:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}