package project_package;

import java.io.*;
import java.util.*;

class studentinfo {
    String adid;
    String fullname;
    String gender;
    String dob;
    String gmail;
    String fathername;
    String phonenumber;
    String course;
    String address;
    String idproof;

    public studentinfo(String Aidid, String Fullname, String Gender, String DOB, String Gmail, String Fathername,
                       String Phonenumber, String Course, String Address, String Idproof) {
        adid = Aidid;
        fullname = Fullname;
        gender = Gender;
        dob = DOB;
        gmail = Gmail;
        fathername = Fathername;
        phonenumber = Phonenumber;
        course = Course;
        address = Address;
        idproof = Idproof;
    }

    void display() {
        System.out.println("----------------------------------");
        System.out.println("Admission Id : " + adid);
        System.out.println("Fullname: " + fullname);
        System.out.println("Gender : " + gender);
        System.out.println("Date of Birth : " + dob);
        System.out.println("Gmail : " + gmail);
        System.out.println("Fathername : " + fathername);
        System.out.println("Phone Number : " + phonenumber);
        System.out.println("Course : " + course);
        System.out.println("Address : " + address);
        System.out.println("ID Proof : " + idproof);
        System.out.println("----------------------------------");
    }

    String toTextLine() {
        return adid + "," + fullname + "," + gender + "," + dob + "," + gmail + "," + fathername + ","
                + phonenumber + "," + course + "," + address + "," + idproof;
    }
}

public class StudentManagement_system {

    static ArrayList<studentinfo> Students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String filePath = System.getProperty("user.dir") + "/StudentInformation.txt";

    // 🔐 Multiple usernames and security IDs
    static String[] usernames = {"RAHUL", "MADHAN", "SANJAY", "Nagaraju"};
    static String[] userIds = {"123456", "789101", "112233", "445566"};

    // Save data to file
    static void savetofile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));
            for (studentinfo s : Students) {
                bw.write(s.toTextLine());
                bw.newLine();
            }
            bw.close();
            System.out.println("✅ Data saved successfully at: " + filePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Load data from file
    static void loadfromfile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 10) {
                    Students.add(new studentinfo(data[0], data[1], data[2], data[3], data[4],
                            data[5], data[6], data[7], data[8], data[9]));
                }
            }
            br.close();
            System.out.println("📁 Data loaded successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("⚠️ No data file found. Starting new record...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Student
    static void addStudent() {
        System.out.println("\n-------- Add Student Details -------------------");
        sc.nextLine();
        System.out.print("Enter Admission Id : ");
        String adid = sc.nextLine();

        for (studentinfo s : Students) {
            if (s.adid.equals(adid)) {
                System.out.println("⚠️ A student with this Admission ID already exists!");
                return;
            }
        }

        System.out.print("Enter Full Name : ");
        String fullname = sc.nextLine();
        System.out.print("Enter Gender : ");
        String gender = sc.nextLine();
        System.out.print("Enter Date of Birth : ");
        String dob = sc.nextLine();
        System.out.print("Enter Gmail : ");
        String gmail = sc.nextLine();
        System.out.print("Enter Father Name : ");
        String fathername = sc.nextLine();
        System.out.print("Enter Phone Number : ");
        String phonenumber = sc.nextLine();
        System.out.print("Enter Course : ");
        String course = sc.nextLine();
        System.out.print("Enter Address : ");
        String address = sc.nextLine();
        System.out.print("Enter ID Proof (like Aadhaar no): ");
        String idproof = sc.nextLine();

        Students.add(new studentinfo(adid, fullname, gender, dob, gmail, fathername, phonenumber, course, address, idproof));
        System.out.println("✅ Student data added successfully!");
        savetofile();
    }

    // Update Student
    static void updatestudent() {
        System.out.print("Enter Student Admission Id to update: ");
        String adid = sc.next();
        sc.nextLine();

        for (studentinfo s : Students) {
            if (s.adid.equals(adid)) {
                System.out.println("---- What do you want to update? ----");
                System.out.println("1. Fullname");
                System.out.println("2. Date of Birth");
                System.out.println("3. Gmail");
                System.out.println("4. Phone Number");
                System.out.println("5. Address");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter new name: ");
                        s.fullname = sc.nextLine();
                        System.out.println("✅ Name updated successfully!");
                    }
                    case 2 -> {
                        System.out.print("Enter new Date of Birth: ");
                        s.dob = sc.nextLine();
                        System.out.println("✅ Date of Birth updated successfully!");
                    }
                    case 3 -> {
                        System.out.print("Enter new Gmail: ");
                        s.gmail = sc.nextLine();
                        System.out.println("✅ Gmail updated successfully!");
                    }
                    case 4 -> {
                        System.out.print("Enter new Phone Number: ");
                        s.phonenumber = sc.nextLine();
                        System.out.println("✅ Phone Number updated successfully!");
                    }
                    case 5 -> {
                        System.out.print("Enter new Address: ");
                        s.address = sc.nextLine();
                        System.out.println("✅ Address updated successfully!");
                    }
                    default -> System.out.println("❌ Invalid choice!");
                }
                savetofile();
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // Delete Student
    static void deletestudent() {
        System.out.print("Enter the Admission ID to delete: ");
        String id = sc.next();
        Iterator<studentinfo> it = Students.iterator();
        while (it.hasNext()) {
            studentinfo s = it.next();
            if (s.adid.equals(id)) {
                it.remove();
                System.out.println("🗑️ Student record deleted successfully!");
                savetofile();
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // Search Student
    static void searchstudent() {
        System.out.print("Enter Admission ID to search: ");
        String id = sc.next();
        for (studentinfo s : Students) {
            if (s.adid.equals(id)) {
                System.out.println("✅ Student Found:");
                s.display();
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // Display All Students
    static void displayall() {
        if (Students.isEmpty()) {
            System.out.println("⚠️ No student records found!");
        } else {
            System.out.println("\n===== All Students Information =====");
            for (studentinfo s : Students) {
                s.display();
            }
        }
    }

    // Check if login credentials are valid
    static boolean checkLogin(String username, String id) {
        for (int i = 0; i < usernames.length; i++) {
            if (usernames[i].equalsIgnoreCase(username) && userIds[i].equals(id)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("===== SECURITY LOGIN =====");
        System.out.print("Enter Security Username: ");
        String inputUser = br.readLine();
        System.out.print("Enter Security ID: ");
        String inputId = br.readLine();

        if (checkLogin(inputUser, inputId)) {
            System.out.println("\n✅ Login Successful! Welcome " + inputUser);
            loadfromfile();

            if (Students.isEmpty()) {
                Students.add(new studentinfo("446", "Madhan", "Male", "29-11-2004", "madhan566@gmail.com", "Raju", "65468941", "ECE", "Jangaon", "485926827720"));
                Students.add(new studentinfo("456", "Rahul Varimadla", "Male", "29-01-2003", "rahulvarimadla566@gmail.com", "Karunakar", "9502996651", "ECE", "Jangaon", "485926827720"));
                savetofile();
            }

            int choice;
            do {
                System.out.println("\n====== Student Management System ======");
                System.out.println("1. Add Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Search Student");
                System.out.println("5. Display All Students");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> updatestudent();
                    case 3 -> deletestudent();
                    case 4 -> searchstudent();
                    case 5 -> displayall();
                    case 6 -> System.out.println("🚪 Exiting...");
                    default -> System.out.println("❌ Invalid choice!");
                }
            } while (choice != 6);
        } else {
            System.out.println("❌ Invalid Security Username or ID!");
        }
    }
}
