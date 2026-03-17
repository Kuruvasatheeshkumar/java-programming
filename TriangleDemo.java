import java.util.Scanner;

// Write your class here
class Triangle {

    int a, b, c;

    Triangle(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Check if valid triangle
    boolean isValid() {
        return (a + b > c && a + c > b && b + c > a);
    }

    double getArea() {
        if (!isValid()) return 0.0;

        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    int getPerimeter() {
        if (!isValid()) return 0;
        return a + b + c;
    }
}

// Constrained code starts here
public class TriangleDemo {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        Triangle t1 = new Triangle(read.nextInt(), read.nextInt(), read.nextInt());

        if (!t1.isValid()) {
            System.out.println("Invalid Triangle");
        } else {
            System.out.printf("Area is: %.2f\n", t1.getArea());
            System.out.printf("Perimeter is: %d", t1.getPerimeter());
        }
    }
}