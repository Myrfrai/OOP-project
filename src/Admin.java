public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password, "admin");
    }

    public void addUser(DataStorage data, User user) {
        data.saveUser(user);
        Logger.getInstance().log(getUsername(), "Added user: " + user.getUsername());
    }

    public void removeUser(DataStorage data, User user) {
        data.removeUser(user.getUsername());
        Logger.getInstance().log(getUsername(), "Removed user: " + user.getUsername());
    }

    public void updateUser(DataStorage data, User userToUpdate) {
        data.saveUser(userToUpdate);
        Logger.getInstance().log(getUsername(), "Updated user: " + userToUpdate.getUsername());
    }

    public void viewLogs() {
        Logger.getInstance().viewLogs();
    }
}
