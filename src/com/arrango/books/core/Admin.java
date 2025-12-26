package com.arrango.books.core;

import com.arrango.books.cli.Menu;
import com.arrango.books.object.AdminViewOrder;
import com.arrango.books.model.AdminModel;
import com.arrango.books.model.BookModel;
import com.arrango.books.model.OrderModel;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import static com.arrango.books.cli.Banner.viewBanner;
import static com.arrango.books.cli.Menu.*;
import static com.arrango.books.helper.Function.*;

public class Admin {
    public static boolean adminLogin() throws InterruptedException {
        while (true) {
            viewBanner();

            System.out.println(" [Masuk Admin]");
            String username = input("\n  |> Nama Pengguna = ");
            String password = input("  |> Kata Sandi    = ");

            AdminModel admin = AdminModel.findByUsername(username);

            boolean isAdmin = checkAdmin(admin);

            if (!isAdmin) { continue; }

            boolean isPassword = checkPassword(password, admin.getPassword());

            if (!isPassword) { continue; }

            System.out.println("\n [> Autentikasi masuk admin berhasil");

            break;
        }

        await(4000);

        return true;
    }

    public static void adminOrderMenu() throws InterruptedException {
        viewBanner();

        int menuSelected = viewAdminOrderMenu();

        switch (menuSelected) {
            case 1:
                adminSearchOrder();
                break;
            case 2:
                adminConfirmOrder();
                break;
            case 3:
                adminOrderHistory();
                break;
            default:
                break;
        }
    }

    public static void adminSearchOrder() throws InterruptedException {
        viewBanner();

        System.out.println(" [Cari Pesanan Buku]");

        String orderToken = input("\n [= Token Pesanan Buku => ");

        AdminViewOrder order =  OrderModel.findByToken(orderToken);

        if (order == null) {
            System.out.println("\n  [> Pesanan dengan token tersebut tidak ditemukan!");

            await(6000);

            return;
        }

        viewBanner();

        System.out.println(" [Pesanan Ditemukan]");

        viewOrderDetail(order, 1);
    }

    public static void adminConfirmOrder() throws InterruptedException {
        while (true) {
            viewBanner();

            System.out.println(" [Konfirmasi Pesanan]");
            System.out.println("  1. Pilih dan Konfirmasi");
            System.out.println("  2. Keluar");

            int menuSelected = viewSelect("Pilih Opsi", 2);

            if (menuSelected == 2) { break; }

            viewBanner();

            ArrayList<AdminViewOrder> orders = OrderModel.findByStatus("pending", 5);

            System.out.println(" [Semua Pesanan Buku]");

            if (orders.isEmpty()) {
                System.out.println("\n  [> Belum ada pesanan buku untuk dikonfirmasi");

                await(4000);

                continue;
            }

            viewOrderHistory(orders, 1);

            int orderSelected = viewSelect("Pilih Pesanan", orders.size());

            int orderIndex = orders.get(orderSelected - 1).getOrderId();

            resetInput();

            boolean isConfirm = viewConfirm("Konfirmasi Pesanan");

            if (!isConfirm) {
                System.out.println("\n  [> Konfirmasi pesanan buku ditunda");

                await(4000);

                continue;
            }

            boolean orderStatus = OrderModel.updateStatus(orderIndex, "success");

            if (orderStatus) {
                System.out.println("\n  [> Pesanan buku berhasil dikonfirmasi");

                await(3000);
            }
        }
    }

