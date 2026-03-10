import java.util.Scanner;
import java.util.Random; // เรียกใช้คลาส Random สำหรับสุ่มตัวเลข

void main() {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    // สุ่มตัวเลขตั้งแต่ 1 ถึง 100
    // (random.nextInt(100) จะได้ 0-99 เราเลยต้องบวก 1 เข้าไปครับ)
    int targetNumber = random.nextInt(100) + 1;
    int guess = 0; // ตัวแปรเก็บค่าที่ผู้เล่นทาย
    int count = 0; // ตัวแปรสำหรับนับจำนวนครั้งที่ทาย

    System.out.println("🎮 ยินดีต้อนรับสู่เกมทายตัวเลข! (1 - 100)");

    // ลูปจะทำงานไปเรื่อยๆ ตราบใดที่ค่าที่ทาย (guess) ยังไม่ตรงกับ เลขที่สุ่มได้
    // (targetNumber)
    while (guess != targetNumber) {
        System.out.print("👉 ทายตัวเลขของคุณ: ");
        guess = scanner.nextInt(); // รับค่าตัวเลขจากคีย์บอร์ด
        count++; // เพิ่มจำนวนรอบการทายขึ้นทีละ 1

        // ตรวจสอบเงื่อนไขเพื่อบอกใบ้ผู้เล่น
        if (guess < targetNumber) {
            System.out.println("❌ น้อยไป! ลองอีกครั้ง");
        } else if (guess > targetNumber) {
            System.out.println("❌ มากไป! ลองอีกครั้ง");
        } else {
            System.out.println("🎉 ยินดีด้วย! คุณทายถูกแล้ว ตัวเลขคือ " + targetNumber);
            System.out.println("⭐ คุณใช้ความพยายามไปทั้งหมด " + count + " ครั้ง");
        }
    }
}