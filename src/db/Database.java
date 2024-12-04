package db;

import organization.Organization;
import trees.Task;
import trees.Tree;
import users.Member;
import users.Team;
import users.User;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * La classe Database implémente l'interface Loadable et permet de charger 
 * des données à partir de fichiers CSV pour différentes entités du système 
 * comme les équipes, les arbres, les utilisateurs, les tâches, les organisations, 
 * et les membres. Chaque méthode est responsable du chargement des données 
 * pour une entité spécifique.
 */
public class Database implements Loadable {

    /**
     * Charge les équipes à partir d'un fichier CSV et retourne une liste d'objets Team.
     *
     * @param path Le chemin du fichier CSV contenant les informations des équipes.
     * @return Une liste d'objets Team représentant les équipes chargées.
     */
    @Override
    public ArrayList<Team> loadTeamsFromCSV(String path) {
        ArrayList<Team> teams = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            br.readLine();  // Ignorer l'en-tête
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int teamId = Integer.parseInt(data[0]);
                String teamName = data[1];
                int organizationId = Integer.parseInt(data[2]);
                String leaderName = data[3];
                String leaderEmail = data[4];
                int numberOfMembers = Integer.parseInt(data[5]);
                String focusArea = data[6];

                Team team = new Team(teamId, teamName, organizationId, leaderName, leaderEmail, numberOfMembers, focusArea);
                teams.add(team);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return teams;
    }

    /**
     * Charge les arbres à partir d'un fichier CSV et retourne une liste d'objets Tree.
     *
     * @param path Le chemin du fichier CSV contenant les informations des arbres.
     * @return Une liste d'objets Tree représentant les arbres chargés.
     */
    @Override
    public ArrayList<Tree> loadTreesFromCSV(String path){
    ArrayList<Tree> trees = new ArrayList<>();
    try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
        String line;
        bufferedReader.readLine();
        while ((line = bufferedReader.readLine()) != null) {
            String[] data = line.split(",");
            int id = Integer.parseInt(data[0].trim());
            String type = data[1].trim();
            String postalCode = data[2].trim();
            double height = Double.parseDouble(data[3].trim());
            int age = Integer.parseInt(data[4].trim());
            String season = data[5].trim();
            String etat = data[6].trim();


            trees.add(new Tree(id,type,postalCode, height, age, season,etat));

        }

    } catch (IOException e) {
        System.err.println("Erreur: impossible d'ouvrir le fichier");
    }
    return trees;

}


@Override
public ArrayList<Utilisateur> loadUsersFromCSV(String path)  {
        ArrayList<Utilisateur> users = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
            String line;
            bufferedReader.readLine();  // Ignorer l'en-tête
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0].trim());
                String type = data[1].trim();
                String postalCode = data[2].trim();
                double height = Double.parseDouble(data[3].trim());
                int age = Integer.parseInt(data[4].trim());
                String season = data[5].trim();
                String etat = data[6].trim();

                trees.add(new Tree(id, type, postalCode, height, age, season, etat));
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return trees;
    }

    /**
     * Charge les utilisateurs à partir d'un fichier CSV et retourne une liste d'objets Utilisateur.
     *
     * @param path Le chemin du fichier CSV contenant les informations des utilisateurs.
     * @return Une liste d'objets Utilisateur représentant les utilisateurs chargés.
     */
    @Override
    public ArrayList<Utilisateur> loadUsersFromCSV(String path) {
        ArrayList<Utilisateur> users = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            bufferedReader.readLine();  // Ignorer l'en-tête
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split(",");
                String nomUtilisateur = data[0].trim();
                String motDePasse = data[1].trim();
                String role = data[2].trim();

                users.add(new Utilisateur(nomUtilisateur, motDePasse, role));
            }

        } catch (IOException e) {
            System.err.println("Erreur: impossible d'ouvrir le fichier");
        }
        return users;
    }

    /**
     * Charge les tâches à partir d'un fichier CSV et retourne une liste d'objets Task.
     *
     * @param path Le chemin du fichier CSV contenant les informations des tâches.
     * @return Une liste d'objets Task représentant les tâches chargées.
     */
    @Override
    public ArrayList<Task> loadTasksFromCSV(String path) {
        ArrayList<Task> tasks = new ArrayList<>();
    try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
        String line;
        bufferedReader.readLine();
        while ((line = bufferedReader.readLine()) != null) {
            String[] data = line.split(",");

            int taskId = Integer.parseInt(data[0]);
            int treeId = Integer.parseInt(data[1].trim());
            int personId = Integer.parseInt(data[2].trim());
            String taskType = data[3].trim();
            String taskName = data[4].trim();
            String attrDate = data[5].trim();
            String endDate = data[6].trim();
            String taskState = data[7].trim();
            String description = data[8].trim();
            double taskDuration = 0.0;
            String comment = data[10].trim();
            Task task = new Task(taskId, treeId, personId,taskType, taskName,
                    attrDate, endDate, taskState, description,
                    taskDuration, comment);

            tasks.add(task);


        }

    } catch (IOException e) {
        System.err.println("Erreur: impossible d'ouvrir le fichier");
    }
    return tasks;
}


