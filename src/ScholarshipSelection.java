public class ScholarshipSelection {
    public static void main(String[] args) throws Exception {
        // Array of randomized students
        Student[] students = {
                new Student("Alice"),
                new Student("Ben"),
                new Student("Cara"),
                new Student("David"),
                new Student("Elena"),
                new Student("Faith"),
                new Student("Gavin"),
                new Student("Hannah"),
                new Student("Ian"),
                new Student("Julia"),
                new Student("Kevin"),
                new Student("Lily"),
                new Student("Mason"),
                new Student("Nora"),
                new Student("Owen"),
                new Student("Piper"),
                new Student("Quinn"),
                new Student("Riley"),
                new Student("Sam"),
                new Student("Tessa")
        };

        // Print all the students using an enhanced for loop
        // The Student class defines a toString method, so just println the objects
        System.out.println("ALL APPLCIANTS: ");



        // Scholarship 1 is given to all students with a GPA above 3
        // Print all the recipients using an enhanced for loop
        System.out.println("\nSCHOLARSHIP 1 WINNERS: ");



        // Scholarship 2 is given to the first 3 students who have both leadership and voluneer experience
        // Print all the recipients using an enhanced for loop
        System.out.println("\nSCHOLARSHIP 2 WINNERS: ");
        


        // Scholarship 3 is given to the student with the highest gpa who volunteers
        // Find the recipients using an enhanced for loop and print the result
        System.out.println("\nSCHOLARSHIP 3 WINNER: ");
        

    }
}
