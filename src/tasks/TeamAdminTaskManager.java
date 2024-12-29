package tasks;

import db.DataManager;
import db.DataSet;

public class TeamAdminTaskManager extends Admin implements TeamAdminRole{
    public TeamAdminTaskManager(DataManager dataManager, UserInputManager userInputManager, DataSet dataSet) {
        super(dataManager, userInputManager, dataSet);
    }

    @Override
    public void afficherTachesEquipe() {

    }

    @Override
    public void afficherTachesARealiserEquipe() {

    }

    @Override
    public void afficherTachesFinaliseesEquipe() {

    }

    @Override
    public void ajouterEquipeAOrganisation() {

    }
}
