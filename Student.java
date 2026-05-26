public class Student {
    private String id;
    private String name;
    private boolean isPresent;

    // Constructor
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.isPresent = false; // Default status
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isPresent() { return isPresent; }
    public void setPresent(boolean present) { this.isPresent = present; }
}