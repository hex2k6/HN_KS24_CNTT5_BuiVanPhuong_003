package re.hackthon.Model;

import groovy.transform.TimedInterrupt;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jdk.jfr.Timespan;
import jdk.jfr.Timestamp;

public class Course {
    private Long id;
    @Size(min=5, max = 100, message = "do dai khong dung dinh dang")
    @NotBlank(message = "khong duoc de trong")
    private String courseName;
    @Min(value = 1, message ="khong duoc be hon 1")
    private Integer duration;
    @NotBlank(message = "khong duoc de trong")
    private String instructor;
    private String thumbnail;

    public Course() {
    }

    public Course(Long id, String courseName, Integer duration, String instructor, String thumbnail) {
        this.id = id;
        this.courseName = courseName;
        this.duration = duration;
        this.instructor = instructor;
        this.thumbnail = thumbnail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

}
