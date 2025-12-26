package com.arrango.books.core;

import com.arrango.books.model.BookModel;
import com.arrango.books.model.OrderModel;

import java.util.ArrayList;

import static com.arrango.books.cli.Banner.viewBanner;
import static com.arrango.books.cli.Menu.*;
import static com.arrango.books.cli.Menu.viewConfirm;
import static com.arrango.books.helper.Function.*;

public class Customer {
    public static void customerRecomendationBook() throws InterruptedException {
        viewBanner();

        ArrayList<BookModel> books = BookModel.getRandom();

        int menuSelected = viewRecomendationBook(books);

        if (menuSelected == 1) {
            resetInput();

            customerPurchaseBook(books);
        }
    }

    public static void listAvailableBook() throws InterruptedException {
        int page = 1;
        int size = 5;

        ArrayList<BookModel> listBooks = BookModel.get();

        while (true) {
            viewBanner();

            System.out.println(" [Daftar Buku Tersedia]");

            ArrayList<BookModel> books = itemResizer(listBooks, page, size);

            if (!books.isEmpty()) {
                int initialNumber = ((page - 1) * size) + 1;

                viewBooks(books, false, initialNumber);
            } else {
                System.out.println("\n  [> Daftar buku saat ini masih kosong");
            }

            int menuSelected = viewPageCustomer();

            switch (menuSelected) {
                case 1:
                    resetInput();

                    customerPurchaseBook(listBooks);

                    continue;
                case 2:
                    if (!books.isEmpty()) {
                        page += 1;
                    }

                    continue;
                case 3:
                    if (page > 1) {
                        page -= 1;
                    }

                    continue;
                default:
                    break;
            }

            break;
        }
    }

    public static void customerSearchBook() throws InterruptedException {
        viewBanner();

        int categorySelected = viewCategorySearch();

        ArrayList<BookModel> books;

        int menuSelected;

        switch (categorySelected) {
            case 1:
                books = viewSearchBook("Judul", "title");

                if (books.isEmpty()) {
                    System.out.println("\n  [> Pencarian buku dari judul yang diminta tidak ditemukan!");

                    await(5000);

                    return;
                }

                viewResultBook(books);

                menuSelected = viewBookMenu(books);

                if (menuSelected == 2) return;

                break;
            case 2:
                books = viewSearchBook("Penulis" ,"author");

                if (books.isEmpty()) {
                    System.out.println("\n  [> Pencarian buku dari penulis yang diminta tidak ditemukan!");

                    await(5000);

                    return;
                }

                viewResultBook(books);

                menuSelected = viewBookMenu(books);

                if (menuSelected == 2) return;

                break;
            default:
                break;
        }
    }

    public static void customerPurchaseBook(ArrayList<BookModel> books) throws InterruptedException {
        int bookSelected = viewSelect("Pilih Buku", books.size());;

        viewBanner();

        BookModel book = books.get(bookSelected - 1);

        System.out.println(" [Pemesanan Buku]");

        System.out.printf("\n [> Anda memilih buku \"%s\" oleh %s\n", book.getTitle(), book.getAuthor());

        boolean isPurchase = viewConfirm("Buat Pesanan");


        if (isPurchase) {
            String customerName = input("\n [= Nama Pemesan => ");

            int quantity = viewSelect("Jumlah Buku Dipesan", book.getStock());

            String orderToken = token(15);

            viewOrderDescription(book.getTitle(), customerName, orderToken, quantity, quantity * book.getPrice(), now());

            boolean isConfirm = viewConfirm("Konfirmasi Pemesanan");

            if (isConfirm) {
                BookModel.update(book.getId(), "stock", String.valueOf(book.getStock() - quantity));

                OrderModel.create(book.getId(), customerName, orderToken, quantity, book.getPrice());
            } else {
                System.out.println("\n  [> Pemesanan buku dibatalkan");
            }
        } else {
            System.out.println("\n  [> Batal membuat pesanan buku");
        }

        await(8000);
    }
}
