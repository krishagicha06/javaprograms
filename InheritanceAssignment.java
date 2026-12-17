import java.util.Scanner;

class Staff {
    protected int code;
    protected String name;
    protected String address;

    public void readStaffDetails(Scanner sc) {
        System.out.print("Enter Staff Code: ");
        code = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Address: ");
        address = sc.nextLine();
    }

    public void displayStaffDetails() {
        System.out.println("Code: " + code);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

class Teacher extends Staff {
    private String subject;
    private String className;

    public void readTeacherDetails(Scanner sc) {
        readStaffDetails(sc);
        System.out.print("Enter Subject: ");
        subject = sc.nextLine();
        System.out.print("Enter Class: ");
        className = sc.nextLine();
    }

    public void displayTeacherDetails() {
        System.out.println("\n--- Teacher Details ---");
        displayStaffDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Class: " + className);
    }
}

class Officer extends Staff {
    private String grade;

    public void readOfficerDetails(Scanner sc) {
        readStaffDetails(sc);
        System.out.print("Enter Grade: ");
        grade = sc.nextLine();
    }

    public void displayOfficerDetails() {
        System.out.println("\n--- Officer Details ---");
        displayStaffDetails();
        System.out.println("Grade: " + grade);
    }
}

class Typist extends Staff {
    protected int speed;

    public void readTypistDetails(Scanner sc) {
        readStaffDetails(sc);
        System.out.print("Enter Typing Speed (wpm): ");
        speed = sc.nextInt();
        sc.nextLine(); // consume newline
    }

    public void displayTypistDetails() {
        displayStaffDetails();
        System.out.println("Speed: " + speed + " wpm");
    }
}

class Regular extends Typist {
    private double basicPay;

    public void readRegularDetails(Scanner sc) {
        readTypistDetails(sc);
        System.out.print("Enter Basic Pay: ");
        basicPay = sc.nextDouble();
        sc.nextLine(); // consume newline
    }

    public void displayRegularDetails() {
        System.out.println("\n--- Regular Typist Details ---");
        displayTypistDetails();
        System.out.println("Basic Pay: " + basicPay);
    }
}

class Casual extends Typist {
    private double dailyWages;

    public void readCasualDetails(Scanner sc) {
        readTypistDetails(sc);
        System.out.print("Enter Daily Wages: ");
        dailyWages = sc.nextDouble();
        sc.nextLine(); // consume newline
    }

    public void displayCasualDetails() {
        System.out.println("\n--- Casual Typist Details ---");
        displayTypistDetails();
        System.out.println("Daily Wages: " + dailyWages);
    }
}

public class InheritanceAssignment {
    public static void main(String[] args) {
System.out.println("Teesha Kriplani 2503089");
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Enter Teacher Details ===");
        Teacher t = new Teacher();
        t.readTeacherDetails(sc);

        System.out.println("\n=== Enter Officer Details ===");
        Officer o = new Officer();
        o.readOfficerDetails(sc);

        System.out.println("\n=== Enter Regular Typist Details ===");
        Regular r = new Regular();
        r.readRegularDetails(sc);

        System.out.println("\n=== Enter Casual Typist Details ===");
        Casual c = new Casual();
        c.readCasualDetails(sc);

        
        System.out.println("       DISPLAYING RECORDS        ");
        
        t.displayTeacherDetails();
        o.displayOfficerDetails();
        r.displayRegularDetails();
        c.displayCasualDetails();

        sc.close();
    }
}
