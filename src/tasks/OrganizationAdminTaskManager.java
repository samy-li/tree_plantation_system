package tasks;

import db.DataManager;
import db.DataSet;

public class OrganizationAdminTaskManager extends Admin{
    public OrganizationAdminTaskManager(DataManager dataManager, UserInputManager userInputManager, DataSet dataSet) {
        super(dataManager, userInputManager, dataSet);
    }
}
