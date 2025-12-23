public class Main {
    static double f(double x) {
        return x * x * Math.sin(x);
    }

    public static void main(String[] args) {

        double a = 0;
        double b = Math.PI;

        int n = 100000;
        double h = (b - a) / n;

        double sum = 0.5 * (f(a) + f(b));

        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            sum += f(x);
        }

        double integral = sum * h;
        System.out.println("Integral ≈ " + integral);
        //Yekta Jamshidi
    }
}
