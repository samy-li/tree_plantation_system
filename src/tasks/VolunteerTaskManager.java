package tasks;

import db.DataManager;
import organization.Organization;
import trees.Task;
import users.User;

import java.util.Scanner;

public class VolunteerTaskManager implements BaseTasks {
    private Scanner scanner;


    @Override
    public void afficherInformationsArbre() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id, organizations);
        if (org != null) {
            for (Task task : org.getTasks()) {
                System.out.println("ID de la tâche : " + task.getTaskId());
                System.out.println("Type de la tâche : " + task.getTaskType());
                System.out.println("Nom de la tâche : " + task.getTaskName());
                System.out.println("Etat : " + task.getTaskState());
                System.out.println("Date d'attribution : " + task.getAttrDate());

            }
        }}
            @Override
            public void afficherTachesArbre () {

            }

            @Override
            public void signalerEtatArbre () {

            }

            @Override
            public void performTaskOnTree (User currentUser){

            }
        }
    }
}