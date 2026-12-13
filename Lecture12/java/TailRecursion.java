public class TailRecursion {
    public static long tailrecFactorial(long n) {
        return helpFact(n, 1);
    }
    private static long helpFact(long i, long j) {
        if (i == 0) {
            return j;
        }
        return helpFact(i - 1, i * j);
    }
    public static void main(String[] args)  {
        System.out.println(tailrecFactorial(5));
    }
}
