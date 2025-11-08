public class App {
    public static void main(String[] args) throws Exception {
        long num = Long.parseLong(System.console().readLine("Introduzca un número entero: "));
        boolean dig0 = false;
        boolean dig1 = false;
        boolean dig2 = false;
        boolean dig3 = false;
        boolean dig4 = false;
        boolean dig5 = false;
        boolean dig6 = false;
        boolean dig7 = false;
        boolean dig8 = false;
        boolean dig9 = false;

        while (num != 0) {
            int digito = (int) (num % 10);
            switch (digito) {
                case 0 -> dig0 = true;
                case 1 -> dig1 = true;
                case 2 -> dig2 = true;
                case 3 -> dig3 = true;
                case 4 -> dig4 = true;
                case 5 -> dig5 = true;
                case 6 -> dig6 = true;
                case 7 -> dig7 = true;
                case 8 -> dig8 = true;
                case 9 -> dig9 = true;
            }
            num /= 10;
        }

        System.out.printf("Dígitos que aparecen en el número: %s%s%s%s%s%s%s%s%s%s%n",
                (dig0) ? "0 " : "", (dig1) ? "1 " : "", (dig2) ? "2 " : "", (dig3) ? "3 " : "", (dig4) ? "4 " : "",
                (dig5) ? "5 " : "",
                (dig6) ? "6 " : "",
                (dig7) ? "7 " : "", (dig8) ? "8 " : "", (dig9) ? "9 " : "");

        System.out.printf("Dígitos que no aparecen: %s%s%s%s%s%s%s%s%s%s%n",
                (!dig0) ? "0 " : "", (!dig1) ? "1 " : "", (!dig2) ? "2 " : "", (!dig3) ? "3 " : "",
                (!dig4) ? "4 " : "",
                (!dig5) ? "5 " : "",
                (!dig6) ? "6 " : "",
                (!dig7) ? "7 " : "", (!dig8) ? "8 " : "", (!dig9) ? "9 " : "");

    }
}
