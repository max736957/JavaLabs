interface NumericFunc {
    int func(int n);
}
public class BlockLambdaDemo {
    public static void main(String[] args) {
        NumericFunc findMinValue = n -> {
            int result = n;
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) {
                    result = i;
                    break;
                }
            }
            return result;
        };
        System.out.println("Найменше парне число для 5: " + findMinValue.func(5));
        System.out.println("Найменше парне число для 3: " + findMinValue.func(3));
    }
}
