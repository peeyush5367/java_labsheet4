class MathRecursion {
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        System.out.println("GCD of 54 and 24: " + gcd(54, 24));
    }
}
