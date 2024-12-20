package tasks;

import db.DataManager;
import organization.Organization;
import trees.Task;
import users.User;

import java.util.Scanner;

public class VolunteerTaskManager implements BaseTasks {
    private UserInputManager userInputManager;

    public VolunteerTaskManager(UserInputManager userInputManager) {
        this.userInputManager = userInputManager;

    }

    @Override
    public void afficherInformationsArbre() {
        int id = userInputManager.readOrganizationInput();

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