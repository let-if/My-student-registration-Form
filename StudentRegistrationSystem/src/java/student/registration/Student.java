package student.registration;

public class Student {
    private int id;
    private String name;
    private String email;
    private int year;

    // This constructor helps create a student object from database data
    public Student(int id, String name, String email, int year) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.year = year;
    }

    // Getters are needed to display data in the HTML table [cite: 7, 11]
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getYear() { return year; }
}
