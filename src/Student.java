import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private int studentId;
    private int year;
    private Researcher researchSupervisor;
    private List<Course> courses = new ArrayList<>();
    private List<Mark> marks = new ArrayList<>();
    private int failedCourses = 0;

    public Student(String username, String password, int studentId, int year) {
        super(username, password, "student");
        this.studentId = studentId;
        this.year = year;
    }

    public void registerForCourse(Course course) {        if (this.year != course.getTargetYear()) {
            System.out.println("Registration failed: Course " + course.getCourseName() + " is for year " + course.getTargetYear());
            return;
        }        if (failedCourses >= 3) {
            System.out.println("Registration failed: You have failed 3 or more courses.");
            return;
        }
        if (courses.stream().mapToInt(Course::getCredits).sum() + course.getCredits() > 21) {
            System.out.println("Registration failed: Credit limit exceeded.");
            return;
        }
        courses.add(course);
        course.addStudent(this);
        System.out.println(getUsername() + " successfully registered for " + course.getCourseName());
    }

    public void viewTeacherInfo(Course course) {
        System.out.println("Teachers for " + course.getCourseName() + ":");
        course.getTeachers().forEach(System.out::println);
    }

    public void addMark(Mark mark) {
        marks.add(mark);
    }

    public void viewMarks() {
        System.out.println("Marks for " + getUsername() + ":");
        if (marks.isEmpty()) {
            System.out.println("No marks available.");
            return;
        }
        for (Mark mark : marks) {
            System.out.println("- " + mark.getCourse().getCourseName() + ": " + mark.getTotalScore() + " (" + mark.getGrade() + ")");
        }
    }

    public void rateTeacher(Teacher teacher, int rating) {
        if (rating < 1 || rating > 5) {
            System.out.println("Invalid rating. Please provide a rating between 1 and 5.");
            return;
        }
        teacher.addRating(rating);
        System.out.println("You have rated " + teacher.getUsername() + " with " + rating + " stars.");
        Logger.getInstance().log(getUsername(), "Rated teacher " + teacher.getUsername() + " with " + rating);
    }

    public String getTranscript() {
        StringBuilder transcript = new StringBuilder("Transcript for " + getUsername() + "\n");
        transcript.append("----------------------------------\n");
        transcript.append("ID: ").append(studentId).append("\n");
        transcript.append("Year: ").append(year).append("\n\n");
        transcript.append("Courses and Marks:\n");

        if (marks.isEmpty()) {
            transcript.append("No marks recorded.\n");
        } else {
            for (Mark mark : marks) {
                transcript.append(String.format("- %-30s | Score: %-5d | Grade: %s\n",
                        mark.getCourse().getCourseName(), mark.getTotalScore(), mark.getGrade()));
            }
        }
        
        transcript.append("\nTotal Failed Courses: ").append(failedCourses).append("\n");
        transcript.append("----------------------------------");
        return transcript.toString();
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Researcher getResearchSupervisor() {
        return researchSupervisor;
    }

    public void setResearchSupervisor(Researcher researchSupervisor) throws HIndexException {
        if (year == 4 && researchSupervisor.gethIndex() < 3) {
            throw new HIndexException("Supervisor's h-index must be 3 or greater.");
        }
        this.researchSupervisor = researchSupervisor;
    }

    public int getFailedCourses() {
        return failedCourses;
    }

    public void incrementFailedCourses() {
        this.failedCourses++;
    }
}
