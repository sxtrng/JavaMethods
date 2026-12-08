public class Methods_A {
    public static void main(String[] args) {


        headerMethod();

        char c1 = 'J';
        char c2 = returnCharacter(c1);
        System.out.printf("Returning the argument: %c\n", c2);
        printCharacter(c2);

        int n1 = 100;
        int n2 = returnNumber(n1);
        System.out.printf("Printing the returned integer argument that has been assigned to an integer: %d\n", n2);

        double d1 = 50.05;
        double d2 = returnNumber(d1);
        System.out.printf("%.2f\n", d2);
        printNumber(n1);
        printNumber(n2);
        printNumber(d1);
        printNumber(d2);

        boolean truth = true;
        System.out.println(returnTruthValue(truth));

        truth = false;
        System.out.println(returnTruthValue(truth));

        footerMethod();

    }

    public static void headerMethod() {
        System.out.println("***************************************************************************************\n");
        System.out.println("\t\t\t\t\t\t\t\tWelcome to Java Methods");
        System.out.println();
    }

    public static void footerMethod() {
        System.out.println("\n\t\t\t\t\t\t\t\tSee You Another Time");
        System.out.println("\n***************************************************************************************");
    }

    public static char returnCharacter(char c) {
        return c;
    }

    public static void printCharacter(char c) {
        System.out.printf("Printing the argument: %c\n", c);
    }

    public static int returnNumber(int n) {
        return n;
    }

    public static double returnNumber(double n) {
        return n;
    }

    public static void printNumber(int n) {
        System.out.printf("Printing the argument: %d\n", n);
    }

    public static void printNumber(double n) {
        System.out.printf("Printing the argument: %f\n", n);
    }

    public static boolean returnTruthValue(boolean b) {
        return b;
    }

}