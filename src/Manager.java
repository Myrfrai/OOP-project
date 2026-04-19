import java.util.Comparator;
import java.util.List;

public class Manager extends Employee {
    private ManagerType type;

    public Manager(String username, String password, int employeeId, ManagerType type) {
        super(username, password, "manager", employeeId);
        this.type = type;
    }

    public void approveRegistration(Student student, Course course) {
        if (course.getStudents().contains(student)) {
            course.setApproved(true);
            System.out.println("Registration of " + student.getUsername() + " for " + course.getCourseName() + " approved by " + getUsername());
            Logger.getInstance().log(getUsername(), "Approved registration for " + student.getUsername());
        } else {
            System.out.println("Approval failed: " + student.getUsername() + " is not registered for " + course.getCourseName());
        }
    }

    public void assignCourse(Teacher teacher, Course course) {
        teacher.addCourse(course);
        course.addTeacher(teacher);
    }

    public void createCourse(DataStorage data, String courseName, int credits, String major, int targetYear) {
        Course newCourse = new Course(courseName, credits, major, targetYear);
        data.saveCourse(newCourse);
        Logger.getInstance().log(getUsername(), "Created course: " + courseName);
    }

    public void createReport(List<Mark> marks) {
        ReportGenerator.getInstance().generateMarksReport(marks);
    }
    
    public void addNews(DataStorage data, String title, String content) {
        News newsItem = new News(title, content);
        data.addNews(newsItem);
        Logger.getInstance().log(getUsername(), "Added news: " + title);
    }

    public void deleteNews(DataStorage data, News newsItem) {
        data.removeNews(newsItem);
        Logger.getInstance().log(getUsername(), "Deleted news: " + newsItem.getTitle());
    }

    public void viewStudents(List<Student> students, Comparator<Student> comparator) {
        students.stream().sorted(comparator).forEach(System.out::println);
    }

    public ManagerType getType() {
        return type;
    }
}
