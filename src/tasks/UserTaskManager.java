package tasks;

import db.DataManager;
import organization.Organization;
import trees.Task;
import trees.Tree;
import users.User;

public class UserTaskManager implements UserRole {
    private UserInputManager userInputManager;

    public UserTaskManager(UserInputManager userInputManager) {
        this.userInputManager = userInputManager;

    }

    @Override
    public void afficherInformationsArbre() {
        int id = userInputManager.readTreeInput();
        Tree tree = DataManager.getTreeById(id, dataset.getTrees());
        if(tree != null){
           tree.afficherDetails();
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

