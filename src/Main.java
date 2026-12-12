public class Main {

    /** Returns the student with the highest GPA  */
    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /** Sums credits of all students. */
    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }


    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        // Part 1: create students
        Student[] students = {
                new Student("Aigerim Sadykova", 1001, "Software Engineering"),
                new Student("Dana Nurlan", 1002, "Cybersecurity"),
                new Student("Timur Alibek", 1003, "Data Science"),
                new Student("Aruzhan Bekova", 1004, "Software Engineering"),
                new Student("Ali Kassym", 1005, "IT Management")
        };

// Modify GPAs and credits
        students[0].updateGPA(3.8);
        students[0].addCredits(60);
        students[1].updateGPA(3.2);
        students[1].addCredits(45);
        students[2].updateGPA(3.6);
        students[2].addCredits(72);
        students[3].updateGPA(2.9);
        students[3].addCredits(30);
        students[4].updateGPA(3.5);
        students[4].addCredits(55);

        System.out.println("=== Students ===");
        for (Student s : students) {
            System.out.println(s);
        }

// Course with composition
        Course course = new Course("Object-Oriented Programming", "N. Amilbek", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course ===");
        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

// Error handling demo
        System.out.println("\n=== Error handling ===");
        course.addStudent(students[0], 10);
        try {
            students[0].updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }


        System.out.println("\n=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}
