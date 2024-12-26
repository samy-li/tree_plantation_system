package tasks;

import users.User;

public interface UserRole {
    public void afficherInformationsArbre();
    public void afficherTachesArbre();
    public void signalerEtatArbre();
    public void performTaskOnTree(User currentUser);
}
