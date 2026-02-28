import java.util.Scanner;

class Complex {
    double real;
    double imag;


    void setData() {
        Scanner sc = new Scanner(System.in);
        this.real = sc.nextDouble();
        this.imag = sc.nextDouble();
    }


    Complex add(Complex n1, Complex n2) {
        Complex temp = new Complex();
        temp.real = n1.real + n2.real;
        temp.imag = n1.imag + n2.imag;
        return temp;
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }
}

public 1class TestComplex {
    public static void main(String[] args) {
        Complex c1 = new Complex();
        Complex c2 = new Complex();

        System.out.println("Enter first real and imaginary number :");
        c1.setData();

        System.out.println("\nEnter second real and imaginary number :");
        c2.setData();
        Complex result = c1.add(c1, c2);

        System.out.println("Sum of Complex Numbers:");
        result.display();
    }
}