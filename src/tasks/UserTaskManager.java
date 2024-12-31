package tasks;

import db.DataManager;
import db.DataSet;
import trees.Tree;
import users.User;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class UserTaskManager implements UserRole, PlantingService {
    private DataManager dataManager;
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

    public UserTaskManager(UserInputManager userInputManager, DataSet dataSet, DataManager dataManager) {
        this.userInputManager = userInputManager;
        this.dataset = dataSet;
        this.dataManager = dataManager;

    }

    @Override
    public void afficherInformationsArbre() {
        int id = userInputManager.readTreeInput();
        Tree tree = dataManager.getTreeDataManager().getTreeById(id);
        if(tree != null){
           tree.afficherDetails();
        }else {
            System.out.println("Aucun arbre avec cet ID dans la base de données");
        }


    }
            @Override
            public void afficherTachesArbre () {
                int id = userInputManager.readTreeInput();
                Tree tree = dataManager.getTreeDataManager().getTreeById(id);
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

                Tree tree = dataManager.getTreeDataManager().getTreeById(id);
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
                int id = userInputManager.readTreeInput();
                Tree tree = dataManager.getTreeDataManager().getTreeById(id);
                if (tree != null) {
                    if (!tree.getTasks().isEmpty()) {
                        System.out.println("Voici la liste des tâches disponibles à effectuer: ");
                        if (Objects.equals(currentUser.getRole(), "volunteer")) {
                            int taskCount = 0;
                            for (Task task : tree.getTasks()) {

                                if (task.getTaskType().equalsIgnoreCase("basic") && task.getTaskState().equalsIgnoreCase("todo")) {
                                    taskCount++;
                                    System.out.println("ID: " + task.getTaskId() + " Nom de la tâche: " + task.getTaskName());
                                    int taskId = userInputManager.readTaskInput();
                                    Task taskToDo = dataManager.getTaskDataManager().getTaskById(taskId);
                                    if(taskToDo!=null){
                                        taskToDo.setTaskState("done");

                                    }else {
                                        System.out.println("Erreur lors de la récupération de la tâche");
                                    }
                                }


                            }
                            if (taskCount == 0) {
                                System.out.println("Aucune tâche disponible pour ce membre");
                            }
                        } else {
                            int taskCount = 0;
                            for (Task task : tree.getTasks()) {

                                if (!task.getTaskType().equalsIgnoreCase("basic") && task.getTaskState().equalsIgnoreCase("todo")) {
                                    taskCount++;
                                    System.out.println("ID: " + task.getTaskId() + " Nom de la tâche: " + task.getTaskName());
                                    int taskId = userInputManager.readTaskInput();
                                    Task taskToDo = dataManager.getTaskDataManager().getTaskById(taskId);
                                    if(taskToDo!=null){
                                        taskToDo.setTaskState("done");

                                    }else {
                                        System.out.println("Erreur lors de la récupération de la tâche");
                                    }
                                }
                            }
                            if (taskCount == 0) {
                                System.out.println("Aucune tâche disponible pour ce membre");
                            }
                        }

                    } else {
                        System.out.println("Aucune tâche ne peut être effectuée pour cette arbre");
                    }

                } else {
                    System.out.println("Cette arbre n'existe pas");
                }

            }
    @Override
    public void plantTree() {
        TreePlanter treePlanter = new TreePlanter(userInputManager, dataManager, dataset);
        treePlanter.planTree();

    }
}

