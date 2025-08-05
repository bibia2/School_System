Write a student class to represent students. Each student has a name, a unique ID, and a phone
number. Students can choose to add courses or drop courses. No student has access to the research labs,
but a student has access to the library if he/she is taking at least two courses.
The Student class should have the following public interface:
    1. public Student(String name, String phoneNumber): A constructor to set up student’s name and
    the phone number. Hint: Consider using a static variable to help assign a unique ID to each student
    object.
    2. public String getStudentName(): An accessor to return the student’s name.
    3. public String getStudentPhone(): An accessor to return the student’s phone number.
    4. public int getStudentId(): An accessor to return the student’s ID.
    5. public boolean addCourse(String courseName): A method to add courses. The max course load
    of each student is six courses. Any attempt to add more than six courses will fail and this method
    will return false. Return true when the course is added successfully.
    6. public boolean dropCourse(String courseName): A method to drop a course. This method will
    remove the course from the student’s course load. If there is no such course in the student’s course
    load or the student has not enrolled in any course, the method will return false.
    7. public int getCourseCount(): A method to return the number of courses that student has enrolled.
    8. public boolean hasAccessToLibrary(): A method that indicates whether the student has access to
    the library. If the number of courses enrolled is greater than one, the student will have the access to
    library.
    9. public boolean hasAccessToResearchLab(): A method that indicates whether the student has
    access to the research lab. Return false.
    Task 2: Now we would like to have an additional class Instructor to represent instructors. All instructors
have access to the library. Assume that each instructor is assigned to teach one course and this
assignment will not change. Each instructor may also have a research project, and only instructors
having a research project can access the research lab.
Since now we have two types of people (and imagine down the road we might have more), you should
implement a hierarchy of classes to represent the different types of people. The first step of this task is
to write, at the top of the class hierarchy, an abstract class called Person with methods common to
different types of people. Person has the following public interface:
1. public Person(String name, String phoneNumber, String type): A constructor to initialize the
person’s name and phone number. Consider using a static variable to assign a unique Id to each
person object.
2. public String getName(): An accessor to return the person’s name.
3. public String getPhoneNumber(): An accessor to return the person’s phone number.
4. public int getId(): An accessor to return the person’s id.
5. public String getType(): An accessor to return a string that represents the type of person.
6. public abstract boolean hasAccessToLibrary(): A method that indicates whether the person has
access to the library. This should be override by the subclass.
7. public abstract boolean hasAccessToResearchLab(): A method that indicates whether the person
has access to the research lab. This should be overridden by the subclass.
Once Person is defined, you must then rewrite the Student class (with a new class name Student2)
and define a new class Instructor, both of which inherit from Person:
• Student2 should be implemented to keep the properties and behaviors specified in Task 1 (of
course, the constructor for this class should be named Student2 instead of Student).
• The class Instructor should have the following public interface:
1. public Instructor(String name, String phoneNumber, String courseId): A constructor to
set up the instructor name, phone number and course.
2. public boolean setReserachTopic(String topic): A method to set the research topic for the
instructor. If the instructor has already had a topic, the old topic will be replaced by the given
topic.
3. public String getTopic(): return the research topic of the instructor.
4. public boolean hasAccessToLibrary(): A method that indicates whether the instructor has
access to the library. Always return true.
5. public boolean hasAccessToResearchLab(): A method that indicates whether the instructor
has access to the research lab. Return true if the research topic is set.
