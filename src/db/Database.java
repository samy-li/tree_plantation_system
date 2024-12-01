

public class Database implements Loadable{

    @Override
public ArrayList<Tree> loadTreesFromCSV(String path){
    ArrayList<Tree> trees = new ArrayList<>();
    try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
        String line;
        bufferedReader.readLine();
        while ((line = bufferedReader.readLine()) != null) {
            String[] data = line.split(",");
            int id = Integer.parseInt(data[0].trim());
            String type = data[1].trim();
            String postalCode = data[2].trim();
            double height = Double.parseDouble(data[3].trim());
            int age = Integer.parseInt(data[4].trim());
            String season = data[5].trim();
            String etat = data[6].trim();


            trees.add(new Tree(id,type,postalCode, height, age, season,etat));

        }

    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    return trees;

}


}