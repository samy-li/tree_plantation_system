package tasks;

import db.DataManager;
import db.DataSet;
import users.Member;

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

    }

    @Override
    public void obtenirTachesARealiserMembre() {

    }

    @Override
    public void obtenirTachesFinaliseesMembre() {

    }

    @Override
    public void afficherTachesParZone() {

    }
}
