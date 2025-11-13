import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Dastur boshlanishi - til tanlash
        System.out.println("Xush kelibsiz! Tilni tanlang:");
        System.out.println("1. O'zbek tili");
        System.out.println("2. Русский");
        System.out.println("3. English");
        System.out.print("Tanlov: ");
        int til = safeInt(scanner, 1, 3);

        if (til == 1) {
            uzbekMenu(scanner);
        } else if (til == 2) {
            russianMenu(scanner);
        } else {
            englishMenu(scanner);
        }

        System.out.println("Dastur tugadi. Rahmat!");
        scanner.close();
    }

    // ---------------------- Oddiy O'zbekcha menyu ----------------------
    static void uzbekMenu(Scanner scanner) {
        final int pinkod = 1111; // demo
        double money = 1_000_000;
        double cash = 0;

        System.out.print("Pin kod kiriting: ");
        int k = safeInt(scanner, 0, 99999);
        if (k != pinkod) {
            System.out.println("Parol noto'g'ri! Dastur tugadi.");
            return;
        }

        while (true) {
            System.out.println();
            System.out.println("--- MENYU ---");
            System.out.println("1. Naqd pul olish");
            System.out.println("2. Balansni ko'rish");
            System.out.println("3. To'lovlar");
            System.out.println("4. Pul o'tkazish");
            System.out.println("5. Tilni o'zgartirish / Chiqish");
            System.out.print("Tanlov: ");
            int m = safeInt(scanner, 1, 5);

            switch (m) {
                case 1 -> {
                    System.out.print("Qancha yechmoqchisiz? ");
                    double amount = safeDouble(scanner, 0, money);
                    if (amount <= money && amount % 10000 == 0) {
                        money -= amount;
                        System.out.println("Siz " + (long) amount + " so'm oldingiz.");
                        System.out.println("Qoldiq: " + (long) money + " so'm");
                    } else if (amount % 10000 != 0) {
                        System.out.println("Iltimos, 10000 so'mning ko'paytmasini kiriting.");
                    } else {
                        System.out.println("Mablag' yetarli emas.");
                    }
                }
                case 2 -> System.out.println("Sizning balansingiz: " + (long) money + " so'm");
                case 3 -> {
                    System.out.println("1. Komunal\n2. Mobil\n3. Wi-fi");
                    System.out.print("Tanlang: ");
                    int t = safeInt(scanner, 1, 3);
                    System.out.print("Hisob raqam yoki telefon: ");
                    String acc = scanner.next();
                    System.out.print("Summa: ");
                    double s = safeDouble(scanner, 0, money);
                    if (s <= money) {
                        money -= s;
                        cash += s * 0.01; // misol komissiya hisobiga
                        System.out.println("To'lov bajarildi: " + (long) s + " so'm");
                    } else System.out.println("Mablag' yetarli emas.");
                }
                case 4 -> {
                    System.out.print("Qabul qiluvchi karta raqami: ");
                    String dest = scanner.next();
                    System.out.print("Summa: ");
                    double tr = safeDouble(scanner, 0, money);
                    if (tr <= money) {
                        money -= tr;
                        System.out.println("O'tkazma amalga oshirildi: " + (long) tr + " so'm -> " + dest);
                    } else System.out.println("Mablag' yetarli emas.");
                }
                case 5 -> {
                    System.out.println("1. Tilni o'zgartirish\n2. Chiqish");
                    int c = safeInt(scanner, 1, 2);
                    if (c == 1) return; // qayta til tanlash uchun main-ga qaytadi
                    else {
                        System.out.println("Xayr!");
                        break;
                    }
                }
                default -> System.out.println("Noto'g'ri tanlov.");
            }

            // oddiy chiqarish nazorati
            System.out.println("Davom etasizmi? (1=ha, 0=yo'q)");
            int cont = safeInt(scanner, 0, 1);
            if (cont == 0) break;
        }
    }

    // ---------------------- Oddiy Ruscha menyu ----------------------
    static void russianMenu(Scanner scanner) {
        final int pinkod = 2222; // demo
        double money = 500_000;

        System.out.print("Введите PIN: ");
        int k = safeInt(scanner, 0, 99999);
        if (k != pinkod) {
            System.out.println("Неверный PIN. Выход.");
            return;
        }

        while (true) {
            System.out.println();
            System.out.println("--- МЕНЮ ---");
            System.out.println("1. Снять наличные");
            System.out.println("2. Баланс");
            System.out.println("3. Платежи");
            System.out.println("4. Перевод");
            System.out.println("5. Сменить язык / Выход");
            System.out.print("Выбор: ");
            int m = safeInt(scanner, 1, 5);

            switch (m) {
                case 1 -> {
                    System.out.print("Сумма: ");
                    double amount = safeDouble(scanner, 0, money);
                    if (amount <= money && amount % 10000 == 0) {
                        money -= amount;
                        System.out.println("Вы сняли " + (long) amount + " сум.");
                        System.out.println("Баланс: " + (long) money + " сум");
                    } else if (amount % 10000 != 0) {
                        System.out.println("Сумма должна быть кратна 10000.");
                    } else System.out.println("Недостаточно средств.");
                }
                case 2 -> System.out.println("Ваш баланс: " + (long) money + " сум");
                case 3 -> {
                    System.out.print("Номер/счет: ");
                    String acc = scanner.next();
                    System.out.print("Сумма: ");
                    double s = safeDouble(scanner, 0, money);
                    if (s <= money) {
                        money -= s;
                        System.out.println("Платеж выполнен: " + (long) s + " сум");
                    } else System.out.println("Недостаточно средств.");
                }
                case 4 -> {
                    System.out.print("Карта получателя: ");
                    String dest = scanner.next();
                    System.out.print("Сумма: ");
                    double tr = safeDouble(scanner, 0, money);
                    if (tr <= money) {
                        money -= tr;
                        System.out.println("Перевод выполнен: " + (long) tr + " сум -> " + dest);
                    } else System.out.println("Недостаточно средств.");
                }
                case 5 -> {
                    System.out.println("1. Сменить язык\n2. Выход");
                    int c = safeInt(scanner, 1, 2);
                    if (c == 1) return;
                    else {
                        System.out.println("До свидания!");
                        break;
                    }
                }
                default -> System.out.println("Неверный выбор.");
            }

            System.out.println("Продолжить? (1=да,0=нет)");
            int cont = safeInt(scanner, 0, 1);
            if (cont == 0) break;
        }
    }

    // ---------------------- Oddiy Inglizcha menyu ----------------------
    static void englishMenu(Scanner scanner) {
        final int pinkod = 3333; // demo
        double money = 250_000;

        System.out.print("Enter PIN: ");
        int k = safeInt(scanner, 0, 99999);
        if (k != pinkod) {
            System.out.println("Wrong PIN. Exit.");
            return;
        }

        while (true) {
            System.out.println();
            System.out.println("--- MENU ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Balance");
            System.out.println("3. Payments");
            System.out.println("4. Transfer");
            System.out.println("5. Change language / Exit");
            System.out.print("Choice: ");
            int m = safeInt(scanner, 1, 5);

            switch (m) {
                case 1 -> {
                    System.out.print("Amount: ");
                    double amount = safeDouble(scanner, 0, money);
                    if (amount <= money && amount % 10000 == 0) {
                        money -= amount;
                        System.out.println((long) amount + " so'm withdrawn.");
                        System.out.println("Remaining: " + (long) money + " so'm");
                    } else if (amount % 10000 != 0) {
                        System.out.println("Please enter multiple of 10000.");
                    } else System.out.println("Insufficient funds.");
                }
                case 2 -> System.out.println("Balance: " + (long) money + " so'm");
                case 3 -> {
                    System.out.print("Account/phone: ");
                    String acc = scanner.next();
                    System.out.print("Amount: ");
                    double s = safeDouble(scanner, 0, money);
                    if (s <= money) {
                        money -= s;
                        System.out.println("Payment done: " + (long) s + " so'm");
                    } else System.out.println("Insufficient funds.");
                }
                case 4 -> {
                    System.out.print("Destination card: ");
                    String dest = scanner.next();
                    System.out.print("Amount: ");
                    double tr = safeDouble(scanner, 0, money);
                    if (tr <= money) {
                        money -= tr;
                        System.out.println("Transfer done: " + (long) tr + " so'm -> " + dest);
                    } else System.out.println("Insufficient funds.");
                }
                case 5 -> {
                    System.out.println("1. Change language\n2. Exit");
                    int c = safeInt(scanner, 1, 2);
                    if (c == 1) return;
                    else {
                        System.out.println("Goodbye!");
                        break;
                    }
                }
                default -> System.out.println("Wrong choice.");
            }

            System.out.println("Continue? (1=yes,0=no)");
            int cont = safeInt(scanner, 0, 1);
            if (cont == 0) break;
        }
    }

    // ---------------------- Safe input helpers ----------------------
    static int safeInt(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(scanner.next());
                if (v < min || v > max) {
                    System.out.print("Iltimos, " + min + " dan " + max + " oralig'ida kiriting: ");
                    continue;
                }
                return v;
            } catch (Exception e) {
                System.out.print("Noto'g'ri kiritish. Qaytadan kiriting: ");
            }
        }
    }

    static double safeDouble(Scanner scanner, double min, double max) {
        while (true) {
            try {
                double v = Double.parseDouble(scanner.next());
                if (v < min || v > max) {
                    System.out.print("Iltimos, qiymatni to'g'ri kiriting: ");
                    continue;
                }
                return v;
            } catch (Exception e) {
                System.out.print("Noto'g'ri kiritish. Qaytadan kiriting: ");
            }
        }
    }
}
