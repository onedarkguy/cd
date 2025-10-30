class CourseFullException extends Exception {
    public CourseFullException(String message) {
        super(message);
    }
}

class IneligibleStudentException extends Exception {
    public IneligibleStudentException(String message) {
        super(message);
    }
}

class Course {
    private String courseName;
    private int maxCapacity;
    private int currentEnrollment;

    public Course(String courseName, int maxCapacity) {
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.currentEnrollment = 0;
    }

    public void enrollStudent(Student student) throws CourseFullException, IneligibleStudentException {
        if (student.getAge() < 20) {
            throw new IneligibleStudentException("Student is not eligible to enroll. Age must be 20 or above.");
        }
        if (currentEnrollment >= maxCapacity) {
            throw new CourseFullException("Course is full. Cannot enroll student in " + courseName + ".");
        }
        currentEnrollment++;
        System.out.println(student.getName() + " has been successfully enrolled in " + courseName + ".");
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCurrentEnrollment() {
        return currentEnrollment;
    }
}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class StudentCourseEnrollment_CUSTOM_EXCEPTIONS {
    public static void main(String[] args) {
        Course javaCourse = new Course("Java Programming", 2);
        Student student1 = new Student("John", 19);
        Student student2 = new Student("Alice", 21);
        Student student3 = new Student("Bob", 25);

        try {
            javaCourse.enrollStudent(student1);
            javaCourse.enrollStudent(student2);
            javaCourse.enrollStudent(student3);
        } catch (IneligibleStudentException e) {
            System.out.println(e.getMessage());
        } catch (CourseFullException e) {
            System.out.println(e.getMessage());
        }
    }
}
