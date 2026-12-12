
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }


    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: student is null");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: invalid index " + index
                    + " (valid range 0.." + (students.length - 1) + ")");
            return false;
        }
        students[index] = s;
        return true;
    }


    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }


    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return String.format("Course{name='%s', instructor='%s', students=%d/%d, avgGPA=%.2f}",
                courseName, instructor, count, students.length, courseAverageGPA());
    }
}
