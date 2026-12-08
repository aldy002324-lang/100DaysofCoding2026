public class day98 {

    static int fibonacci(int angka) {

        if (angka == 0) {
            return 0;
        } else if (angka == 1) {
            return 1;
        } else {
            return fibonacci(angka - 1) + fibonacci(angka - 2);
        }
    }

    public static void main(String[] args) {

        int n = 10;

        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

    }
}
