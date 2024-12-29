package tasks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInputManager {
    private Scanner scanner;
    public UserInputManager(Scanner sc){
        this.scanner = sc;

    }
    public int readOrganizationInput() {
        boolean validInput = false;
        int id = -1;
        while (!validInput) {
            try {
                System.out.println("Saisissez l'ID de l'organisation: ");
                id = this.scanner.nextInt();

                // Vérification si l'ID est positif
                if (id < 0) {
                    System.out.println("L'ID doit être un nombre positif.");
                } else {
                    validInput = true;  // L'entrée est valide
                }
            } catch (InputMismatchException e) {
                System.out.println("Veuillez entrer un ID valide (un nombre entier).");
                this.scanner.nextLine();  // Consommer la ligne erronée pour éviter une boucle infinie
            }
        }
        return id;  // Retourner l'ID valide
    }
    public int readTreeInput(){
        boolean validInput = false;
        int id = -1;
        try {
            System.out.println("Saisissez l'ID de l'arbre: ");
            id = this.scanner.nextInt();

            // Vérification si l'ID est positif
            if (id < 0) {
                System.out.println("L'ID doit être un nombre positif.");
            } else {
                validInput = true;
            }
        } catch (InputMismatchException e) {
            System.out.println("Veuillez entrer un ID valide (un nombre entier).");
            this.scanner.nextLine();
        }
        return id;

    }
    public int readTeamInput(){
        boolean validInput = false;
        int id = -1;
        try {
            System.out.println("Saisissez l'ID de l'équipe: ");
            id = this.scanner.nextInt();

            // Vérification si l'ID est positif
            if (id < 0) {
                System.out.println("L'ID doit être un nombre positif.");
            } else {
                validInput = true;
            }
        } catch (InputMismatchException e) {
            System.out.println("Veuillez entrer un ID valide (un nombre entier).");
            this.scanner.nextLine();
        }
        return id;
    }

    public int readTaskInput() {
        boolean validInput = false;
        int id = -1;
        try {
            System.out.println("Saisissez l'ID de la tâche: ");
            id = this.scanner.nextInt();

            if (id < 0) {
                System.out.println("L'ID doit être un nombre positif.");
            } else {
                validInput = true;
            }
        } catch (InputMismatchException e) {
            System.out.println("Veuillez entrer un ID valide (un nombre entier).");
            this.scanner.nextLine();
        }
        return id;
    }

    public int readMemberInput() {
        boolean validInput = false;
        int id = -1;
        try {
            System.out.println("Saisissez l'ID du membre: ");
            id = this.scanner.nextInt();

            if (id < 0) {
                System.out.println("L'ID doit être un nombre positif.");
            } else {
                validInput = true;
            }
        } catch (InputMismatchException e) {
            System.out.println("Veuillez entrer un ID valide (un nombre entier).");
            this.scanner.nextLine();
        }
        return id;
    }

    public String readPostalCodeInput() {
        boolean validInput = false;
        String code = null;
        try {
            System.out.println("Saisissez l'ID du membre: ");
            code = this.scanner.nextLine();

        } catch (Exception e) {
            System.out.println("Veuillez entrer un ID valide (un nombre entier).");
            this.scanner.nextLine();
        }
        return code;

    }
}

