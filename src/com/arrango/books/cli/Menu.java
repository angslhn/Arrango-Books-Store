package com.arrango.books.cli;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

import com.arrango.books.object.AdminViewOrder;
import com.arrango.books.model.BookModel;

import static com.arrango.books.cli.Banner.*;
import static com.arrango.books.core.Customer.*;
import static com.arrango.books.helper.Function.*;

public class Menu {
    public static int viewMenu(String type) {
        String isMenu;

        if (type.equals("admin")) {
            isMenu = "Admin";
        } else {
            isMenu = "Customer";
        }

        System.out.printf(" [Menu %s]\n", isMenu);

        if (Objects.equals(type, "admin")) {
            System.out.println("  1. Pesanan Buku");
            System.out.println("  2. Data Buku");
            System.out.println("  3. Keluar");
        } else if (Objects.equals(type, "customer")){
            System.out.println("  1. Rekomendasi Buku");
            System.out.println("  2. Daftar Buku Tersedia");
            System.out.println("  3. Cari dan Beli Buku");
            System.out.println("  4. Keluar");
        }


        return viewSelect("Pilih Opsi",4);
    }

    public static int viewAdminOrderMenu() {
        System.out.println(" [Menu Pesanan Buku]");
        System.out.println("  1. Cari Pesanan");
        System.out.println("  2. Konfirmasi Pesanan");
        System.out.println("  3. History Pesanan");
        System.out.println("  4. Keluar");

        return viewSelect("Pilih Opsi",4);
    }

    public static int viewAdminBookMenu() {
        System.out.println(" [Menu Informasi Buku]");
        System.out.println("  1. Tampilkan Buku");
        System.out.println("  2. Tambahkan Buku");
        System.out.println("  3. Perbarui Buku");
        System.out.println("  4. Hapus Buku");
        System.out.println("  5. Keluar");

        return viewSelect("Pilih Opsi",5);
    }

    public static void viewAdminUpdateTitle() {
        viewBanner();

        System.out.println(" [Memperbarui Data Buku]");
    }

    public static void viewAdminDeleteTitle() {
        viewBanner();

        System.out.println(" [Menghapus Data Buku]");
    }

    public static void viewOrderHistory(ArrayList<AdminViewOrder> orders, int initialNumber) {
        int number = initialNumber;

        for (AdminViewOrder order : orders) {
            viewOrderDetail(order, number);
            number += 1;
        }
    }

    public static void viewOrderDetail(AdminViewOrder order, int number) {
        int lenghtNumber = String.valueOf(number).length();

        System.out.printf("\n  [%d] Order ID            : %s\n", number, order.getOrderId());
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Nama Pemesan        : %s\n", order.getCustomerName());
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Judul Buku          : %s\n", order.getTitleBook());
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Harga Buku          : %s\n", String.format("Rp%,.0f", order.getPrice()));
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Jumlah Pesanan      : %s\n", order.getQuantity());
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Subtotal Harga Buku : %s\n", String.format("Rp%,.0f", order.getSubtotalPerBook()));
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Tanggal Pemesanan   : %s\n", order.getFormattedDate());
        System.out.printf("     " + " ".repeat(lenghtNumber)  + "Total Pembayaran    : %s\n", String.format("Rp%,.0f", order.getTotalAmount()));
    }

    public static int viewCategorySearch() {
        System.out.println(" [Cari Berdasarkan Kategori]");
        System.out.println("  1. Judul");
        System.out.println("  2. Penulis");
        System.out.println("  3. Keluar");

        return viewSelect("Pilih Opsi", 3);
    }

    public static void viewResultBook(ArrayList<BookModel> books) {
        viewBanner();

        System.out.println(" [Pencarian Buku Ditemukan]");

        viewBooks(books, false, 1);
    }

    public static ArrayList<BookModel> viewSearchBook(String by, String category) {
        viewBanner();

        System.out.println(" [Pencarian Buku]");

        String searchPrefix = input("\n [= Masukan " + by + " Buku => ");

        ArrayList<BookModel> books = BookModel.findByCategory(category, searchPrefix);

        assert books != null;

        return books;
    }

    public static int viewRecomendationBook(ArrayList<BookModel> books) throws InterruptedException {
        System.out.println(" [Rekomendasi Buku Pilihan]");

        viewBooks(books, false, 1);

        System.out.println("\n [Pilihan Buku]");
        System.out.println("  1. Pilih dan Buat Pesanan");
        System.out.println("  2. Keluar");

        return viewSelect("Pilih Opsi", 2);
    }

    public static int viewAdminSearchBook() {
        viewBanner();

        System.out.println(" [Pencarian Buku]");
        System.out.println("  1. Cari Buku");
        System.out.println("  2. Keluar");

        return viewSelect("Pilih Opsi", 2);
    }

    public static int viewAdminSelectedBook() {
        System.out.println("\n [Pemilihan Buku]");
        System.out.println("  1. Pilih Buku");
        System.out.println("  2. Keluar");

        return viewSelect("Pilih Opsi", 2);
    }

    public static void viewBooks(ArrayList<BookModel> books, boolean withId, int initialNumber) {
        int number = initialNumber;

        for (BookModel book : books) {
            viewDetailBook(book, withId, number);
            number += 1;
        }
    }

