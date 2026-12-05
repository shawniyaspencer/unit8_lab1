public class Task3Test {
    public static int sumRange(int start, int end) {
        int sum = 0;

        for (int i = start; i <= end; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args ){
        System.out.println("Test the program using the JUnit tests");
    }
}

