package com.arrango.books.cli;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;

public class Banner {
    public static void viewBanner() {
        String type;

        try {
            Dotenv dotenv = Dotenv.load();

            type = dotenv.get("APP_TYPE");

            String os = System.getProperty("os.name").toLowerCase();

            if (os.contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }

            System.out.print("\033[H\033[2J\033[3J");
            System.out.flush();

            System.out.println("""
                        _                              ___           _      \s
                       /_\\  _ _ _ _ __ _ _ _  __ _ ___| _ ) ___  ___| |__ ___
                      / _ \\| '_| '_/ _` | ' \\/ _` / _ \\ _ \\/ _ \\/ _ \\ / /(_-<
                     /_/ \\_\\_| |_| \\__,_|_||_\\__, \\___/___/\\___/\\___/_\\_\\/__/
                                             |___/                           \
                    """);

            if (type.equals("customer")) {
                System.out.println("    \\ Dapatkan buku terbaik dan penawaran eksklusif /");
                System.out.println("                 \\ Arrango Books Store /\n");
            }
        } catch (IOException | InterruptedException _) {}
    }
}
