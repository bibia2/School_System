
// Abstract superclass Person
public abstract class Person {
	private static int idCounter = 1; // Static variable for unique IDs
	public String name;
	public String phoneNumber;
	public int id;
	public String type;

	// Constructor
	public Person(String name, String phoneNumber, String type) {
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.id = idCounter++;
		this.type = type;
	}

	// Accessor methods (inherited by all subclasses)
	public String getName() {
		return name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public int getId() {
		return id;
	}

	public String getType() {
		return type;
	}

	// Abstract methods 
	public abstract boolean hasAccessToLibrary();
	public abstract boolean hasAccessToResearchLab();
}



