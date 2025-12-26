package com.arrango.books;

import java.util.NoSuchElementException;

import static com.arrango.books.cli.Banner.*;
import static com.arrango.books.cli.Menu.*;
import static com.arrango.books.core.Admin.*;
import static com.arrango.books.core.Customer.*;

import io.github.cdimascio.dotenv.Dotenv;

public class Main {
     static void main(String[] args) {
        try {
            Dotenv dotenv = Dotenv.load();

            String type = dotenv.get("APP_TYPE");

            switch (type) {
                case "admin":
                    while (true) {
                        boolean isLogin = adminLogin();

                        if (isLogin) {
                            break;
                        }
                    }

                    while (true) {
                        viewBanner();

                        int menuSelected = viewMenu(type);

                        switch (menuSelected) {
                            case 1:
                                adminOrderMenu();
                                continue;
                            case 2:
                                adminBookMenu();
                                continue;
                            default:
                                break;
                        }

                        break;
                    }

                    break;
                case "customer":
                    while (true) {
                        viewBanner();

                        int menuSelected = viewMenu(type);

                        switch (menuSelected) {
                            case 1:
                                customerRecomendationBook();
                                continue;
                            case 2:
                                listAvailableBook();
                                continue;
                            case 3:
                                customerSearchBook();
                                continue;
                            default:
                                break;
                        }

                        break;
                    }

                    break;
                default:
                    break;
            }
        } catch (NoSuchElementException _) {
            System.out.println("\n\n [!] Program diberhentikan");
        } catch (InterruptedException e) {
            System.out.println(" [!] Thread utama terputus");
        }
    }
}
