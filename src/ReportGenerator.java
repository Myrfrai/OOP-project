import java.util.List;

public class ReportGenerator {
    private static ReportGenerator instance;

    private ReportGenerator() {}

    public static ReportGenerator getInstance() {
        if (instance == null) {
            instance = new ReportGenerator();
        }
        return instance;
    }

    public void generateMarksReport(List<Mark> marks) {
        double average = marks.stream().mapToInt(Mark::getScore).average().orElse(0);
        long count = marks.stream().count();
        System.out.println("Total marks: " + count);
        System.out.println("Average score: " + average);
    }
}
