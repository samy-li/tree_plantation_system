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

}
