package model;

public class Student {

	
	private int id;
    private String name;
    private String course;
    private double fees;

    public Student() {}

    public Student(String name, String course, double fees) {
        this.name = name;
        this.course = course;
        this.fees = fees;
    }

    public Student(int id, String name, String course, double fees) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.fees = fees;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getFees() { return fees; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setFees(double fees) { this.fees = fees; }
}
