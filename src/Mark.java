public class Mark {
    private Student student;
    private Course course;
    private int firstAttestation;
    private int secondAttestation;
    private int finalExam;

    public Mark(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public int getTotalScore() {
        return firstAttestation + secondAttestation + finalExam;
    }

    public String getGrade() {
        int score = getTotalScore();
        if (score >= 95) return "A";
        if (score >= 90) return "A-";
        if (score >= 85) return "B+";
        if (score >= 80) return "B";
        if (score >= 75) return "B-";
        if (score >= 70) return "C+";
        if (score >= 65) return "C";
        if (score >= 60) return "C-";
        if (score >= 55) return "D+";
        if (score >= 50) return "D";
        return "F";
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public int getFirstAttestation() {
        return firstAttestation;
    }

    public void setFirstAttestation(int firstAttestation) {
        this.firstAttestation = firstAttestation;
    }

    public int getSecondAttestation() {
        return secondAttestation;
    }

    public void setSecondAttestation(int secondAttestation) {
        this.secondAttestation = secondAttestation;
    }

    public int getFinalExam() {
        return finalExam;
    }

    public void setFinalExam(int finalExam) {
        this.finalExam = finalExam;
    }

    public int getScore() {
        return getTotalScore();
    }
}
