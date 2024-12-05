package authentication;


import users.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Authentication {
    private static final String CSV_FILE_PATH = "D:/MGL7010/test projet2/mgl-7010-projet-2/src/users.csv";
    private Map<String, User> userMap;
    private User currentUser;

    public users.User getCurrentUser() {
        return new users.User(this.currentUser.username,this.currentUser.password,this.currentUser.role);
    }


    // Classe interne pour représenter les données d'un utilisateur
    private static class User {
        String username;
        String password;
        String role;

        User(String username, String password, String role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }
        public String getCurrentUserRole(){
            return role;
        }
    }

    // Constructeur pour charger les utilisateurs depuis le fichier CSV
    public Authentication() {
        userMap = new HashMap<>();
        loadUsersFromCSV();
    }

    public String getCurrentUserRole() {
        return currentUser.role;
    }

    // Charger les utilisateurs depuis le fichier CSV dans userMap
    private void loadUsersFromCSV() {
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
            String line;
            br.readLine(); // Ignorer la ligne d'en-tête
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 3) {
                    String username = values[0];
                    String password = values[1];
                    String role = values[2];
                    userMap.put(username, new User(username, password, role));
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur de lecture du fichier CSV : " + e.getMessage());
        }
    }

    // Méthode pour authentifier l'utilisateur avec le nom d'utilisateur, le mot de passe et le rôle
    public String authenticate(String username, String password, String role) {
        User user = userMap.get(username);
        if (user != null && user.password.equals(password) && user.role.equalsIgnoreCase(role)) {
            currentUser = user;
            return getRoleMessage(user.role);
        } else {
            return "Échec de l'authentification. Identifiants invalides ou rôle incompatible.";
        }
    }

    // Méthode pour retourner un message basé sur le rôle de l'utilisateur
    private String getRoleMessage(String role) {
        switch (role.toLowerCase()) {
            case "system-admin":
                return "Bienvenue, Administrateur Système ! Vous avez un accès complet au système.";
            case "association-admin":
                return "Bienvenue, Administrateur de l'Association ! Vous pouvez gérer les paramètres et les membres de l'association.";
            case "employee":
                return "Bienvenue, Employé ! Vous pouvez voir les tâches et mettre à jour votre profil.";
            case "volunteer":
                return "Bienvenue, Volontaire ! Vous pouvez voir les tâches disponibles et enregistrer les activités terminées.";
            default:
                return "Rôle non reconnu. Accès limité.";
        }
    }


    public boolean isUserAuthenticated() {
        return currentUser != null;
    }

    public  void login() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Saisissez votre nom d'utilisateur:");

        String  username = scanner.nextLine();

        System.out.println("Saisissez votre mot de passe: ");
        String password = scanner.nextLine();
        System.out.println("Saisissez votre rôle: ");
        String role = scanner.nextLine();
        String msg = this.authenticate(username, password, role);

        System.out.println(msg);
    }



}

