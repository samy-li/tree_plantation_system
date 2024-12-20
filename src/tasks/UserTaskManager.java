package tasks;

import db.DataManager;
import db.DataSet;
import organization.Organization;
import trees.Task;
import trees.Tree;
import users.User;

public class UserTaskManager implements UserRole {
    private UserInputManager userInputManager;
    private DataSet dataset;

    public UserTaskManager(UserInputManager userInputManager, DataSet dataSet) {
        this.userInputManager = userInputManager;
        this.dataset = dataSet;

    }

    @Override
    public void afficherInformationsArbre() {
        int id = userInputManager.readTreeInput();
        Tree tree = DataManager.getTreeById(id, dataset.getTrees());
        if(tree != null){
           tree.afficherDetails();
        }else {
            System.out.println("Aucun arbre avec cet ID dans la base de données");
        }



    }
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

