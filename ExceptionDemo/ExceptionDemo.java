package ExceptionDemo;

public class ExceptionDemo {
    public static void main(String args[]) {

        try {
            int arr[] = new int[5];
            arr[3] = 90 / 10;
            String s = "welcome";// null;
            System.out.println(s.length());
            // int val = Integer.parseInt(s);
            int index = s.charAt(1);
            Object obj = "hell";
            Integer data = (Integer) obj;
            System.out.println("no errors" + " " + index + " " + data + " " + s);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("array is out of bound");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException - it has no length");

        } catch (NumberFormatException e) {
            System.out.println("NumberFormatExceptionn - conat convert string to number");

        } catch (ClassCastException e) {
            System.out.println("ClassCastException - cant type cast of the object");

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("string is out of bound");
        } catch (Exception e) {
            System.out.println("main exception");
            e.printStackTrace();

        }

        System.out.println("NOrmal execution");

        // try {
        // try {

        // int val = 90 / 0;
        // } catch (ArithmeticException e) {
        // System.out.println("dont enter denominator as zero.");
        // }
        // try {
        // int arr[] = new int[7];
        // arr[7] = 90;
        // } catch (ArrayIndexOutOfBoundsException e) {
        // System.out.println("array is out of bounce");
        // } finally {
        // System.out.println("to close connection");
        // }
        // } catch (Exception e) {
        // System.out.println("main execption....");
        // }
        // System.out.println("normal executoin");
    }
}
