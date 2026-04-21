import java.util.*;
public class ProjectMenu
{
    static Scanner sc = new Scanner(System.in);
    static RecordList<Student> studentList = new RecordList<>();
    static RecordList<Course> courseList = new RecordList<>();
    static RecordList<ResultEntry> resultList = new RecordList<>();

    static DataStore<Student> studentStore = new DataStore<>();
    static DataStore<Course> courseStore = new DataStore<>();
    static DataStore<ResultEntry> resultStore = new DataStore<>();

    public static void displayMenu()
    {
        int choice;
        do {
            System.out.println("\n===== STUDENT RESULT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course & Marks");
            System.out.println("3. View Student Result");
            System.out.println("4. Show All Students");
            System.out.println("5. Save Records");
            System.out.println("6. Load Records");
            System.out.println("7. Delete student by id");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 0:
                    System.out.println("Exiting the Program");
                    break;
                case 1:
                    addStudent();
                    break;
                case 2:
                    addCourse();
                    break;
                case 3:
                    viewStudent();
                    break;
                case 4:
                    showAll();
                    break;
                case 5:
                    saveData();
                    break;
                case 6:
                    loadData();
                    break;   
                case 7 : 
                    deleteStudent();
                    break; 
                default:
                    System.out.println("Invalid choice!!!");
                    break;
            }
        } 
        while (choice != 0);
    }
    // to add Student
    public static void addStudent(){
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Program (Science / Arts / Engineering): ");
        String program = sc.nextLine();

        Transcript t = new Transcript("T" + id);
        Student s;

        if (program.equalsIgnoreCase("Science"))
            s = new ScienceStudent(id, name, program, t);
        else if (program.equalsIgnoreCase("Arts"))
            s = new ArtsStudent(id, name, program, t);
        else
            s = new EngineeringStudent(id, name, program, t);

        studentList.add(s);
        System.out.println("Student added successfully.");
    }

    // to add course
    public static void addCourse(){
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = studentList.searchById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Course Title: ");
        String title = sc.nextLine();

        System.out.print("Course Code: ");
        String code = sc.nextLine();

        System.out.print("Credit Hours: ");
        int ch = sc.nextInt();
        sc.nextLine();

        System.out.print("Instructor Name: ");
        String inst = sc.nextLine();

        System.out.print("Instructor Qualification: ");
        String qual = sc.nextLine();

        double marks;
        do {
            System.out.print("Marks (0 - 100): ");
            marks = sc.nextDouble();
            if (marks < 0 || marks > 100)
                System.out.println("Invalid marks! Enter again.");
        } 
        while (marks < 0 || marks > 100);

        CourseInstructor ci = new CourseInstructor(inst, qual);
        Course c = new Course(title, code, ch, ci);
        ResultEntry r = new ResultEntry(c, marks);
        //courses and result saved in seperate files
        courseList.add(c);
        resultList.add(r);

        s.getTranscript().addResultEntry(r);
        System.out.println("Course & marks added.");
    }

    // to view one student
    public static void viewStudent(){
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = studentList.searchById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        s.display();
        System.out.println("GPA: " + s.calculateGPA());
    }

    public static void showAll(){
        for (Student s : studentList.getAll()) {
            System.out.println(s.getId() + " | " + s.getName() + " | " + s.getProgram());
        }
    }

    // saving all data
    public static void saveData(){
        studentStore.saveToFile("students.dat", studentList.getAll());
        courseStore.saveToFile("courses.dat", courseList.getAll());
        resultStore.saveToFile("Result.dat", resultList.getAll());
        System.out.println(" All Data saved successfully.");
    }

    // loading all data
    public static void loadData(){
        List<Student> students = studentStore.loadFromFile("students.dat");
        List<Course> courses = courseStore.loadFromFile("courses.dat");
        List<ResultEntry> results = resultStore.loadFromFile("results.dat");

        studentList = new RecordList<>();
        courseList = new RecordList<>();
        resultList = new RecordList<>();
        for (Student s : students) 
            studentList.add(s);
        for (Course c : courses) 
            courseList.add(c);
        for (ResultEntry r : results) 
            resultList.add(r);
    System.out.println("All data loaded successfully.");
    }

    // Delete Student by ID (Extra feature)
    public static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean deleted = studentList.delete(id);
        if (deleted) {
            System.out.println("Student with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

}