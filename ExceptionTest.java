import java.lang.*;

class ExceptionTest {
    public static void main(String args[]) {

        int num[] = {10, 0, 12, 18};

        try {
            int r = num[0] / num[1];

            System.out.println("The value of Division is " + r);

            System.out.println("One array element is " + num[10]);
        }

        catch (ArithmeticException e) {
            System.out.println("Divided by Zero");
            System.out.println("We are in Arithmetic Block");
        }

        catch (ArrayIndexOutOfBoundsException e1) {
            System.out.println("Crossing the array limit");
            System.out.println("We are in Array Block");
        }
    }
}