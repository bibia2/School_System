import java.util.ArrayList;


	public class Student2 extends Person {
	    private ArrayList<String> courses;

	    // Constructor
	    public Student2(String name, String phoneNumber) {
	        super(name, phoneNumber, "Student"); 
	        this.courses = new ArrayList<>();
	    }

	    // Adding a course (max 6)
	    public boolean addCourse(String courseName) {
	        if (courses.size() < 6) {
	            courses.add(courseName);
	            return true;
	        }
	        return false;
	    }

	    // Dropping a course
	    public boolean dropCourse(String courseName) {
	        return courses.remove(courseName);
	    }

	    // Get total course count
	    public int getCourseCount() {
	        return courses.size();
	    }

	    // Student has library access if they are enrolled in at least 2 courses
	    @Override
	    public boolean hasAccessToLibrary() {
	        return courses.size() > 1;
	    }

	    // Students never have access to the research lab
	    @Override
	    public boolean hasAccessToResearchLab() {
	        return false;
	    }
}

