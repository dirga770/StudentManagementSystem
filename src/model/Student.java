package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private int year;
    private double gpa;
    private String backgroundTheme;

    public Student() {}

    public Student(int id, String name, String email, String course, int year, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.year = year;
        this.gpa = gpa;
        this.backgroundTheme = generateBackgroundTheme();
    }

    private String generateBackgroundTheme() {
        String[] themes = {"theme-blue", "theme-green", "theme-purple", "theme-orange", "theme-red"};
        return themes[Math.abs(this.name.hashCode()) % themes.length];
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { 
        this.id = id; 
        this.backgroundTheme = generateBackgroundTheme();
    }

    public String getName() { return name; }
    public void setName(String name) { 
        this.name = name; 
        this.backgroundTheme = generateBackgroundTheme();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public String getBackgroundTheme() { return backgroundTheme; }
}