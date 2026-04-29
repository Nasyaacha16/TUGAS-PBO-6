public class dAnakAyam {
    public static void main(String[] args) {
        int i = 10; // Inisialisasi mulai dari 10 [cite: 12]

        for (int n = 1; n<=2; n++){
        System.out.println("Tek kotek, kotek kotek");
        System.out.println("Anak ayam turun berkotek");
        }
        
        System.out.println();
        
        do {
            if (i > 1) {
                System.out.println("Anak ayam turunlah " + i);
                System.out.println("Mati satu tinggallah " + (i - 1));
            } else {
                System.out.println("Anak ayam turunlah 1"
                        + "\nMati satu tinggallah induknya");
            }
            
            i--;    
            System.out.println();
        } while (i > 0); 
    }
}