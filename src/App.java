public class App {
    public static void main(String[] args) throws Exception {
     int a = 2;
        int b = 5;
        int resultado = potencia(a, b);
        System.out.println(a + "^" + b + " = " + resultado);
    }
     public static int potencia(int a, int b) {
        if (b == 0) {
            return 1;
        } else {
            return a * potencia(a, b - 1); 
        }
    }
}
