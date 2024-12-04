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

public class Database implements Loadable{


     @Override
    public ArrayList<Team> loadTeamsFromCSV(String path) {
        ArrayList<Team> teams = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("D:/MGL7010/test projet2/mgl-7010-projet-2/src/team.csv"))) {
            String line;
            br.readLine();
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
            bufferedReader.readLine();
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


 @Override 
    public ArrayList<Task> loadTasksFromCSV(String path)  {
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
            bufferedReader.readLine();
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