void main() {
    Scanner scanner = new Scanner(System.in);
    int age = -1; // กำหนดค่าเริ่มต้นเป็น -1 เพื่อให้เข้าเงื่อนไข while ในรอบแรก

    // ลูปจะทำงานก็ต่อเมื่ออายุน้อยกว่า 0 "หรือ" (||) มากกว่า 150
    while (age < 0 || age > 150) {
        IO.print("Input Age (0-150): "); // (หรือใช้ System.out.print ถ้าไม่ได้ใช้คลาส IO)
        age = scanner.nextInt(); // <--- บรรทัดนี้สำคัญมาก! ทำหน้าที่รับค่าที่พิมพ์เข้ามาเก็บในตัวแปร age
    }

    // เมื่อพิมพ์อายุที่ถูกต้อง (เช่น 25) ลูปจะหยุด และมาทำงานบรรทัดนี้ต่อ
    IO.println("Your valid age is: " + age);
}