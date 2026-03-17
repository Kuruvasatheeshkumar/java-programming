import java.util.Scanner;

class Persondetails {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        displayPersonalDetails();
        displayQualificationDetails();
    }

    static void displayPersonalDetails() {
        String name = sc.next();
        int age = sc.nextInt();
        String gender = sc.next();

        System.out.println("--- Personal Details ---");
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Gender : " + gender);
        System.out.println(); // ONLY one blank line
    }

    static void displayQualificationDetails() {
        String qualification = sc.next();
        String college = sc.next();
        int year = sc.nextInt();

        System.out.println("--- Qualification Details ---");
        System.out.println("Qualification : " + qualification);
        System.out.println("College : " + college);
        System.out.println("Year of Pass : " + year);
    }
}