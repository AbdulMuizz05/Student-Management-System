import java.util.*;
import java.io.*;

// interface here
interface ResultCalculator {
    static final double passMarks = 50.0;
    double calculateTotal();
    double calculatePercentage();
    String calculateGrade();
}

// normal class
class Transcript implements Serializable {
    private String transcriptId;
    private List<ResultEntry> results;

    public Transcript(String transcriptId) {
        this.transcriptId = transcriptId;
        results = new ArrayList<>();
    }

    public String getTranscriptId() {
        return transcriptId;
    }

    public void addResultEntry(ResultEntry r) {
        if (r != null) results.add(r);
    }

    public List<ResultEntry> getResults() {
        return results;
    }

    public double getTotalMarks() {
        double total = 0;
        for (ResultEntry r : results) total += r.getMarksObtained();
        return total;
    }

    public double getGPA() {
        if (results.size() == 0) return 0;

        double totalGPA = 0;
        double totalCredits = 0;

        for (ResultEntry r : results) {
            Course c = r.getCourse();
            double credit = c.getCreditHours();
            double gpa = convertMarksToGPA(r.getMarksObtained());
            totalGPA += gpa * credit;
            totalCredits += credit;
        }
        if (totalCredits == 0) {
            return 0;
        }
        else{
            return totalGPA / totalCredits;
        }
    }

    public  double convertMarksToGPA(double marks) {
        if (marks >= 85) return 4.0;
        else if (marks >= 75) return 3.5;
        else if (marks >= 65) return 3.0;
        else if (marks >= 55) return 2.5;
        else if (marks >= 50) return 2.0;
        else return 0.0;
    }
}

// simple class
class ResultEntry implements Serializable {
    private Course course;
    private double marksObtained;

    public ResultEntry(Course course, double marksObtained) {
        this.course = course;
       this.marksObtained = marksObtained;
    }
    public void setCourse(Course c){
        course = c;
    }
    public void setMarksObtained(double marksObtained){
        this.marksObtained = marksObtained;
    }
    public Course getCourse() {
        return course;
    }

    public double getMarksObtained() {
        return marksObtained;
    }
}

// instructor class (not sure if required but can be removed)
class CourseInstructor implements Serializable {
    private String instructorName;
    private String qualification;

    public CourseInstructor(String instructorName, String qualification) {
        this.instructorName = instructorName;
        this.qualification = qualification;
    }

    public void setInstructorName(String name){
        instructorName = name;
    }

    public void setQualification(String qualification){
        this.qualification = qualification;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public String getQualification() {
        return qualification;
    }
}

// course class
class Course implements Serializable {
    private static int totalCourses = 0;
    private String courseTitle;
    private String courseCode;
    private int creditHours;
    private CourseInstructor instructor;

    public Course(String courseTitle, String courseCode, int creditHours, CourseInstructor instructor) {
        this.courseTitle = courseTitle;
        this.courseCode = courseCode;
        this.creditHours = creditHours;
        this.instructor = instructor;
        totalCourses++;
    }

    public void setCourseTitle(String title){
        courseTitle = title;
    }

    public void setCourseCode(String code){
        courseCode = code;
    }

    public void setCreditHours(int creditHours){
        this.creditHours = creditHours;
    }

    public void setInstructor(CourseInstructor instructor){
        this.instructor = instructor;
    }

     public static int getTotalCourses() {  
        return totalCourses;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public CourseInstructor getInstructor() {
        return instructor;
    }
        //Display for cousrse
    public void displayCourseDetails() {
        System.out.println("Course: " + courseTitle + " (" + courseCode + ")");
        System.out.println("Credit Hours: " + creditHours);
        if (instructor != null) {
            System.out.println("Instructor: " + instructor.getInstructorName());
            System.out.println("Qualification: " + instructor.getQualification());
        }
    }
}

// abstract used here
// parent class
abstract class Student implements ResultCalculator, Serializable {
    protected static int totalStudents = 0;
    protected int studentId;
    protected String studentName;
    protected String program;
    protected Transcript transcript;
   

    public Student(int studentId, String studentName, String program, Transcript transcript) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.program = program;
        this.transcript = transcript;
        totalStudents++; 
    }
     
    public static int getTotalStudents() {  
        return totalStudents;
    }

    public int getId() {
        return studentId;
    }

    public String getName() {
        return studentName;
    }

    public String getProgram() {
        return program;
    }

    public void setName(String n) {
        studentName = n;
    }

    public void setProgram(String p) {
        program = p;
    }
    public void setId(int id){
        studentId = id;
    }
    public void setTranscript(Transcript t){
        transcript = t;
    }
    public Transcript getTranscript() {
        return transcript;
    }

    public double calculateTotal() {
        return transcript.getTotalMarks();
    }

    public double calculatePercentage() {
        List<ResultEntry> list = transcript.getResults();
        if (list.size() == 0) return 0;
        return (calculateTotal() / (list.size() * 100)) * 100;
    }

