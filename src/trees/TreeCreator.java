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
 public void addTree(Tree tree) {
    this.trees.add(tree);  // Ajoute l'arbre à la liste des arbres
    this.dataSet.setTrees(trees);  // Met à jour le DataSet avec la nouvelle liste d'arbres
    System.out.println("Arbre ajouté  " + tree);  // Affiche un message de confirmation
 }
    
}
