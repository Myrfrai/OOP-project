import java.util.List;

public class ResearchPaper {
    private String title;
    private List<String> authors;
    private int pages;
    private int year;
    private int citations;
    private boolean isPublished;
    private final int figures;
    private final int references;
    private final List<String> keywords;
    private final double metrics;

    public ResearchPaper(String title, List<String> authors, int pages, int year, int citations, int figures, int references, List<String> keywords, double metrics) {
        this.title = title;
        this.authors = authors;
        this.pages = pages;
        this.year = year;
        this.citations = citations;
        this.isPublished = false;
        this.figures = figures;
        this.references = references;
        this.keywords = keywords;
        this.metrics = metrics;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public void setAuthors(List<String> authors) {
        this.authors = authors;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getCitations() {
        return citations;
    }

    public void setCitations(int citations) {
        this.citations = citations;
    }

    public boolean isPublished() {
        return isPublished;
    }

    public void setPublished(boolean published) {
        isPublished = published;
    }

    public int getFigures() {
        return figures;
    }

    public int getReferences() {
        return references;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public double getMetrics() {
        return metrics;
    }

    @Override
    public String toString() {
        return "ResearchPaper{" +
                "title='" + title + '\'' +
                ", authors=" + authors +
                ", pages=" + pages +
                ", year=" + year +
                ", citations=" + citations +
                ", figures=" + figures +
                ", references=" + references +
                ", keywords=" + keywords +
                ", metrics=" + metrics +
                '}';
    }
}
