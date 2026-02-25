import java.util.Scanner;

class Course {
    private String courseId;
    private String courseName;
    private double courseFees;
    private int duration;

    public Course(String courseId, String courseName, double courseFees, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFees = courseFees;
        this.duration = duration;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getCourseFees() {
        return courseFees;
    }

    public int getDuration() {
        return duration;
    }

    public void updateFees(double newFees) {
        if (newFees <= 0) {
            System.out.println("Invalid Fee Amount");
        } else {
            courseFees = newFees;
            System.out.printf("Fees Updated Successfully: %.1f\n", courseFees);
        }
    }

    public void displayCourseDetails() {
        System.out.println("Course Details:");
        System.out.println("Course ID: " + getCourseId());
        System.out.println("Course Name: " + getCourseName());
        System.out.printf("Course Fees: %.1f\n", getCourseFees());
        System.out.println("Duration: " + getDuration());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Course ID:");
        String id = scanner.nextLine();

        System.out.println("Enter Course Name:");
        String name = scanner.nextLine();

        System.out.println("Enter Course Fees:");
        double fees = scanner.nextDouble();

        System.out.println("Enter Course Duration:");
        int duration = scanner.nextInt();

        Course course = new Course(id, name, fees, duration);

        course.displayCourseDetails();

        System.out.println("Enter new fees to update:");
        double newFees = scanner.nextDouble();
        course.updateFees(newFees);

        course.displayCourseDetails();

        scanner.close();
    }
}