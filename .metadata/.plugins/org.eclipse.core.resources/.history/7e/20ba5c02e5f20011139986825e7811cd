package exceptiondemo;

public class PolicyInputDemo {

    public static void main(String[] args) {

        String[] policyNumbers = {
                "INS-1001", "INS-1002"
        };

        try {

            int index = 5;

            System.out.println(policyNumbers[index]);

            int premium = 10000 / 0;

            System.out.println(premium);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid policy index."+ e.getMessage());

        } catch (ArithmeticException e) {

            System.out.println("Invalid premium calculation.");

        } catch (Exception e) {

            System.out.println("Unexpected application error.");
        }

        System.out.println("Processing completed.");
    }
}

