
public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major must not be empty");
        }
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits must not be negative");
        }
        this.credits = credits;
    }


    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Cannot add negative credits");
        }
        this.credits += c;
    }


    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }


    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', id=%d, major='%s', gpa=%.2f, credits=%d, honors=%b}",
                name, id, major, gpa, credits, isHonors());
    }
}
