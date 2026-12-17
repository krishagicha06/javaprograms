import java.util.Scanner;

class Staff {
    int code;
    String name, Address;
    Scanner sc = new Scanner(System.in);

    void PutData() {
        System.out.println("Enter the Code : ");
        code = sc.nextInt();
        System.out.println("Enter the name : ");
        sc.nextLine(); // Consume newline leftover
        name = sc.nextLine();
        System.out.println("Enter the Address : ");
        Address = sc.nextLine();
    }

    void display() {
        System.out.println();
        System.out.println("Code : " + code);
        System.out.println("Name : " + name);
        System.out.println("Address : " + Address);
    }
}

class Teacher extends Staff {
    String Sub, cl;

    void PutData() {
        super.PutData();
        System.out.println("Enter the Subject : ");
        Sub = sc.nextLine();
        System.out.println("Enter the Class : ");
        cl = sc.nextLine();
    }

    void display() {
        super.display();
        System.out.println("Subject : " + Sub);
        System.out.println("Class : " + cl);
    }
}

class Officer extends Staff {
    String Grade;

    void PutData() {
        super.PutData();
        System.out.println("Enter the Grade : ");
        Grade = sc.nextLine();
    }

    void display() {
        super.display();
        System.out.println("Grade : " + Grade);
    }
}

class Typist extends Staff {
    String Speed;

    void PutData() {
        super.PutData();
        System.out.println("Enter the Speed : ");
        Speed = sc.nextLine();
    }

    void display() {
        super.display();
        System.out.println("Speed : " + Speed);
    }
}

class Regular extends Typist {
    int bscp;

    void PutData() {
        super.PutData();
        System.out.println("Enter the Basic pay : ");
        bscp = sc.nextInt();
    }

    void display() {
        super.display();
        System.out.println("Basic pay : " + bscp);
    }
}

class AdHoc extends Typist {
    int basic;

    void PutData() {
        super.PutData();
        System.out.println("Enter the Basic pay : ");
        basic = sc.nextInt();
    }

    void display() {
        super.display();
        System.out.println("Basic pay : " + basic);
    }
}

public class Inherit {
    public static void main(String[] args) {
		System.out.println("NAME: TEESHA KRIPLANI");
		System.out.println("rollno. 2503089");
		System.out.println("batch: c2");

        System.out.println("TEACHER : ");
        Teacher ob1 = new Teacher();
        ob1.PutData();
        ob1.display();

        System.out.println();
        System.out.println("OFFICER : ");
        Officer ob2 = new Officer();
        ob2.PutData();
        ob2.display();

        System.out.println();
        System.out.println("REGULAR TYPIST : ");
        Regular ob3 = new Regular();
        ob3.PutData();
        ob3.display();
    }
}
