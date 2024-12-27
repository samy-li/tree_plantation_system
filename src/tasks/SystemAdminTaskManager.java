package tasks;

import db.DataManager;
import users.Member;

public class SystemAdminTaskManager implements AdminRole {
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
