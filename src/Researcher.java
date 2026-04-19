import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Researcher extends Employee implements IResearcher {
    private int hIndex;
    private List<ResearchPaper> papers = new ArrayList<>();

    public Researcher(String username, String password, int employeeId, int hIndex) {
        super(username, password, "researcher", employeeId);
        this.hIndex = hIndex;
    }

    public void publishPaper(ResearchPaper paper) {
        paper.setPublished(true);
        papers.add(paper);
    }

    @Override
    public int gethIndex() {
        return hIndex;
    }

    @Override
    public void printPapers(Comparator<ResearchPaper> comparator) {
        papers.stream().sorted(comparator).forEach(System.out::println);
    }

    public List<ResearchPaper> getPapers() {
        return papers;
    }
}
