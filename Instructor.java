// Instructor class (inherits from Person)
public class Instructor extends Person {

    public String courseId;
    public String researchTopic = null; // Default no topic

    // Constructor
    public Instructor(String name, String phoneNumber, String courseId) {
        super(name, phoneNumber, courseId);
        this.type = courseId;
    }

    // Set or update research topic
    public boolean setResearchTopic(String topic) {
        this.researchTopic = topic;
        return true;
    }

    // Get current research topic
    public String getTopic() {
        return researchTopic != null ? researchTopic : "No research topic assigned";
    }

    // Instructors always have library access
    @Override
    public boolean hasAccessToLibrary() {
        return true;
    }

    // Instructors have research lab access if they have a research topic
    @Override
    public boolean hasAccessToResearchLab() {
        return researchTopic != null;
    }
}

