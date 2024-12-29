package tasks;

import db.DataManager;
import db.DataSet;
import organization.Organization;

public class OrganizationAdminTaskManager extends Admin implements OrganizationAdminRole{
    public OrganizationAdminTaskManager(DataManager dataManager, UserInputManager userInputManager, DataSet dataSet) {
        super(dataManager, userInputManager, dataSet);
    }

    @Override
    public void afficherTachesOrganisation() {
        int id = super.getUserInputManager().readOrganizationInput();
        Organization org = super.getDataManager().getOrganizationDataManager().getOrganizationById(id);
        if(org != null){
            for(Task task:org.getTasks()){
                task.afficherDetailsTask();
            }
        }
    }

    @Override
    public void afficherTachesARealiserOrganisation() {
        int id = super.getUserInputManager().readOrganizationInput();
        Organization org = super.getDataManager().getOrganizationDataManager().getOrganizationById(id);
        if(org != null) {
            for(Task task:org.getTasks()){
                if(task.getTaskState().equalsIgnoreCase("todo")) {
                    task.afficherDetailsTask();
                }

            }

        }

    }

    @Override
    public void afficherTachesFinaliseesOrganisation() {
        int id = super.getUserInputManager().readOrganizationInput();
        Organization org = super.getDataManager().getOrganizationDataManager().getOrganizationById(id);
        if(org != null) {
            for(Task task:org.getTasks()){
                if(task.getTaskState().equalsIgnoreCase("done")) {
                    task.afficherDetailsTask();
                }

            }

        }
    }
}
