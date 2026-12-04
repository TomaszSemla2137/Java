package lista5.zadanie1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Polimorfizm: tablica przechowuje obiekty podklas Employee.
        Employee[] employees = new Employee[6];
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        recruitEmployee(employees, new Freelancer("Jan", "Kowalski", 100.0, 40));
        recruitEmployee(employees, new ContractOfEmployeement("Anna", "Nowak", 5000.0, 1000.0));

        while (running) {
            System.out.println("\n--- SYSTEM REKRUTACJI ---");
            System.out.println("1. Dodaj pracownika (Umowa o pracę)");
            System.out.println("2. Dodaj pracownika (Freelancer)");
            System.out.println("3. Wyświetl obecnych pracowników");
            System.out.println("0. Zakończ");
            System.out.print("Wybór: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Imię: ");
                    String empFirstName = scanner.nextLine();
                    System.out.print("Nazwisko: ");
                    String empLastName = scanner.nextLine();
                    System.out.print("Podstawa wynagrodzenia: ");
                    double salary = scanner.nextDouble();
                    System.out.print("Premia: ");
                    double bonus = scanner.nextDouble();

                    recruitEmployee(employees, new ContractOfEmployeement(empFirstName, empLastName, salary, bonus));
                    break;

                case 2:
                    System.out.print("Imię: ");
                    String freeFirstName = scanner.nextLine();
                    System.out.print("Nazwisko: ");
                    String freeLastName = scanner.nextLine();
                    System.out.print("Stawka godzinowa: ");
                    double hourlyRate = scanner.nextDouble();
                    System.out.print("Liczba godzin: ");
                    int workHours = scanner.nextInt();

                    recruitEmployee(employees, new Freelancer(freeFirstName, freeLastName, hourlyRate, workHours));
                    break;

                case 3:
                    printEmployees(employees);
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Nieprawidłowa opcja.");
            }
        }
        scanner.close();
    }

    // Metoda dodająca pracownika do tablicy i obsługująca przepełnienie (> 6)
    public static void recruitEmployee(Employee[] employees, Employee newEmployee) {
        // 1. Szukamy pierwszego wolnego miejsca (null) w tablicy
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = newEmployee;
                System.out.println("Zrekrutowano: " + newEmployee.firstName + " " + newEmployee.lastName);
                return;
            }
        }

        // 2. Jeśli pętla się zakończyła, liczba pracowników przekracza 6 (brak wolnych miejsc)
        System.out.println("Brak wolnych miejsc (limit 6 pracowników osiągnięty). Szukam Freelancera do zwolnienia...");

        // Szukamy pierwszego napotkanego Freelancera za pomocą operatora instanceof
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] instanceof Freelancer) {
                System.out.println("Usunięto Freelancera: " + employees[i].firstName + " " + employees[i].lastName);
                employees[i] = newEmployee; // Nadpisujemy miejsce nowym pracownikiem
                System.out.println("Zrekrutowano na jego miejsce: " + newEmployee.firstName + " " + newEmployee.lastName);
                return;
            }
        }

        // 3. Zabezpieczenie na wypadek, gdyby wszyscy w tablicy byli na umowie o pracę
        System.out.println("Nie można dodać pracownika – tablica jest pełna i nie zawiera żadnego Freelancera do usunięcia.");
    }

    // Metoda wypisująca wszystkich niepustych pracowników z tablicy
    public static void printEmployees(Employee[] employees) {
        System.out.println("\n--- LISTA PRACOWNIKÓW ---");
        boolean isEmpty = true;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                System.out.println((i + 1) + ". " + employees[i].toString());
                isEmpty = false;
            }
        }
        if (isEmpty) {
            System.out.println("Brak zatrudnionych pracowników.");
        }
    }
}