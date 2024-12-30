package trees;
import db.DataSet;
import trees.Tree;

import java.util.ArrayList;

public class TreeManager {
    private ArrayList<Tree> trees;  
    private DataSet dataSet;  
    public TreeManager(DataSet dataSet) {
        this.dataSet = dataSet;  
        this.trees = dataSet.getTrees();  
    }
   
 // Méthode pour ajouter un nouvel arbre à la liste des arbres
 public void addTree(Tree tree) {}
    
}
