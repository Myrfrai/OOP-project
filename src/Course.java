import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private String courseName;
    private int credits;
    private String major;
    private int targetYear;
    private List<Teacher> teachers = new ArrayList<>();
    private List<Student> students = new ArrayList<>();
    private List<String> courseMaterials = new ArrayList<>();
    private boolean isApproved;

    public Course(String courseName, int credits, String major, int targetYear) {
        this.courseName = courseName;
        this.credits = credits;
        this.major = major;
        this.targetYear = targetYear;
        this.isApproved = false;
    }

    public void addCourseMaterial(String material) {
        courseMaterials.add(material);
    }

    public void deleteCourseMaterial(String material) {
        courseMaterials.remove(material);
    }

    public List<String> getCourseMaterials() {
        return courseMaterials;
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public String getMajor() {
        return major;
    }

    public int getTargetYear() {
        return targetYear;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public List<Student> getStudents() {
        return students;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

    public int getCredits() {
        return credits;
    }
}
