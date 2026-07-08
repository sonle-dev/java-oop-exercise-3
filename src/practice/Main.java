package practice;

import java.util.Scanner;


class Book {

    private String bookId;
    private String bookName;
    private double price;


    public Book(String bookId, String bookName, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.price = price;
    }

    public void displayInfo() {
        System.out.printf("Mã sách: %-10s | Tên sách: %-25s | Giá: %,.2f VNĐ\n",
                bookId, bookName, price);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book[] books = new Book[3];

        System.out.println("=== NHẬP THÔNG TIN 3 QUYỂN SÁCH ===");

        for (int i = 0; i < books.length; i++) {
            System.out.println("\nNhập thông tin cho quyển sách thứ " + (i + 1) + ":");

            System.out.print("Nhập mã sách: ");
            String id = scanner.nextLine();

            System.out.print("Nhập tên sách: ");
            String name = scanner.nextLine();

            System.out.print("Nhập giá sách: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            books[i] = new Book(id, name, price);
        }

        System.out.println("\n=== THÔNG TIN DANH SÁCH SÁCH VỪA NHẬP ===");
        for (Book currentBook : books) {
            currentBook.displayInfo();
        }

        scanner.close();
    }
}