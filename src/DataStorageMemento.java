import java.io.Serializable;
import java.util.Map;

public class DataStorageMemento implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Map<String, User> users;

    public DataStorageMemento(Map<String, User> users) {
        this.users = users;
    }

    public Map<String, User> getUsers() {
        return users;
    }
}
