class Course {
    private String title;
    private int duration;
    private String instructor;

    Course(String title, int duration, String instructor) {
        this.title = title;
        this.duration = duration;
        this.instructor = instructor;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    void getCourseInfo() {
        System.out.println("Course: " + title + " | Duration: " + duration + " hours | Instructor: " + instructor);
    }
}

class LiveCourse extends Course {
    private String scheduleTime;

    LiveCourse(String title, int duration, String instructor, String scheduleTime) {
        super(title, duration, instructor);
        this.scheduleTime = scheduleTime;
    }

    public String getScheduleTime() { return scheduleTime; }
    public void setScheduleTime(String scheduleTime) { this.scheduleTime = scheduleTime; }

    @Override
    void getCourseInfo() {
        super.getCourseInfo();
        System.out.println("Type: Live | Schedule: " + scheduleTime);
    }
}

class RecordedCourse extends Course {
    private int videoCount;

    RecordedCourse(String title, int duration, String instructor, int videoCount) {
        super(title, duration, instructor);
        this.videoCount = videoCount;
    }

    public int getVideoCount() { return videoCount; }
    public void setVideoCount(int videoCount) { this.videoCount = videoCount; }

    @Override
    void getCourseInfo() {
        super.getCourseInfo();
        System.out.println("Type: Recorded | Videos: " + videoCount);
    }
}

public class CoursePortal {
    public static void main(String[] args) {
        Course[] courses = {
            new LiveCourse("Football masterclass", 70, "Sir Alix Ferguson", "Mon/Wed 6:00 PM"),
            new RecordedCourse("hair dryer", 30, "Goat Ronaldo ", 27)
        };

        for (Course c : courses) {
            c.getCourseInfo();
            System.out.println();
        }
    }
}
