import java.util.*;
public class Student {

		//variables
		public String name;
	    public String phoneNumber;
	    public int studentId;
	    
	    // Private variables for ID and number of courses
	    private static int idCounter = 1; // To generate unique IDs
	    private ArrayList<String> courses; // List to store enrolled courses

	    // Constructor
	    public Student(String name, String phoneNumber) {
	        this.name = name;
	        this.phoneNumber = phoneNumber;
	        this.studentId = idCounter++; // Assign a unique ID and increment counter
	        this.courses = new ArrayList<>(); // Initialize course list
	    }

	    // Accessor methods
	    public String getStudentName() {
	        return name;
	    }

	    public String getStudentPhone() {
	        return phoneNumber;
	    }

	    public int getStudentId() {
	        return studentId;
	    }

	    // Method to add a course
	    public boolean addCourse(String courseName) {
	        if (courses.size() < 6) { 
	            courses.add(courseName);
	            return true;
	        } else {
	            return false; 
	        }
	    }

	    // Method to drop a course
	    public boolean dropCourse(String courseName) {
	        return courses.remove(courseName); 
	    }

	    // Get the number of enrolled courses
	    public int getCourseCount() {
	        return courses.size();
	    }

	    // Check if student has access to the library (if enrolled in at least 2 courses)
	    public boolean hasAccessToLibrary() {
	        return courses.size() > 1;
	    }

	    // Students do NOT have access to the research lab (always return false)
	    public boolean hasAccessToResearchLab() {
	        return false;
	    }

	}


