import java.util.Scanner;
import java.time.LocalDateTime;

public class InputAndIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. รับข้อมูลจากผู้ใช้งาน
        System.out.print("กรุณากรอกชื่อของคุณ: ");
        String name = scanner.nextLine();

        System.out.print("กรุณากรอกเพศ (ชาย/หญิง): ");
        String gender = scanner.nextLine();

        System.out.print("กรุณากรอกปีเกิด (ค.ศ.): ");
        int birthYear = scanner.nextInt();

        // 2. ดึงปีปัจจุบันและคำนวณอายุ (ประยุกต์จากโค้ดบนสไลด์)
        LocalDateTime now = LocalDateTime.now();
        int currentYear = now.getYear(); // ดึงมาเฉพาะปีปัจจุบัน
        int age = currentYear - birthYear;

        System.out.println("\n--- ผลการตรวจสอบ ---");
        System.out.println("ชื่อ: " + name);
        System.out.println("อายุของคุณคือ: " + age + " ปี");

        // 3. ตรวจสอบเงื่อนไขตามโจทย์
        // หมายเหตุ: ใช้ >= 18 (18 ปีบริบูรณ์ขึ้นไป) ตามหลักเกณฑ์ทั่วไป
        if (age >= 18) {
            // เช็คว่าเป็นเพศชายหรือไม่ (รองรับทั้งการพิมพ์ว่า "ชาย", "Male", หรือ "M")
            if (gender.equals("ชาย") || gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("M")) {
                System.out.println("You can vote and serve nation");
            } else {
                System.out.println("You can vote");
            }
        } else {
            // กรณีอายุไม่ถึง 18 ปี
            System.out.println("You can not vote");
        }

        // ปิด Scanner
        scanner.close();
    }
}