    public static void viewDetailBook(BookModel book, boolean withId, int number) {
        int gap = String.valueOf(number).length();

        if (withId) {
            System.out.printf("\n  [%d]. ID            : %s\n", number, book.getId());
            System.out.printf("      " + " ".repeat(gap) + "Judul         : %s\n", book.getTitle());
        } else {
            System.out.printf("\n  [%d]. Judul         : %s\n", number, book.getTitle());
        }

        System.out.printf("      " + " ".repeat(gap) + "Penulis       : %s\n", book.getAuthor());
        System.out.printf("      " + " ".repeat(gap) + "Penerbit      : %s\n", book.getPublisher());
        System.out.printf("      " + " ".repeat(gap) + "Tahun Terbit  : %s\n", book.getPublicationYear());
        descriptionWrapper(book.getDescription(), 6, gap);
        System.out.printf("      " + " ".repeat(gap) + "Harga         : %s\n", String.format("Rp%,.0f", book.getPrice()));
        System.out.printf("      " + " ".repeat(gap) + "Stok Tersedia : %s\n", book.getStock());
    }

    public static void viewDetailBook(BookModel book) {
        System.out.println("\n  [Detail Buku]");
        System.out.printf("   Judul         : %s\n", book.getTitle());
        System.out.printf("   Author        : %s\n", book.getAuthor());
        System.out.printf("   Penerbit      : %s\n", book.getPublisher());
        System.out.printf("   Tahun Terbit  : %s\n", book.getPublicationYear());
        descriptionWrapper(book.getDescription(), 3, 0);
        System.out.printf("   Harga         : %s\n", String.format("Rp%,.0f", book.getPrice()));
        System.out.printf("   Stok Tersedia : %s\n", book.getStock());
    }

    public static void viewOrderDescription(String bookTitle, String customerName, String orderToken, int quantity, Double amount, String orderedAt) {
        System.out.println("\n [Informasi Pemesanan]");
        System.out.printf("  - Judul Buku       : %s\n", bookTitle);
        System.out.printf("  - Nama Pemesan     : %s\n", customerName);
        System.out.printf("  - Jumlah Pesanan   : %d\n", quantity);
        System.out.printf("  - Kode Pesanan     : %s\n", orderToken);
        System.out.printf("  - Total Pembayaran : %s\n", String.format("Rp%,.0f", amount));
        System.out.printf("  - Tanggal Pesanan  : %s\n", orderedAt);
    }

    public static boolean viewConfirm(String label) {
        boolean isConfirm;

        while (true) {
            String confirmOrder = input("\n [= " + label + " (Y/T) => ");

            if (!confirmOrder.equals("Y") && !confirmOrder.equals("T")) {
                resetInput();
                continue;
            }

            isConfirm = confirmOrder.equals("Y");

            break;
        }

        return isConfirm;
    }

    public static int viewSelect(String label, int totalMenu) {
        int selected;

        while (true) {
            try {
                String input = input("\n [= "+ label +" => ");

                selected = Integer.parseInt(input);

                if (selected >= 1 && selected <= totalMenu) {
                    break;
                }

                resetInput();
            } catch (NumberFormatException e) {
                resetInput();
            }
        }

        return selected;
    }

    public static int viewPage() {
        System.out.println("\n              [Halaman]");
        System.out.println("  1. Maju  |  2. Mundur  |  3. Keluar");

        return viewSelect("Pilih Opsi", 3);
    }

    public static int viewPageCustomer() {
        System.out.println("\n               [Pilihan Daftar Buku]");
        System.out.println("  1. Pilih  |  2. Maju  |  3. Mundur  |  4. Keluar");

        return viewSelect("Pilih Opsi", 4);
    }

    public static int viewFieldUpdateMenu() {
        System.out.println("\n [Pilihan Field]");
        System.out.println("  1. Judul");
        System.out.println("  2. Penulis");
        System.out.println("  3. Penerbit");
        System.out.println("  4. Tahun Terbit");
        System.out.println("  5. Deskripsi");
        System.out.println("  6. Harga");
        System.out.println("  7. Stok Tersedia");

        return viewSelect("Pilih Field", 7);
    }

    public static int viewBookMenu(ArrayList<BookModel> books) throws InterruptedException {
        System.out.println("\n [Menu Buku]");
        System.out.println("  1. Pilih dan Pesan Buku");
        System.out.println("  2. Keluar");

        int menuSelected;

        menuSelected = viewSelect("Pilih Opsi", 2);

        if (menuSelected == 1) {
            resetInput();

            customerPurchaseBook(books);
        }

        return menuSelected;
    }

    public static void resetInput() {
        System.out.print("\033[1A");
        System.out.print("\033[2K");
        System.out.print("\033[1A");
        System.out.print("\033[2K");
    }

    public static int inputNumber(String label, int min, int max) {
        int number;

        while (true) {
            try {
                number = Integer.parseInt(input(label));

                if (number < min || number > max) {
                    System.out.print("\033[1A");
                    System.out.print("\033[2K");

                    continue;
                }

                break;
            } catch (NumberFormatException e) {
                System.out.print("\033[1A");
                System.out.print("\033[2K");
            }
        }

        return number;
    }

    public static String input(String label) {
        System.out.print(label);

        return new Scanner(System.in).nextLine();
    }
}
