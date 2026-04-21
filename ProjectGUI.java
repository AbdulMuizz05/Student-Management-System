import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectGUI {

    private RecordList<Student> studentList = new RecordList<>();   // student list

    public ProjectGUI() {

        JFrame f = new JFrame("Student Result System");  // main window
        f.setSize(400, 350);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 6 buttons
        JButton addStudentBtn = new JButton("Add Student");
        JButton addCourseBtn = new JButton("Add Course");
        JButton searchBtn = new JButton("Search Student");
        JButton showAllBtn = new JButton("Show All");
        JButton saveLoadBtn = new JButton("Save/Load");
        JButton analyticsBtn = new JButton("Analytics");  // EXTRA FEATURE BUTTON
        JButton deleteByIdBtn = new JButton("Delete by ID");// Extra feature

        // positions
        addStudentBtn.setBounds(50, 30, 300, 30);
        addCourseBtn.setBounds(50, 70, 300, 30);
        searchBtn.setBounds(50, 110, 300, 30);
        showAllBtn.setBounds(50, 150, 300, 30);
        saveLoadBtn.setBounds(50, 190, 300, 30);
        analyticsBtn.setBounds(50, 230, 300, 30);
        deleteByIdBtn.setBounds(50, 270, 300, 30);

        //Buttons added to frame
        f.add(addStudentBtn);
        f.add(addCourseBtn);
        f.add(searchBtn);
        f.add(showAllBtn);
        f.add(saveLoadBtn);
        f.add(analyticsBtn);
        f.add(deleteByIdBtn);

        // Deleting Student Button
        deleteByIdBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                deleteStudentById();
            }
        });

        // 1. ADD STUDENT BUTTON
        addStudentBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String idStr = JOptionPane.showInputDialog("Student ID:");
                    if (idStr == null) return;
                    int id = Integer.parseInt(idStr);

                    if (id < 0) {
                        JOptionPane.showMessageDialog(null,
                                "Student ID cannot be negative.");
                        return;
                    }

                    String name = JOptionPane.showInputDialog("Student Name:");
                    if (name == null) return;

                    String program = JOptionPane.showInputDialog(
                            "Program (Science/Arts/Engineering):");
                    if (program == null) return;

                    Transcript t = new Transcript("T" + id);

                    Student s;
                    if (program.equalsIgnoreCase("Science")) {
                        s = new ScienceStudent(id, name, program, t);
                    } else if (program.equalsIgnoreCase("Arts")) {
                        s = new ArtsStudent(id, name, program, t);
                    } else if (program.equalsIgnoreCase("Engineering")) {
                        s = new EngineeringStudent(id, name, program, t);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Invalid program entered.");
                        return;
                    }

                    if (studentList.searchById(id) != null) {
                        JOptionPane.showMessageDialog(null,
                                "Student with this ID already exists.");
                        return;
                    }

                    studentList.add(s);
                    JOptionPane.showMessageDialog(null, "Student added.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error adding student.");
                }
            }
        });

        // 2. ADD COURSE BUTTON
        addCourseBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String idStr = JOptionPane.showInputDialog("Student ID:");
                    if (idStr == null) return;
                    int id = Integer.parseInt(idStr);

                    Student st = studentList.searchById(id);
                    if (st == null) {
                        JOptionPane.showMessageDialog(null, "Student not found.");
                        return;
                    }

                    String title = JOptionPane.showInputDialog("Course Title:");
                    if (title == null) return;

                    String code = JOptionPane.showInputDialog("Course Code:");
                    if (code == null) return;

                    String chStr = JOptionPane.showInputDialog("Credit Hours:");
                    if (chStr == null) return;
                    int ch = Integer.parseInt(chStr);

                    if (ch <= 0) {
                        JOptionPane.showMessageDialog(null,
                                "Credit hours must be positive.");
                        return;
                    }

                    String marksStr = JOptionPane.showInputDialog("Marks:");
                    if (marksStr == null) return;
                    double marks = Double.parseDouble(marksStr);

                    if (marks < 0 || marks > 100) {
                        JOptionPane.showMessageDialog(null,
                                "Marks must be between 0 and 100.");
                        return;
                    }

                    CourseInstructor ci =
                            new CourseInstructor("Default", "Default");
                    Course c = new Course(title, code, ch, ci);

                    st.addCourse(c, marks);

                    JOptionPane.showMessageDialog(null, "Course added.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error adding course.");
                }
            }
        });

        // 3. SEARCH BUTTON
        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String idStr = JOptionPane.showInputDialog(
                            "Student ID to search:");
                    if (idStr == null) return;
                    int id = Integer.parseInt(idStr);

                    Student s = studentList.searchById(id);
                    if (s == null) {
                        JOptionPane.showMessageDialog(null,
                                "Student not found.");
                        return;
                    }

                    String msg = "Name: " + s.getName() + "\n" +
                                 "ID: " + s.getId() + "\n" +
                                 "Program: " + s.getProgram() + "\n" +
                                 "GPA: " + s.calculateGPA() + "\n" +
                                 "Grade: " + s.calculateGrade();

                    JOptionPane.showMessageDialog(null, msg);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid ID.");
                }
            }
        });

        // 4. SHOW ALL BUTTON
        showAllBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ArrayList<Student> list = studentList.getAll();
                if (list.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No students.");
                    return;
                }

                StringBuilder msg = new StringBuilder();
                msg.append("ID   Name          Program\n");
                msg.append("-------------------------\n");

                for (Student s : list) {
                    msg.append(String.format("%-4d %-12s %s\n",
                            s.getId(),
                            s.getName(),
                            s.getProgram()));
                }

                JTextArea area = new JTextArea(msg.toString());
                area.setEditable(false);
                JOptionPane.showMessageDialog(null,
                        new JScrollPane(area));
            }
        });

        // 5. SAVE / LOAD BUTTON
        saveLoadBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String[] options = {"Save", "Load", "Cancel"};
                int choice = JOptionPane.showOptionDialog(null,
                        "Save or Load data?",
                        "File Options",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        options[0]);

                DataStore<Student> store = new DataStore<>();

                if (choice == 0) {
                    store.saveToFile("students.dat",
                            studentList.getAll());
                    JOptionPane.showMessageDialog(null,
                            "Saved to file.");
                } else if (choice == 1) {
                    List<Student> loaded =
                            store.loadFromFile("students.dat");
                    studentList = new RecordList<>();
                    for (Student s : loaded) {
                        studentList.add(s);
                    }
                    JOptionPane.showMessageDialog(null,
                            "Loaded from file.");
                }
            }
        });

        // 6. ANALYTICS BUTTON (FIXED)
        analyticsBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ArrayList<Student> list = studentList.getAll();
                if (list.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "No students to analyze.");
                    return;
                }

                double[] stats =
                        PerformanceAnalyzer.getClassStats(list);
                List<Student> top3 =
                        PerformanceAnalyzer.getTopPerformers(list, 3);

                StringBuilder msg = new StringBuilder();
                msg.append("CLASS ANALYTICS\n\n");
                msg.append("Total Students: ")
                   .append((int) stats[2]).append("\n");
                msg.append("Average GPA: ")
                   .append(String.format("%.2f", stats[0])).append("\n");
                msg.append("Pass %: ")
                   .append(String.format("%.1f", stats[1])).append("%\n");

                msg.append("\nTOP 3 STUDENTS\n");
                int rank = 1;
                for (Student s : top3) {
                    msg.append(rank).append(". ")
                       .append(s.getName())
                       .append("  GPA: ")
                       .append(String.format("%.2f",
                               s.calculateGPA()))
                       .append("\n");
                    rank++;
                }

                JOptionPane.showMessageDialog(null,
                        msg.toString());
            }
        });

        f.setVisible(true);
    }
    
    // Delete student by Id (Extra feature)
    public void deleteStudentById() {
    try {
        String idStr = JOptionPane.showInputDialog("Enter Student ID to delete:");
        if (idStr == null) return;

        int id = Integer.parseInt(idStr);
        boolean deleted = studentList.delete(id);

        if (deleted) {
            JOptionPane.showMessageDialog(null, "Student with ID " + id + " deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Student not found.");
        }
    } 
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Invalid ID entered.");
    }
}


    public static void main(String[] args) 
    {
        new ProjectGUI();
    }
}