@Override
public ArrayList<Organisation> loadOrganizationsFromCSV(String path){
        ArrayList<Organisation> organisations = new ArrayList<>();
    try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
        String line;
        bufferedReader.readLine();
        while ((line = bufferedReader.readLine()) != null) {
            String[] data = line.split(",");
            int id = Integer.parseInt(data[0]);
            String name = data[1].trim();
            String address = data[2].trim();
            String telNumber = data[3].trim();
            String email = data[4].trim();


            organisations.add(new Organisation(id,name, address, telNumber, email));

        }

    } catch (IOException e) {
        System.err.println("Erreur: impossible d'ouvrir le fichier");
    }
    return organisations;


}


@Override
public ArrayList<Member> loadMembersFromCSV(String path) {
        ArrayList<Member> members = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
            String line;
            bufferedReader.readLine();  // Ignorer l'en-tête
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split(",");
                int taskId = Integer.parseInt(data[0]);
                int treeId = Integer.parseInt(data[1].trim());
                int personId = Integer.parseInt(data[2].trim());
                String taskType = data[3].trim();
                String taskName = data[4].trim();
                String attrDate = data[5].trim();
                String endDate = data[6].trim();
                String taskState = data[7].trim();
                String description = data[8].trim();
                double taskDuration = 0.0;
                String comment = data[10].trim();

                Task task = new Task(taskId, treeId, personId, taskType, taskName, attrDate, endDate, taskState, description, taskDuration, comment);
                tasks.add(task);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return tasks;
    }

    /**
     * Charge les organisations à partir d'un fichier CSV et retourne une liste d'objets Organisation.
     *
     * @param path Le chemin du fichier CSV contenant les informations des organisations.
     * @return Une liste d'objets Organisation représentant les organisations chargées.
     */
    @Override
    public ArrayList<Organisation> loadOrganizationsFromCSV(String path) {
        ArrayList<Organisation> organisations = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            bufferedReader.readLine();  // Ignorer l'en-tête
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1].trim();
                String address = data[2].trim();
                String telNumber = data[3].trim();
                String email = data[4].trim();

                organisations.add(new Organisation(id, name, address, telNumber, email));
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return organisations;
    }

    /**
     * Charge les membres à partir d'un fichier CSV et retourne une liste d'objets Member.
     *
     * @param path Le chemin du fichier CSV contenant les informations des membres.
     * @return Une liste d'objets Member représentant les membres chargés.
     */
    @Override
    public ArrayList<Member> loadMembersFromCSV(String path) {
        ArrayList<Member> members = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            bufferedReader.readLine();  // Ignorer l'en-tête
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                String role = data[2].trim();

                members.add(new Member(id, name, role));
            }

        } catch (IOException e) {
            System.err.println("Erreur: impossible d'ouvrir le fichier");
        }
        return members;
    }
}
