public class Main {
    public static void main(String[] args) {
        System.out.println("🔥 UNPRI REGISTRATION SYSTEM v2.0 🔥");
        System.out.println("═".repeat(50));
        
        StudentRegistration sistem = new StudentRegistration();
        
        // TEST 1: DATA NORMAL
        System.out.println("📝 TEST 1: DATA NORMAL");
        testRegister(sistem, "Nicolia", 20, 1);
        
        // TEST 2: NAMA KOSONG
        System.out.println("\n🚨 TEST 2: NAMA KOSONG");
        testRegister(sistem, "", 19, 2);
        
        // TEST 3: UMUR < 16
        System.out.println("\n🚨 TEST 3: UMUR TERLALU MUDA");
        testRegister(sistem, "Riftama", 15, 3);
    }
    
    // Helper method untuk setiap test
    private static void testRegister(StudentRegistration sistem, String nama, int umur, int testNum) {
        try {
            sistem.register(nama, umur);
        } catch (InvalidNameException e) {
            System.out.printf("💥 Test %d: %s%n", testNum, e.getMessage());
            System.out.println("💡 Solusi: Masukkan nama yang valid!");
        } catch (InvalidAgeException e) {
            System.out.printf("💥 Test %d: %s%n", testNum, e.getMessage());
            System.out.println("💡 Solusi: Umur 16-30 tahun sahaja!");
        }
    }
}