public class aPrimadanBukan {
    public static void main(String[] args) {
        for (int i = 0; i <= 20; i++) {
            boolean isPrima = true;

            if (i <= 1) {
                isPrima = false; 
            } else {
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        isPrima = false; 
                        break; 
                    }
                }
            }
            
            if (isPrima) {
                System.out.println(i + " adalah Bilangan Prima");
            } else {
                System.out.println(i + " adalah Bukan Bilangan Prima");
            }
        }
    }
}