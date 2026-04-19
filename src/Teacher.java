import java.util.ArrayList;
import java.util.List;

public class Teacher extends Employee {
    private TeacherTitle title;
    private List<Course> courses = new ArrayList<>();
    private List<Integer> ratings = new ArrayList<>();

    public Teacher(String username, String password, int employeeId, TeacherTitle title) {
        super(username, password, "teacher", employeeId);
        this.title = title;
    }

    public void viewStudents(Course course) {
        System.out.println("Students in " + course.getCourseName() + ":");
        course.getStudents().forEach(s -> System.out.println(s.getUsername()));
    }

    public void putMark(Mark mark, int firstAtt, int secondAtt, int finalExam) {
        mark.setFirstAttestation(firstAtt);
        mark.setSecondAttestation(secondAtt);
        mark.setFinalExam(finalExam);
        mark.getStudent().addMark(mark);
        if (mark.getTotalScore() < 50) {
            mark.getStudent().incrementFailedCourses();
        }
    }
    
    public void addCourseMaterial(Course course, String material) {
        course.addCourseMaterial(material);
        Logger.getInstance().log(getUsername(), "Added material '" + material + "' to course " + course.getCourseName());
    }

    public void deleteCourseMaterial(Course course, String material) {
        course.deleteCourseMaterial(material);
        Logger.getInstance().log(getUsername(), "Deleted material '" + material + "' from course " + course.getCourseName());
    }

    public void sendMessage(User recipient, String message) {
        System.out.println("Message from " + getUsername() + " to " + recipient.getUsername() + ": " + message);
        Logger.getInstance().log(getUsername(), "Sent message to " + recipient.getUsername());
    }

    public void sendComplaint(Manager manager, String complaint) {
        System.out.println("Complaint from " + getUsername() + " to " + manager.getUsername() + ": " + complaint);
        Logger.getInstance().log(getUsername(), "Sent complaint to manager " + manager.getUsername());
    }

    public TeacherTitle getTitle() {
        return title;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addRating(int rating) {
        ratings.add(rating);
    }

    public double getAverageRating() {
        if (ratings.isEmpty()) {
            return 0.0;
        }
        return ratings.stream().mapToInt(Integer::intValue).average().getAsDouble();
    }
}
