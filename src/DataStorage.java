import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStorage implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<String, User> users = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();
    private List<News> news = new ArrayList<>();

    public void saveUser(User user) {
        users.put(user.getUsername(), user);
    }

    public User getUser(String username) {
        return users.get(username);
    }

    public void saveCourse(Course course) {
        courses.put(course.getCourseName(), course);
    }

    public Course getCourse(String courseName) {
        return courses.get(courseName);
    }

    public void addNews(News newsItem) {
        news.add(newsItem);
    }

    public void removeNews(News newsItem) {
        news.remove(newsItem);
    }

    public List<News> getNews() {
        return new ArrayList<>(news);
    }

    public void removeUser(String username) {
        users.remove(username);
    }

    public DataStorageMemento save() {
        return new DataStorageMemento(this.users);
    }

    public void restore(DataStorageMemento memento) {
        this.users = memento.getUsers();
    }

    public Map<String, User> getUsers() {
        return users;
    }

    public Map<String, Course> getCourses() {
        return courses;
    }
}
