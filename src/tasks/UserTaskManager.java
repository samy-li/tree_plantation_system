package tasks;

import db.DataManager;
import db.DataSet;
import organization.Organization;
import trees.Task;
import trees.Tree;
import users.User;

import java.util.ArrayList;

public class UserTaskManager implements UserRole {
    private UserInputManager userInputManager;
    private DataSet dataset;
    public enum TreeState {
        EXCELLENT("excellent"),
        BON("bon"),
        MAUVAIS("mauvais"),
        MALADE("malade"),
        A_REtirer("à retirer"),
        MORT("mort");

        public final String state;
        TreeState(String state) {
            this.state = state;
        }

        public String getState() {
            return state;
        }
    }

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
                int id = userInputManager.readTreeInput();
                Tree tree = DataManager.getTreeById(id, dataset.getTrees());
                if (tree != null) {
                    ArrayList<Task> treeTasks = tree.getTasks();
                    if (treeTasks != null && !treeTasks.isEmpty()) {
                        for (Task task : treeTasks) {
                            System.out.println("+ ID de la tâche: " + task.getTaskId());
                            System.out.println("+ Type de la tâche: " + task.getTaskName());
                            System.out.println("+ Date d'attribution de la tâche: " + task.getAttrDate());
                            System.out.println("+ Date de finalisation de la tâche: " + (!task.getEndDate().isEmpty() ? task.getEndDate()  : "Pas encore effectuée"));
                            System.out.println(' ');
                        }
                    } else {
                        System.out.println("Aucune tâche associée à cet arbre.");
                    }
                } else {
                    System.out.println("Aucun arbre trouvé avec cet ID.");
                }

            }

            @Override
            public void signalerEtatArbre () {


            }

            @Override
            public void performTaskOnTree (User currentUser){

            }
        }

