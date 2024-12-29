package tasks;

import db.DataManager;
import db.DataSet;
import users.Member;
import users.Team;

public class TeamAdminTaskManager extends Admin implements TeamAdminRole{
    public TeamAdminTaskManager(DataManager dataManager, UserInputManager userInputManager, DataSet dataSet) {
        super(dataManager, userInputManager, dataSet);
    }

    @Override
    public void afficherTachesEquipe() {

    }

    @Override
    public void afficherTachesARealiserEquipe() {
        System.out.println("Saisissez l'ID de l'équipe :");
        int teamId = this.getUserInputManager().readTeamInput();

        Team team = getDataManager().getTeamDataManager().getTeamById(teamId);

        if (team == null) {
            System.out.println("Aucune équipe trouvée avec cet ID.");
            return;
        }

        System.out.println("Tâches à réaliser pour l'équipe : " + team.getTeamName());

        for (Member member : team.getMembers()) {
            for (Task task : member.getTasks()) {

                if (task.getTaskState().equalsIgnoreCase("todo")) {

                    task.afficherDetailsTask();

                }
            }
        }
    }

    @Override
    public void afficherTachesFinaliseesEquipe() {
        System.out.println("Saisissez l'ID de l'équipe :");
        int teamId = this.getUserInputManager().readTeamInput();

        Team team = getDataManager().getTeamDataManager().getTeamById(teamId);

        if (team == null) {
            System.out.println("Aucune équipe trouvée avec cet ID.");
            return;
        }

        System.out.println("Tâches finalisées pour l'équipe : " + team.getTeamName());

        for (Member member : team.getMembers()) {

            for (Task task : member.getTasks()) {

                if (task.getTaskState().equalsIgnoreCase("done")) {

                    task.afficherDetailsTask();

                }
            }
        }


    }

    @Override
    public void ajouterEquipeAOrganisation() {

    }
}
