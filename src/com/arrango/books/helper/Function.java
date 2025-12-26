package com.arrango.books.helper;

import com.arrango.books.model.AdminModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Function {
    public static String token(int length) {
        Random random = new Random();

        String chars = "01234567890";

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());

            builder.append(chars.charAt(index));
        }

        return builder.toString();
    }

    public static boolean checkAdmin(AdminModel admin) throws InterruptedException {
        if (admin == null) {
            System.out.println("\n [> Akses ditolak. Identitas admin tidak dikenali!");

            await(3000);
        }

        return admin != null;
    }

    public static boolean checkPassword(String inputPassword, String adminPassword) throws InterruptedException {
        boolean isSamePassword = Objects.equals(inputPassword, adminPassword);

        if (!isSamePassword) {
            System.out.println("\n [> Kata sandi saat ini tidak sesuai!");

            await(3000);
        }

        return isSamePassword;
    }

    public static <T> ArrayList<T> itemResizer(ArrayList<T> data, int page, int size) {
        int startIndex = (page - 1) * size;

        if (startIndex > data.size()) {
            return new ArrayList<>();
        }

        int endIndex = Math.min(startIndex + size, data.size());

        List<T> subList = data.subList(startIndex, endIndex);

        return new ArrayList<T>(subList);
    }

    public static void descriptionWrapper(String text, int space, int gapSize) {
        if (text == null || text.isEmpty()) {
            text = "-";
        }

        String[] words = text.split("\\s+");

        String baseIndent = " ".repeat(space) + " ".repeat(gapSize);
        String labelText = "Deskripsi     : ";
        String label = baseIndent + labelText;

        String indent = " ".repeat(label.length());

        int limit = 7;

        System.out.print(label);

        for (int i = 0; i < words.length; i++) {
            System.out.print(words[i]);

            if ((i + 1) % limit == 0 && i < words.length - 1) {
                System.out.print("\n" + indent);
            } else if (i < words.length - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }

    public static void bookNotFound() throws InterruptedException {
        System.out.println("\n  [> Maaf, buku yang Anda cari tidak ditemukan!");

        await(3000);
    }

    public static void await(int millisecond) throws InterruptedException {
        Thread.sleep(millisecond);
    }

    public static String now() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d:M:yyyy H:m:s");

        return LocalDateTime.now().format(formatter);
    }
}
