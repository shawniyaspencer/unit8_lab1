public class Test2Test {
}
    public static int sumEvenNumbers(int[] values) {
        if (values == null) {
        }
        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            if (values[i] % 2 == 0) {
                sum += values[i];
            }
        }

        return sum;
    }

void main() {
}
