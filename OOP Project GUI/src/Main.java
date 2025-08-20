//OOP project by me with GUI

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        List<Course> allCourses = loadCourseData();
        List<Student> allStudents = loadStudentData();
        ImageIcon icon = new ImageIcon("Icon.png");
        ImageIcon ogi = new ImageIcon("System wecome bar.png");
        Image scaleImage = ogi.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        ImageIcon SWB = new ImageIcon(scaleImage);


        JLabel label = new JLabel();
        label.setBounds(500, 100, 300, 300);
        label.setIcon(SWB);

        JButton gmmButton = new JButton("Go Main Menu");
        gmmButton.setFocusPainted(false);
        gmmButton.setBackground(new Color(0xF4A460));
        gmmButton.setBounds(580, 420, 120, 20);


        JFrame frame = new JFrame("Student Management System");
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setSize(500, 500);
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        String[] option = {"Save", "Don't save", "Cancel"};
        frame.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {
            }

            @Override
            public void windowClosing(WindowEvent e) {
                int choice = JOptionPane.showOptionDialog(null,
                        "Do you want save the data before closing ?",
                        null,
                        JOptionPane.DEFAULT_OPTION,
                        3,
                        null,
                        option,
                        null);
                if (choice == 0) {
                    saveData(allStudents, allCourses);
                    frame.dispose();
                } else if (choice == 1) {
                    frame.dispose();
                } else if (choice == 2 || choice == -1) {

                }
            }

            @Override
            public void windowClosed(WindowEvent e) {
            }

            @Override
            public void windowIconified(WindowEvent e) {
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
            }

            @Override
            public void windowActivated(WindowEvent e) {
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
            }
        });
        frame.getContentPane().setBackground(new Color(0xF5F5DC));
        frame.setIconImage(icon.getImage());
        frame.add(label);
        frame.add(gmmButton);

        JPanel subPanel = new JPanel();
        subPanel.setLayout(null);
        subPanel.setBounds(500, 30, 700, 500);
        subPanel.setBackground(new Color(0xF5DEB3));

        gmmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.getContentPane().removeAll();

                JButton addCourseBttn = new JButton("Add Course and Teacher");
                addCourseBttn.setFocusPainted(false);
                addCourseBttn.setBackground(new Color(0xEEE8AA));
                addCourseBttn.setForeground(Color.black);
                addCourseBttn.setBorder(new LineBorder(Color.black, 2));
                addCourseBttn.setBounds(80, 20, 180, 30);

                JButton enrollstuBttn = new JButton("Enroll Student in Course");
                enrollstuBttn.setBackground(new Color(0xEEE8AA));
                enrollstuBttn.setForeground(Color.black);
                enrollstuBttn.setBorder(new LineBorder(Color.black, 2));
                enrollstuBttn.setFocusPainted(false);
                enrollstuBttn.setBounds(70, 60, 200, 30);

                JButton showAllBttn = new JButton("Show All Courses and Enrolled Students");
                showAllBttn.setBackground(new Color(0xEEE8AA));
                showAllBttn.setForeground(Color.black);
                showAllBttn.setBorder(new LineBorder(Color.black, 2));
                showAllBttn.setFocusPainted(false);
                showAllBttn.setBounds(20, 100, 300, 30);

                JButton searchStuBttn = new JButton("Search Student by Name or ID");
                searchStuBttn.setBackground(new Color(0xEEE8AA));
                searchStuBttn.setForeground(Color.black);
                searchStuBttn.setBorder(new LineBorder(Color.black, 2));
                searchStuBttn.setFocusPainted(false);
                searchStuBttn.setBounds(50, 140, 250, 30);

                JButton exitBttn = new JButton("Exit");
                exitBttn.setBackground(new Color(0xEEE8AA));
                exitBttn.setForeground(Color.black);
                exitBttn.setBorder(new LineBorder(Color.black, 2));
                exitBttn.setFocusPainted(false);
                exitBttn.setBounds(120, 180, 100, 30);

                JLabel menuLabel = new JLabel("Main Menu");
                menuLabel.setBackground(new Color(0xF4A460));
                menuLabel.setOpaque(true);
                menuLabel.setForeground(Color.black);
                menuLabel.setVerticalAlignment(JLabel.CENTER);
                menuLabel.setHorizontalAlignment(JLabel.CENTER);
                menuLabel.setBorder(new LineBorder(Color.black, 2));
                menuLabel.setBounds(170, 170, 100, 20);

                JPanel menuPanel = new JPanel();
                menuPanel.setLayout(null);
                menuPanel.setBounds(50, 200, 350, 220);
                menuPanel.setBackground(new Color(0xF5DEB3));
                menuPanel.add(addCourseBttn);
                menuPanel.add(enrollstuBttn);
                menuPanel.add(showAllBttn);
                menuPanel.add(searchStuBttn);
                menuPanel.add(exitBttn);
                //menuPanel.add(menuLabel);
                frame.add(menuLabel);

                addCourseBttn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                        subPanel.removeAll();

                        JLabel ECN = new JLabel("Enter course name :");
                        ECN.setBounds(20, 50, 150, 20);
                        JTextField courseName = new JTextField();
                        courseName.setBorder(new LineBorder(Color.black, 2));
                        courseName.setBounds(190, 50, 150, 20);
                        JLabel ECC = new JLabel("Enter course code :");
                        ECC.setBounds(20, 80, 150, 20);
                        JTextField courseCode = new JTextField();
                        courseCode.setBorder(new LineBorder(Color.black, 2));
                        courseCode.setBounds(190, 80, 150, 20);
                        JLabel ETN = new JLabel("Enter teacher name :");
                        ETN.setBounds(20, 110, 150, 20);
                        JTextField teacherName = new JTextField();
                        teacherName.setBorder(new LineBorder(Color.black, 2));
                        teacherName.setBounds(190, 110, 150, 20);
                        JLabel ETI = new JLabel("Enter teacher ID :");
                        ETI.setBounds(20, 140, 150, 20);
                        JTextField teacherId = new JTextField();
                        teacherId.setBorder(new LineBorder(Color.black, 2));
                        teacherId.setBounds(190, 140, 150, 20);
                        JLabel ETD = new JLabel("Enter teacher department :");
                        ETD.setBounds(20, 170, 200, 20);
                        JTextField teacherDept = new JTextField();
                        teacherDept.setBorder(new LineBorder(Color.black, 2));
                        teacherDept.setBounds(190, 170, 150, 20);

                        JButton subBttn = new JButton("Submit");
                        subBttn.setBounds(130, 230, 80, 20);
                        subBttn.setBackground(new Color(0xF4A460));
                        subBttn.setFocusable(false);

                        JLabel text = new JLabel("Enter course and teacher details");
                        text.setOpaque(true);
                        text.setBackground(new Color(0xE0FFFF));
                        text.setBounds(80, 15, 200, 20);
                        text.setHorizontalAlignment(JLabel.CENTER);
                        text.setBorder(new LineBorder(Color.black, 2));

                        subPanel.setBounds(650, 170, 360, 270);

                        subPanel.add(subBttn);
                        subPanel.add(ECN);
                        subPanel.add(courseName);
                        subPanel.add(ECC);
                        subPanel.add(courseCode);
                        subPanel.add(ETN);
                        subPanel.add(teacherName);
                        subPanel.add(ETI);
                        subPanel.add(teacherId);
                        subPanel.add(ETD);
                        subPanel.add(teacherDept);
                        subPanel.add(text);

                        frame.add(subPanel);
                        frame.revalidate();
                        frame.repaint();

                        subBttn.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (courseName.getText().isEmpty() || courseCode.getText().isEmpty()
                                        || teacherName.getText().isEmpty() || teacherId.getText().isEmpty()
                                        || teacherDept.getText().isEmpty()) {

                                    JOptionPane.showMessageDialog(null,
                                            "Please fill in all fields.",
                                            null,
                                            JOptionPane.WARNING_MESSAGE);
                                    return;
                                }
                                Teacher t = new Teacher();
                                t.setTeacherDetails(teacherName.getText(), teacherId.getText(), teacherDept.getText());
                                Course c = new Course(courseName.getText(), courseCode.getText(), t);
                                allCourses.add(c);
                                courseName.setText("");
                                courseCode.setText("");
                                teacherName.setText("");
                                teacherId.setText("");
                                teacherDept.setText("");
                                JOptionPane.showMessageDialog(null,
                                        "Course and teacher added!",
                                        null,
                                        1);
                            }
                        });
                    }
                });
                enrollstuBttn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (allCourses.isEmpty()) {
                            JOptionPane.showMessageDialog(null,
                                    "No courses available. Please add a course first.",
                                    null,
                                    0);
                        } else {
                            subPanel.removeAll();

                            JLabel ESD = new JLabel("Enter student details");
                            ESD.setOpaque(true);
                            ESD.setBackground(new Color(0xF0FFF0));
                            ESD.setHorizontalAlignment(JLabel.CENTER);
                            ESD.setBounds(350, 70, 130, 20);
                            ESD.setBorder(new LineBorder(Color.black, 2));
                            JLabel ESN = new JLabel("Enter student name :");
                            ESN.setBounds(300, 100, 130, 20);
                            JTextField stuName = new JTextField();
                            stuName.setBorder(new LineBorder(Color.black, 2));
                            stuName.setBounds(430, 100, 150, 20);
                            JLabel ESI = new JLabel("Enter student ID :");
                            ESI.setBounds(300, 130, 120, 20);
                            JTextField stuID = new JTextField();
                            stuID.setBorder(new LineBorder(Color.black, 2));
                            stuID.setBounds(430, 130, 150, 20);
                            JLabel ESA = new JLabel("Enter student age :");
                            ESA.setBounds(300, 160, 130, 20);
                            JTextField stuAge = new JTextField();
                            stuAge.setBorder(new LineBorder(Color.black, 2));
                            stuAge.setBounds(430, 160, 50, 20);

                            JButton submit = new JButton("Submit");
                            submit.setHorizontalAlignment(JButton.CENTER);
                            submit.setFocusable(false);
                            submit.setBounds(230, 250, 80, 20);
                            submit.setBackground(new Color(0xF4A460));

                            List<JCheckBox> options = new ArrayList<>();

                            subPanel.setBounds(500, 170, 600, 300);

                            submit.addActionListener(new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {

                                    for (Student i : allStudents) {
                                        if (stuID.getText().equalsIgnoreCase(i.getId())) {
                                            JOptionPane.showMessageDialog(null, "ID is already used", null, 0);
                                            stuID.setText("");
                                            return;
                                        }
                                    }

                                    try {
                                        boolean check = false;
                                        for (JCheckBox i : options) {
                                            if (i.isSelected()) {
                                                check = true;
                                            }
                                        }

                                        if (!check) {
                                            JOptionPane.showMessageDialog(null,
                                                    "Please select a course.",
                                                    null,
                                                    JOptionPane.WARNING_MESSAGE);
                                            return;
                                        }

                                        if (stuName.getText().isEmpty() || stuID.getText().isEmpty() || stuAge.getText().isEmpty()) {
                                            JOptionPane.showMessageDialog(null,
                                                    "Please fill in all fields.",
                                                    null,
                                                    JOptionPane.WARNING_MESSAGE);
                                            return;
                                        }

                                        int age = Integer.parseInt(stuAge.getText());
                                        Student newStudent = new Student();
                                        newStudent.setStuDetails(stuName.getText(), stuID.getText(), age);


                                        for (int j = 0; j < options.size(); j++) {
                                            JCheckBox box = options.get(j);
                                            if (box.isSelected()) {
                                                Course c = allCourses.get(j);
                                                newStudent.addCourse(c);
                                                c.addStudent(newStudent);
                                            }
                                        }

                                        allStudents.add(newStudent);

                                        JOptionPane.showMessageDialog(null, "Student enrolled!", null, 1);

                                        stuName.setText("");
                                        stuID.setText("");
                                        stuAge.setText("");
                                        for (JCheckBox box : options) {
                                            box.setSelected(false);
                                        }

                                    } catch (NumberFormatException ex) {
                                        JOptionPane.showMessageDialog(null, "Invalid age", null, 0);
                                    }
                                }
                            });

                            JPanel optPanel = new JPanel();
                            optPanel.setBackground(new Color(0xFFE4C4));
                            optPanel.setLayout(new BoxLayout(optPanel, BoxLayout.Y_AXIS));
                            JLabel availableCoursestxt = new JLabel("Available Courses");
                            availableCoursestxt.setOpaque(true);
                            availableCoursestxt.setBackground(new Color(0xF0FFF0));
                            availableCoursestxt.setBorder(new LineBorder(Color.black, 2));
                            availableCoursestxt.setBounds(30, 70, 120, 20);
                            availableCoursestxt.setHorizontalAlignment(JLabel.CENTER);
                            subPanel.add(availableCoursestxt);
                            for (Course i : allCourses) {
                                JCheckBox option = new JCheckBox(i.getCourseName());
                                option.setBackground(new Color(0xFFE4C4));
                                optPanel.add(option);
                                options.add(option);
                                option.setFocusable(false);

                            }
                            JLabel selectCourse = new JLabel("Select course and enter student details");
                            selectCourse.setBackground(new Color(0xE0FFFF));
                            selectCourse.setOpaque(true);
                            selectCourse.setBorder(new LineBorder(Color.black, 3));
                            selectCourse.setHorizontalAlignment(JLabel.CENTER);
                            selectCourse.setBounds(160, 20, 250, 20);
                            subPanel.add(selectCourse);
                            JScrollPane scrollPane = new JScrollPane(optPanel);
                            scrollPane.setBorder(new LineBorder(Color.black, 2));
                            scrollPane.setBackground(new Color(0xFFE4C4));
                            scrollPane.setBounds(30, 100, 120, 150);
                            subPanel.add(scrollPane);
                            subPanel.add(ESD);
                            subPanel.add(ESN);
                            subPanel.add(stuName);
                            subPanel.add(ESI);
                            subPanel.add(stuID);
                            subPanel.add(ESA);
                            subPanel.add(stuAge);
                            subPanel.add(submit);
                            frame.add(subPanel);
                            frame.repaint();
                            frame.revalidate();
                        }
                    }
                });
                showAllBttn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        subPanel.removeAll();
                        if (allCourses.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No courses to show.", null, 0);
                        } else {

                            subPanel.setBounds(500, 100, 600, 500);

                            JLabel label = new JLabel("All courses details");
                            label.setOpaque(true);
                            label.setBackground(new Color(0xE0FFFF));
                            label.setBorder(new LineBorder(Color.black, 2));
                            label.setBounds(230, 10, 120, 20);

                            JTextArea textArea = new JTextArea();
                            textArea.setFont(new Font(null, Font.BOLD, 12));
                            textArea.setBounds(10, 10, 380, 380);
                            textArea.setBackground(new Color(0xFFFFE0));
                            textArea.setEditable(false);

                            for (Course i : allCourses) {
                                i.displayInfo(textArea);
                            }

                            JScrollPane scrollPane = new JScrollPane(textArea);
                            scrollPane.setBorder(new LineBorder(Color.black, 3));
                            scrollPane.setBackground(new Color(0xFFFFE0));
                            scrollPane.setBounds(100, 40, 400, 400);

                            subPanel.add(scrollPane);
                            subPanel.add(label);

                            frame.add(subPanel);
                            frame.repaint();
                            frame.revalidate();
                        }
                    }
                });
                searchStuBttn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        subPanel.removeAll();

                        if (allStudents.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No student is enrolled yet.", null, 1);
                        } else {
                            subPanel.setBounds(550, 100, 500, 500);

                            JLabel label1 = new JLabel("Enter student name or ID to search");
                            label1.setOpaque(true);
                            label1.setBackground(new Color(0xE0FFFF));
                            label1.setBorder(new LineBorder(Color.black, 3));
                            label1.setBounds(150, 30, 210, 20);

                            JTextField search = new JTextField();
                            search.setHorizontalAlignment(JTextField.CENTER);
                            search.setBounds(170, 80, 150, 20);
                            search.setBorder(new LineBorder(Color.black, 2));

                            JPanel stuInfoPanel = new JPanel();
                            stuInfoPanel.setBorder(new LineBorder(Color.black, 2));
                            stuInfoPanel.setBackground(new Color(0xFFFFE0));
                            stuInfoPanel.setBounds(100, 150, 300, 300);

                            JTextArea stuInfo = new JTextArea();
                            stuInfo.setFont(new Font(null, Font.BOLD, 12));
                            stuInfo.setBackground(new Color(0xFFFFE0));
                            stuInfo.setEditable(false);

                            JButton searchBttn = new JButton("Search");
                            searchBttn.setBounds(210, 105, 80, 20);
                            searchBttn.setBackground(new Color(0xF4A460));
                            searchBttn.setFocusable(false);


                            searchBttn.addActionListener(new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    boolean found = false;
                                    for (Student i : allStudents) {
                                        if (i.getName().equalsIgnoreCase(search.getText()) || i.getId().equalsIgnoreCase(search.getText())) {
                                            i.displayInfo(stuInfo);
                                            found = true;
                                            break;
                                        }
                                    }
                                    if (!found) {
                                        JOptionPane.showMessageDialog(null, "Student not found", null, 1);
                                    }
                                }
                            });
                            stuInfoPanel.add(stuInfo);
                            subPanel.add(label1);
                            subPanel.add(search);
                            subPanel.add(searchBttn);
                            subPanel.add(stuInfoPanel);
                            frame.add(subPanel);
                            subPanel.repaint();
                            subPanel.revalidate();
                        }
                    }
                });
                exitBttn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        subPanel.removeAll();

                        int x = JOptionPane.showConfirmDialog(null,
                                "Are sure you wnat to exit ?",
                                null,
                                JOptionPane.YES_NO_OPTION,
                                JOptionPane.QUESTION_MESSAGE
                        );
                        frame.add(subPanel);
                        frame.revalidate();
                        frame.repaint();
                        if (x == 0) {
                            saveData(allStudents, allCourses);
                            frame.dispose();
                        }
                    }
                });

                frame.add(menuPanel);
                frame.revalidate();
                frame.repaint();

            }
        });
        frame.setVisible(true);
    }

    static void saveData(List<Student> students, List<Course> courses) {
        try {
            File Sfile = new File("Student.txt");
            FileOutputStream Sfileout = new FileOutputStream(Sfile);
            ObjectOutputStream SobjOut = new ObjectOutputStream(Sfileout);
            SobjOut.writeObject(students);
            SobjOut.close();
            Sfileout.close();

            File Cfile = new File("Course.txt");
            FileOutputStream CfileOut = new FileOutputStream(Cfile);
            ObjectOutputStream CobjOut = new ObjectOutputStream(CfileOut);
            CobjOut.writeObject(courses);
            CobjOut.close();
            CfileOut.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static List<Student> loadStudentData() {
        List<Student> allstudents = new ArrayList<>();
        File Sfile = new File("Student.txt");
        if (!Sfile.exists()) {
            return allstudents;
        }
        try {
            FileInputStream SfileIn = new FileInputStream(Sfile);
            ObjectInputStream SobjIn = new ObjectInputStream(SfileIn);
            allstudents = (List<Student>) SobjIn.readObject();
        } catch (Exception e) {
            System.out.println(e);
        }
        return allstudents;
    }

    static List<Course> loadCourseData() {
        List<Course> allCourses = new ArrayList<>();
        File Cfile = new File("Course.txt");
        if (!Cfile.exists()) {
            return allCourses;
        }
        try {
            FileInputStream CfileIn = new FileInputStream(Cfile);
            ObjectInputStream CobjIn = new ObjectInputStream(CfileIn);
            allCourses = (List<Course>) CobjIn.readObject();
        } catch (Exception e) {
            System.out.println(e);
        }
        return allCourses;
    }
}
