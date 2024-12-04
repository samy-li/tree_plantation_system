package db;

import trees.Task;
import trees.Tree;
import users.Member;
import users.Team;
import organization.Organization;
import users.User;
import java.util.ArrayList;

/**
 * Interface Loadable qui définit les méthodes pour charger les données 
 * depuis des fichiers CSV pour diverses entités du système.
 */
public interface Loadable {
    /**
     * Charge les équipes depuis un fichier CSV.
     *
     * @param path Chemin du fichier CSV.
     * @return Une liste d'objets Team.
     */
    ArrayList<Team> loadTeamsFromCSV(String path);

    /**
     * Charge les membres depuis un fichier CSV.
     *
     * @param path Chemin du fichier CSV.
     * @return Une liste d'objets Member.
     */
    ArrayList<Member> loadMembersFromCSV(String path);

    /**
     * Charge les arbres depuis un fichier CSV.
     *
     * @param path Chemin du fichier CSV.
     * @return Une liste d'objets Tree.
     */
    ArrayList<Tree> loadTreesFromCSV(String path);

    /**
     * Charge les tâches depuis un fichier CSV.
     *
     * @param path Chemin du fichier CSV.
     * @return Une liste d'objets Task.
     */
    ArrayList<Task> loadTasksFromCSV(String path);

    /**
     * Charge les organisations depuis un fichier CSV.
     *
     * @param path Chemin du fichier CSV.
     * @return Une liste d'objets Organisation.
     */
    ArrayList<Organisation> loadOrganizationsFromCSV(String path);

    /**
     * Charge les utilisateurs depuis un fichier CSV.
     *
     * @param path Chemin du fichier CSV.
     * @return Une liste d'objets Utilisateur.
     */
    ArrayList<Utilisateur> loadUsersFromCSV(String path);
}
