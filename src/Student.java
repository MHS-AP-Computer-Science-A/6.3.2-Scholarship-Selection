public class Student {

    private String name;
    private double gpa;
    private boolean leader;
    private boolean volunteer;


    // Constructs a randomized students
    public Student(String name) {
        this.name = name;
        this.gpa = ((int) (Math.random() * 201 + 200)) / 100.0;
        this.leader = (int)(Math.random() * 2) == 1;
        this.volunteer = (int)(Math.random() * 2) == 1;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean isLeader() {
        return leader;
    }

    public boolean isVolunteer() {
        return volunteer;
    }


    public String toString() {
        return "Student [name=" + name + ", gpa=" + gpa + ", leader=" + leader + ", volunteer=" + volunteer + "]";
    }
    
}