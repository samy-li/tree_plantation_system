package tasks;

import db.DataManager;
import db.DataSet;
import organization.Organization;
import trees.Task;
import trees.Tree;
import users.User;

import java.util.ArrayList;
import java.util.Scanner;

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
                int id = userInputManager.readTreeInput();

                Tree tree = DataManager.getTreeById(id, dataset.getTrees());
                if (tree != null) {
                    System.out.println("Saisissez l'état de l'arbre parmi les choix suivants :");
                    System.out.println("1. excellent");
                    System.out.println("2. bon");
                    System.out.println("3. mauvais");
                    System.out.println("4. malade");
                    System.out.println("5. à retirer");
                    System.out.println("6. mort");
                    Scanner scanner = new Scanner(System.in);

                    int choix = scanner.nextInt();

                    TreeState etat = null;

                    switch (choix) {
                        case 1:
                            etat = TreeState.EXCELLENT;
                            break;
                        case 2:
                            etat = TreeState.BON;
                            break;
                        case 3:
                            etat = TreeState.MAUVAIS;
                            break;
                        case 4:
                            etat = TreeState.MALADE;
                            break;
                        case 5:
                            etat = TreeState.A_REtirer;
                            break;
                        case 6:
                            etat = TreeState.MORT;
                            break;
                        default:
                            System.out.println("Choix invalide.");
                            return;
                    }
                    tree.setCondition(etat.getState());

                    // Afficher l'état choisi
                    System.out.println("L'arbre "+ tree.getType() + " avec l'ID " + tree.getId() + " est maintenat dans l'état suivant : " + tree.getCondition());
                } else {
                    System.out.println("Cet arbre n'existe pas");

                }


            }

            @Override
            public void performTaskOnTree (User currentUser){

            }
        }

