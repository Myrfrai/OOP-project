import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataStorage dataStorage = new DataStorage();
        List<User> users = new ArrayList<>();

        Admin admin = new Admin("admin", "Aa123456");
        users.add(admin);

        Teacher teacher1 = new Teacher("M.Muratbekova", "Aa1234", 101, TeacherTitle.PROFESSOR);
        users.add(teacher1);

        Researcher researcher1 = new Researcher("Fernando Mikic-Fonte", "retake", 102, 5);
        users.add(researcher1);

        Student student1 = new Student("Azamat", "Aa12", 201, 4);
        users.add(student1);
        
        Manager manager = new Manager("Marat", "password", 301, ManagerType.DEPARTMENT);
        users.add(manager);

        for (User user : users) {
            dataStorage.saveUser(user);
        }

        System.out.println("--- System Initialization Complete ---");

        // 1. Authentication Demo
        System.out.println("\n--- Authentication Demo ---");
        User user = dataStorage.getUser("M.Muratbekova");

        if (user != null && user.authenticate("Aa1234")) {
            System.out.println("Authentication successful for " + user.getUsername());
            Logger.getInstance().log(user.getUsername(), "Logged in");
        } else {
            System.out.println("Authentication failed.");
        }

        // 2. Admin Demo
        System.out.println("\n--- Admin Demo ---");
        Student student2 = new Student("Nurazamat", "Aa", 202, 1);
        admin.addUser(dataStorage, student2);
        System.out.println("Admin added new user: " + student2.getUsername());

        // Admin updates a user
        student2.setPassword("new_password");
        admin.updateUser(dataStorage, student2);
        System.out.println("Admin updated user: " + student2.getUsername());

        // Admin removes a user
        admin.removeUser(dataStorage, student2);
        System.out.println("Admin removed user: " + student2.getUsername());

        // Admin views logs
        admin.viewLogs();

        // 3. Course and Registration Demo
        System.out.println("\n--- Course and Registration Demo ---");
        manager.createCourse(dataStorage, "Object-Oriented Programming", 5, "Computer Science", 4);
        manager.createCourse(dataStorage, "ADS", 6, "Computer Science", 2);
        
        Course oop = dataStorage.getCourse("Object-Oriented Programming");
        Course algorithms = dataStorage.getCourse("ADS");
        
        manager.assignCourse(teacher1, oop);
        System.out.println("Manager assigned " + oop.getCourseName() + " to " + teacher1.getUsername());

        student1.registerForCourse(oop);
        
        // Student views teacher info
        System.out.println("\n--- Student Views Teacher Info ---");
        student1.viewTeacherInfo(oop);

        // Teacher views students in a course
        System.out.println("\n--- Teacher Views Students ---");
        teacher1.viewStudents(oop);

        System.out.println("\n--- Teacher Manages Course Materials ---");
        teacher1.addCourseMaterial(oop, "Lecture 1 Slides");
        teacher1.addCourseMaterial(oop, "Syllabus");
        System.out.println("Course materials for " + oop.getCourseName() + ": " + oop.getCourseMaterials());
        teacher1.deleteCourseMaterial(oop, "Syllabus");
        System.out.println("Course materials for " + oop.getCourseName() + " after deletion: " + oop.getCourseMaterials());

        System.out.println("\n--- Teacher Sends a Message ---");
        teacher1.sendMessage(student1, "Welcome to the course!");

        System.out.println("\n--- Student Rates Teacher ---");
        student1.rateTeacher(teacher1, 5);
        student1.rateTeacher(teacher1, 4);
        System.out.println("Average rating for " + teacher1.getUsername() + ": " + teacher1.getAverageRating());

        // 4. Marking Demo
        System.out.println("\n--- Marking Demo ---");
        Mark mark = new Mark(student1, oop);
        teacher1.putMark(mark, 10, 15, 12); // Student fails the course
        System.out.println(teacher1.getUsername() + " put a mark for " + student1.getUsername() + " in " + oop.getCourseName());
        System.out.println("Total score: " + mark.getTotalScore());
        System.out.println(student1.getUsername() + " has failed " + student1.getFailedCourses() + " course(s).");

        System.out.println("\n--- Student Views Marks and Transcript ---");
        student1.viewMarks();
        System.out.println(student1.getTranscript());

        // Student tries to register for another course after failing
        System.out.println("\n--- Student Registration after Failing ---");
        student1.incrementFailedCourses(); // Simulate 2 more failures
        student1.incrementFailedCourses();
        System.out.println(student1.getUsername() + " now has " + student1.getFailedCourses() + " failed courses.");
        student1.registerForCourse(algorithms);


        // 5. Research Demo
        System.out.println("\n--- Research Demo ---");
        try {
            student1.setResearchSupervisor(researcher1);
            System.out.println(student1.getUsername() + "'s supervisor is now " + researcher1.getUsername());
        } catch (HIndexException e) {
            System.err.println("Error setting supervisor: " + e.getMessage());
        }

        ResearchPaper paper1 = new ResearchPaper("LMS Logs and Student Performance: The Influence of Retaking a Course", List.of("Martín Liz-Domínguez", "Martín Llamas-Nistal", "Manuel Caeiro-Rodríguez", "Fernando Mikic-Fonte"), 12, 2022, 9, 5, 20, List.of("Learning management systems", "Correlation", "Soft sensors", "Conferences", "Data mining", "Engineering education"), 9.8);
        researcher1.publishPaper(paper1);

        System.out.println("\n--- Researcher's Papers (sorted by citations) ---");
        researcher1.printPapers(Comparator.comparingInt(ResearchPaper::getCitations).reversed());

        // 6. University-wide Research Info
        System.out.println("\n--- University Research Info ---");
        University university = new University(new ArrayList<>(dataStorage.getUsers().values()));
        
        System.out.println("\n--- All Research Papers in University (sorted by date) ---");
        university.printAllResearchPapers(Comparator.comparing(ResearchPaper::getYear));

        System.out.println("\n--- Top Cited Researcher ---");
        university.printTopCitedResearcher();
        
        // 7. Report Generation Demo
        System.out.println("\n--- Report Generation Demo ---");
        List<Mark> marks = new ArrayList<>();
        marks.add(mark);
        manager.createReport(marks);

        System.out.println("\n--- News Management Demo ---");
        manager.addNews(dataStorage, "Welcome Week", "Welcome to the new semester! Events start next Monday.");
        manager.addNews(dataStorage, "Library Closure", "The main library will be closed this weekend for maintenance.");
        
        student1.viewNews(dataStorage);

        List<News> allNews = dataStorage.getNews();
        if (!allNews.isEmpty()) {
            manager.deleteNews(dataStorage, allNews.get(1)); // Delete "Library Closure"
        }

        System.out.println("\n--- News after deletion ---");
        teacher1.viewNews(dataStorage);

        System.out.println("\n--- Manager Approves Registration ---");
        manager.approveRegistration(student1, oop);
        System.out.println("Course " + oop.getCourseName() + " is approved: " + oop.isApproved());

    }
}
