package trees;

public class TreeAttributes {
    private String barkTexture;
    private int coldResistance;
    private String leafColor;
    private double canopySize;
    private String leafDensity;
    private boolean denseShade;
    private boolean urbanAdaptation;
    private String rootSystemType;
    private String treeShape;
    private boolean producesAcorns;
    private String woodAroma;
    private String flowerType;
    private String flowerColor;
    private String flowerForm;
    private String flowerScent;
    private int bloomingPeriod;
     // Constructeur complet
     public TreeAttributes(String barkTexture, int coldResistance, String leafColor, double canopySize, 
     String leafDensity, boolean denseShade, boolean urbanAdaptation, String rootSystemType,
     String treeShape, boolean producesAcorns, String woodAroma, String flowerType,
     String flowerColor, String flowerForm, String flowerScent, int bloomingPeriod) {
this.barkTexture = barkTexture;
this.coldResistance = coldResistance;
this.leafColor = leafColor;
this.canopySize = canopySize;
this.leafDensity = leafDensity;
this.denseShade = denseShade;
this.urbanAdaptation = urbanAdaptation;
this.rootSystemType = rootSystemType;
this.treeShape = treeShape;
this.producesAcorns = producesAcorns;
this.woodAroma = woodAroma;
this.flowerType = flowerType;
this.flowerColor = flowerColor;
this.flowerForm = flowerForm;
this.flowerScent = flowerScent;
this.bloomingPeriod = bloomingPeriod;
}

// Getters et setters pour tous les attributs
public String getBarkTexture() {
    return barkTexture;
}

public void setBarkTexture(String barkTexture) {
    this.barkTexture = barkTexture;
}

public int getColdResistance() {
    return coldResistance;
}

public void setColdResistance(int coldResistance) {
    this.coldResistance = coldResistance;
}

public String getLeafColor() {
    return leafColor;
}

public void setLeafColor(String leafColor) {
    this.leafColor = leafColor;
}

public double getCanopySize() {
    return canopySize;
}

public void setCanopySize(double canopySize) {
    this.canopySize = canopySize;
}

public String getLeafDensity() {
    return leafDensity;
}

public void setLeafDensity(String leafDensity) {
    this.leafDensity = leafDensity;
}

public boolean isDenseShade() {
    return denseShade;
}

public void setDenseShade(boolean denseShade) {
    this.denseShade = denseShade;
}

public boolean isUrbanAdaptation() {
    return urbanAdaptation;
}

public void setUrbanAdaptation(boolean urbanAdaptation) {
    this.urbanAdaptation = urbanAdaptation;
}

public String getRootSystemType() {
    return rootSystemType;
}

public void setRootSystemType(String rootSystemType) {
    this.rootSystemType = rootSystemType;
}

public String getTreeShape() {
    return treeShape;
}

public void setTreeShape(String treeShape) {
    this.treeShape = treeShape;
}

public boolean isProducesAcorns() {
    return producesAcorns;
}

public void setProducesAcorns(boolean producesAcorns) {
    this.producesAcorns = producesAcorns;
}

public String getWoodAroma() {
    return woodAroma;
}

public void setWoodAroma(String woodAroma) {
    this.woodAroma = woodAroma;
}

public String getFlowerType() {
    return flowerType;
}

public void setFlowerType(String flowerType) {
    this.flowerType = flowerType;
}

public String getFlowerColor() {
    return flowerColor;
}

public void setFlowerColor(String flowerColor) {
    this.flowerColor = flowerColor;
}

public String getFlowerForm() {
    return flowerForm;
}

public void setFlowerForm(String flowerForm) {
    this.flowerForm = flowerForm;
}

public String getFlowerScent() {
    return flowerScent;
}

public void setFlowerScent(String flowerScent) {
    this.flowerScent = flowerScent;
}

public int getBloomingPeriod() {
    return bloomingPeriod;
}

public void setBloomingPeriod(int bloomingPeriod) {
    this.bloomingPeriod = bloomingPeriod;
}

}