    public String calculateGrade() {
        double p = calculatePercentage();
        if (p >= 85) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 75) return "B+";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= ResultCalculator.passMarks) return "D";
        else return "F";
    }
        // method to add course to transcript
    public void addCourse(Course course, double marks) {
        ResultEntry entry = new ResultEntry(course, marks);
        transcript.addResultEntry(entry);
    }
    // display with both student and instructor (can be removed if we want to)
    public void display() {
    System.out.println("\n--- Student Details ---");
    System.out.println("Name: " + studentName);
    System.out.println("ID: " + studentId);
    System.out.println("Program: " + program);

    System.out.println("\n--- Results ---");

    List<ResultEntry> list = transcript.getResults();
    CourseInstructor inst = null;

    for (ResultEntry r : list) {
        Course c = r.getCourse();

        if (inst == null && c.getInstructor() != null) {
            inst = c.getInstructor();
        }

        System.out.println(c.getCourseTitle() +
                " (" + c.getCourseCode() + ")");
        System.out.println("Marks: " + r.getMarksObtained());
    }

    if (inst != null) {
        System.out.println("\n--- Instructor Details ---");
        System.out.println("Instructor: " + inst.getInstructorName());
        System.out.println("Qualification: " + inst.getQualification());
    }

    System.out.println("\nTotal Marks: " + calculateTotal());
    System.out.println("Percentage: " + calculatePercentage());
    System.out.println("Grade: " + calculateGrade());
}


    // abstract method
    // polymorphism here
    public abstract double calculateGPA();
}

class ScienceStudent extends Student {
    public ScienceStudent(int id, String name,String program,Transcript t) {
        super(id, name, program, t);
    }
    public double calculateGPA() {
        return transcript.getGPA();
    }
}

class ArtsStudent extends Student {
    public ArtsStudent(int id, String name,String program, Transcript t) {
        super(id, name,program, t);
    }
    public double calculateGPA() {
        return transcript.getGPA();
    }
}

class EngineeringStudent extends Student {
    public EngineeringStudent(int id, String name,String program, Transcript t) {
        super(id, name, program, t);
    }
    public double calculateGPA() {
        return transcript.getGPA();
    }
}

// list class just storing student obj and letting us add or delete etc
// list class just storing any obj and letting us add find or delete etc
class RecordList<T> implements Serializable {
    private ArrayList<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    // works only for Student types - others will return null
    public T searchById(int id) {
        for (T item : items) {
            if (item instanceof Student) {
                Student s = (Student) item;
                if (s.getId() == id) return item;
            }
        }
        return null;
    }

    // works only for Student types
    public boolean delete(int id) {
        for (int i = 0; i < items.size(); i++) {
            T item = items.get(i);
            if (item instanceof Student) {
                Student s = (Student) item;
                if (s.getId() == id) {
                    items.remove(i);
                    return true;
                }
            }
        }
        return false;
    }

    // required method to remove by string id
    public boolean remove(String id) {
        // works for Student types
        for (int i = 0; i < items.size(); i++) {
            T item = items.get(i);
            if (item instanceof Student) {
                Student s = (Student) item;
                if (String.valueOf(s.getId()).equals(id)) {
                    items.remove(i);
                    return true;
                }
            }
        }
        return false;
    }

    // extra feature** added also as a button 
    public boolean updateStudent(int id, String newName, String newProgram) {
        for (T item : items) {
            if (item instanceof Student) {
                Student s = (Student) item;
                if (s.getId() == id) {
                    if (newName != null && !newName.isEmpty()) {
                        s.setName(newName);       // update name
                    }
                    if (newProgram != null && !newProgram.isEmpty()) {
                        s.setProgram(newProgram); // update program
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<T> getAll() {
        return items;
    }
}
// file handling class plus added error handling in this can be removed if we want 
class DataStore<T> implements Serializable{
    public void saveToFile(String fileName, List<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(list);
        } catch (Exception e) {} // error catching here
    }

    public List<T> loadFromFile(String fileName) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<T>) in.readObject();
        } catch (Exception e) { // error catching here
            return new ArrayList<>();
        }
    }
 
    }

    // extra feature: Student  analytics
class PerformanceAnalyzer {

    public static double[] getClassStats(List<Student> students) {

        double[] stats = new double[3];

        if (students.isEmpty()) {
            stats[0] = 0.0; // avgGPA
            stats[1] = 0.0; // passPercent
            stats[2] = 0.0; // total students
            return stats;
        }

        double totalGPA = 0;
        int passCount = 0;

        for (Student s : students) {
            double gpa = s.calculateGPA();
            totalGPA += gpa;

            if (gpa >= 2.0) {
                passCount++;
            }
        }

        stats[0] = totalGPA / students.size();                 // avgGPA
        stats[1] = (passCount * 100.0) / students.size();     // passPercent
        stats[2] = students.size();                            // total students

        return stats;
    }
    
    public static List<Student> getTopPerformers(List<Student> students, int n) {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort((s1, s2) ->
            Double.compare(s2.calculateGPA(), s1.calculateGPA())
        );

        return sorted.subList(0, Math.min(n, sorted.size()));
    }
}

// Main Runner Class
public class Project {
    public static void main(String[] args) {

        ProjectMenu menu = new ProjectMenu();
        menu.displayMenu();
    }
}