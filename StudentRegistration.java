import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StudentRegistration {
    
    public void register(String nama, int umur) 
            throws InvalidNameException, InvalidAgeException {
        
        // 🎨 Enhanced Validation
        if (nama == null || nama.trim().isEmpty()) {
            throw new InvalidNameException("🚫 Nama tidak boleh kosong!");
        }
        
        if (umur < 16 || umur > 30) {
            throw new InvalidAgeException("⏰ Umur harus 16-30 tahun untuk UNPRI!");
        }
        
        // 🎉 Success dengan timestamp
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        System.out.printf("🎊 Pendaftaran SUKSES! Mahasiswa: %s | Umur: %d | %s%n", 
                         nama.toUpperCase(), umur, timestamp);
        System.out.println("═".repeat(50));
    }
}