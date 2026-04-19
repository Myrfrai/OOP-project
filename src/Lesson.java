public class Lesson {
    private String topic;
    private Course course;
    private LessonType lessonType;

    public Lesson(String topic, Course course, LessonType lessonType) {
        this.topic = topic;
        this.course = course;
        this.lessonType = lessonType;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public LessonType getLessonType() {
        return lessonType;
    }

    public void setLessonType(LessonType lessonType) {
        this.lessonType = lessonType;
    }
}
