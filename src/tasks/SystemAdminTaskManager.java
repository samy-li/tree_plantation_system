package tasks;

import db.DataManager;
import db.DataSet;
import users.Member;

import java.util.ArrayList;
import java.util.Scanner;

public class SystemAdminTaskManager implements AdminRole {
    private UserInputManager userInputManager;
    private DataManager dataManager;
    private DataSet dataSet;
    public SystemAdminTaskManager(UserInputManager userInputManager, DataSet dataSet, DataManager dataManager) {
        this.userInputManager = userInputManager;
        this.dataSet = dataSet;
        this.dataManager = dataManager;

    }
    @Override
    public void afficherInformationsMembre() {
        System.out.println("Saisissez l'ID du membre");
        int id = userInputManager.readMemberInput();
        Member member = dataManager.getMemberDataManager().getMemeberById(id);
        if(member != null) {
            System.out.println("ID du membre: " + member.getId());
            System.out.println("Nom du membre: " + member.getName());
            System.out.println("Code postal: " + member.getPostalCode());
        }else {
            System.out.println("Ce membre n'existe pas.");
        }
    }

    @Override
    public void obtenirTachesMembre() {

        int memberId = userInputManager.readMemberInput();
        Member member = dataManager.getMemberDataManager().getMemberById(memberId);
        if (member == null) {
            System.out.println("L'ID fourni ne correspond à aucun membre.");
            return;
        }
        ArrayList<Task> memberTasks = member.getTasks();

        if (memberTasks.isEmpty()) {

            System.out.println("Ce membre n'a aucune tâche.");
            return;
        }
        System.out.println("Les tâches qui sont assignées au membre " + member.getName());


        for (Task task : memberTasks) {
            task.afficherDetailsTask(task);
        }
    }

    @Override
    public void obtenirTachesARealiserMembre() {

        int id = userInputManager.readMemberInput();

        Member member = dataManager.getMemberDataManager().getMemberById(id);

        if (member == null) {
            System.out.println("Aucun membre trouvé avec l'ID saisi");
            return;
        }

        System.out.println("Tâches à réaliser pour le membre " + member.getName());
        boolean hasPendingTasks = false;
        for (Task task : member.getTasks()) {
            if (task.getTaskState().equalsIgnoreCase("todo")) {
               task.afficherDetailsTask();
                hasPendingTasks = true;
            }
        }

        if (!hasPendingTasks) {
            System.out.println("Aucune tâche à réaliser assignée à ce membre");
        }
    }

    @Override
    public void obtenirTachesFinaliseesMembre() {
        int memberId = userInputManager.readMemberInput();

        Member member = dataManager.getMemberDataManager().getMemberById(id);

        if (member == null) {
            System.out.println("Aucun membre trouvé avec cet ID");
            return;
        }

        System.out.println("Tâches finalisées pour le membre : " + member.getName());

        for (Task task : member.getTasks()) {
            if (task.getTaskState().equalsIgnoreCase("done")) {
                task.afficherDetailsTask();
            }
        }
    }

    @Override
    public void afficherTachesParZone() {

    }
}