    public static void adminOrderHistory() {
        int page = 1;
        int size = 5;

        ArrayList<AdminViewOrder> ordersHistory = OrderModel.findByStatus("success", 100);

        while (true) {
            viewBanner();

            System.out.println(" [Riwayat Pesanan Buku]");

            ArrayList<AdminViewOrder> orders = itemResizer(ordersHistory, page, size);

            if (!orders.isEmpty()) {
                int initialNumber = ((page - 1) * size) + 1;

                viewOrderHistory(orders, initialNumber);
            } else {
                System.out.println("\n  [> Riwayat pesanan buku tidak ditemukan");
            }

            int menuSelected = viewPage();

            switch (menuSelected) {
                case 1:
                    if (!orders.isEmpty()) {
                        page += 1;
                    }

                    continue;
                case 2:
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

    public static void adminBookMenu() throws InterruptedException {
        viewBanner();

        int menuSelected = viewAdminBookMenu();

        switch (menuSelected) {
            case 1:
                viewListBook();
                break;
            case 2:
                viewAddBook();
                break;
            case 3:
                viewUpdateBook();
                break;
            case 4: viewDeleteBook();
                break;
            default:
                break;
        }
    }

    public static void viewListBook() {
        int page = 1;
        int size = 5;

        ArrayList<BookModel> allBooks = BookModel.get();

        while (true) {
            viewBanner();

            System.out.println(" [Daftar Buku]");

            ArrayList<BookModel> books = itemResizer(allBooks, page, size);

            if (!books.isEmpty()) {
                int initialNumber = ((page - 1) * size) + 1;

                viewBooks(books, true, initialNumber);
            } else {
                System.out.println("\n  [> Tidak ada buku untuk ditampilkan saat ini");
            }

            int menuSelected = viewPage();

            switch (menuSelected) {
                case 1:
                    if (!books.isEmpty()) {
                        page += 1;
                    }

                    continue;
                case 2:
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

    public static void viewAddBook() throws InterruptedException {
        viewBanner();

        System.out.println(" [Menambahkan Buku Baru]");

        String bookTitle = input("\n  Judul Buku     = ");
        String bookAuthor = input("  Penulis Buku   = ");
        String bookPublisher = input("  Penerbit       = ");
        int bookPulicationYear = inputNumber("  Tahun Terbit   = ", 0 , Year.now().getValue());
        String bookDescription = input( "  Deskripsi Buku = ");
        int bookPrice = inputNumber("  Harga Buku     = Rp", 0, Integer.MAX_VALUE);
        int bookStock = inputNumber("  Stok Tersedia  = ", 0, Integer.MAX_VALUE);

        boolean isConfirm = viewConfirm("Konfirmasi Tambahkan Buku");

        if (!isConfirm) {
            System.out.println("  [> Penambahan buku baru dibatalkan");

            await(3000);

            return;
        }

        BookModel book = new BookModel(0, bookTitle, bookAuthor, bookPublisher, bookPulicationYear, bookDescription, bookPrice, bookStock);

        BookModel.create(book);

        await(3000);
    }

    public static void viewUpdateBook() throws InterruptedException {
        int selectedMenu;

        while (true) {
            selectedMenu = viewAdminSearchBook();

            if (selectedMenu == 2) { break; }

            viewAdminUpdateTitle();

            String toSearch = input("\n [= Cari Berdasarkan (ID | Judul | Penulis) => ");

            List<String> fieldsImmutable = List.of("Judul", "Penulis", "Penerbit", "Tahun Terbit", "Deskripsi", "Harga", "Stok Tersedia");

            ArrayList<BookModel> books = BookModel.search(toSearch);

            if (books.isEmpty()) {
                bookNotFound();

                continue;
            }

            viewBanner();

            System.out.println(" [Pencarian Buku Ditemukan]");

            viewBooks(books, true, 1);

            selectedMenu = viewAdminSelectedBook();

            if (selectedMenu == 2) { break; }

            resetInput();

            int bookIndex = viewSelect("Pilih Buku", books.size());

            viewAdminUpdateTitle();

            BookModel book = books.get(bookIndex - 1);

            Menu.viewDetailBook(book);

            int menuSelected = viewFieldUpdateMenu();

            String field = switch (menuSelected) {
                case 1 -> "title";
                case 2 -> "author";
                case 3 -> "publisher";
                case 4 -> "publication_year";
                case 5 -> "description";
                case 6 -> "price";
                case 7 -> "stock";
                default -> null;
            };

            System.out.println("\n  [> Pastikan data baru untuk field " + fieldsImmutable.get(menuSelected - 1).toLowerCase() + " yang dipilih sesuai dengan tipe data di tabel\n");

            String value = switch (field) {
                case "title", "author", "publisher", "description" -> input(" [= Masukan Data Baru => ");
                case "publication_year" -> String.valueOf(inputNumber(" [= Masukan Data Baru => ", 0, Year.now().getValue()));
                case "price" -> String.valueOf(inputNumber(" [= Masukan Data Baru => Rp", 0, Integer.MAX_VALUE));
                default -> String.valueOf(inputNumber(" [= Masukan Data Baru => ", 0, Integer.MAX_VALUE));
            };

            boolean isSuccess = BookModel.update(book.getId(), field, value);

            if (isSuccess) {
                System.out.println("\n  [> Perubahan berhasil disimpan");
            } else {
                System.out.println("\n   [!] Perubahan gagal disimpan");
            }

            await(3000);

            break;
        }
    }

    public static void viewDeleteBook() throws InterruptedException {
        while (true) {
            int selectedMenu = viewAdminSearchBook();

            if (selectedMenu == 2) { break; }

            viewAdminDeleteTitle();

            String toSearch = input("\n [= Cari Berdasarkan (ID | Judul | Penulis) => ");

            ArrayList<BookModel> books = BookModel.search(toSearch);

            if (books.isEmpty()) {
                bookNotFound();

                continue;
            }

            viewBanner();

            System.out.println(" [Pencarian Buku Ditemukan]");

            viewBooks(books, true, 1);

            selectedMenu = viewAdminSelectedBook();

            if (selectedMenu == 2) { break; }

            resetInput();

            int bookIndex = viewSelect("Pilih Buku", books.size());

            viewAdminDeleteTitle();

            BookModel book = books.get(bookIndex - 1);

            Menu.viewDetailBook(book);

            boolean isConfirm = viewConfirm("Konfirmasi Penghapusan Buku");

            if (!isConfirm) {
                System.out.println("\n  [> Penghapusan data buku dibatalkan");

                await(3000);

                continue;
            }

            BookModel.delete(book.getId());

            await(3000);

            break;
        }
    }
}
