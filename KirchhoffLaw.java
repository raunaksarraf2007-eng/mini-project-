import java.util.Scanner;
class Circuit {
    String circuitName;
    double voltage;

    Circuit(String circuitName, double voltage) {
        this.circuitName = circuitName;
        this.voltage = voltage;
    }

    void display() {
        System.out.println("Circuit : " + circuitName);
        System.out.println("Voltage : " + voltage + " V");
    }
}
class KirchhoffCalculator extends Circuit {

    KirchhoffCalculator(String circuitName, double voltage) {
        super(circuitName, voltage);
    }
    double kcl(double i1, double i2) {
        return i1 + i2; 
    }
    double kcl(double i1, double i2, double i3) {
        return i1 + i2 + i3;
    }
    double kvl(double v1) {
        return voltage - v1;
    }
    double kvl(double v1, double v2) {
        return voltage - v1 - v2; 
    }
    double findCurrent(double resistance) {
        return voltage / resistance;
    }
    double findCurrent(double voltageDrop, double resistance) {
        return voltageDrop / resistance;
    }
    @Override
    void display() {
        super.display();
        System.out.println("Type    : Kirchhoff's Law Circuit");
    }
}

public class KirchhoffLaw {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println("   Kirchhoff's Law Calculator");
        System.out.println("   KCL & KVL - Java Mini Project");
        System.out.println("=======================================");

        System.out.print("\nEnter circuit name: ");
        String name = sc.nextLine();

        System.out.print("Enter source voltage (V): ");
        double voltage = sc.nextDouble();

        KirchhoffCalculator k = new KirchhoffCalculator(name, voltage);

        boolean running = true;

        while (running) {
            System.out.println("\n---------------------------------------");
            System.out.println("Choose what to calculate:");
            System.out.println("1. KCL - Find unknown current (2 known)");
            System.out.println("2. KCL - Find unknown current (3 known)");
            System.out.println("3. KVL - Find unknown voltage (2 resistors)");
            System.out.println("4. KVL - Find unknown voltage (3 resistors)");
            System.out.println("5. Find current using Ohm's law");
            System.out.println("6. Show circuit info");
            System.out.println("7. Exit");
            System.out.println("---------------------------------------");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n-- KCL: I_out = I1 + I2 --");
                    System.out.print("Enter I1 (A): ");
                    double i1 = sc.nextDouble();
                    System.out.print("Enter I2 (A): ");
                    double i2 = sc.nextDouble();
                    System.out.println("Unknown current = " + k.kcl(i1, i2) + " A");
                    break;

                case 2:
                    System.out.println("\n-- KCL: I_out = I1 + I2 + I3 --");
                    System.out.print("Enter I1 (A): ");
                    double a1 = sc.nextDouble();
                    System.out.print("Enter I2 (A): ");
                    double a2 = sc.nextDouble();
                    System.out.print("Enter I3 (A): ");
                    double a3 = sc.nextDouble();
                    System.out.println("Unknown current = " + k.kcl(a1, a2, a3) + " A");
                    break;

                case 3:
                    System.out.println("\n-- KVL: V2 = Vsource - V1 --");
                    System.out.print("Enter voltage drop across R1 (V): ");
                    double v1 = sc.nextDouble();
                    double v2 = k.kvl(v1);
                    if (v2 < 0)
                        System.out.println("Invalid! V1 is greater than source voltage.");
                    else
                        System.out.println("Voltage across R2 = " + v2 + " V");
                    break;

                case 4:
                    System.out.println("\n-- KVL: V3 = Vsource - V1 - V2 --");
                    System.out.print("Enter voltage drop across R1 (V): ");
                    double va = sc.nextDouble();
                    System.out.print("Enter voltage drop across R2 (V): ");
                    double vb = sc.nextDouble();
                    double vc = k.kvl(va, vb);
                    if (vc < 0)
                        System.out.println("Invalid! V1 + V2 exceeds source voltage.");
                    else
                        System.out.println("Voltage across R3 = " + vc + " V");
                    break;

                case 5:
                    System.out.println("\n-- Ohm's Law: I = V / R --");
                    System.out.print("Enter resistance (Ohms): ");
                    double r = sc.nextDouble();
                    if (r == 0)
                        System.out.println("Resistance cannot be zero!");
                    else
                        System.out.println("Current = " + k.findCurrent(r) + " A");
                    break;

                case 6:
                    System.out.println();
                    k.display();
                    break;

                case 7:
                    System.out.println("\nExiting... Thank you!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}