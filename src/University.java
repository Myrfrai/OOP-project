import java.util.Comparator;
import java.util.List;

public class University {
    private List<User> users;

    public University(List<User> users) {
        this.users = users;
    }

    public void printAllResearchPapers(Comparator<ResearchPaper> comparator) {
        users.stream()
                .filter(u -> u instanceof IResearcher)
                .flatMap(u -> ((Researcher) u).getPapers().stream())
                .sorted(comparator)
                .forEach(System.out::println);
    }

    public void printTopCitedResearcher() {
        users.stream()
                .filter(u -> u instanceof IResearcher)
                .map(u -> (IResearcher) u)
                .max(Comparator.comparingInt(r -> ((Researcher) r).getPapers().stream().mapToInt(ResearchPaper::getCitations).sum()))
                .ifPresent(System.out::println);
    }
}
