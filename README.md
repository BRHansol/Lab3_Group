# Lab3_Group: FizzBuzz Java Implementation

โปรเจกต์พัฒนาโปรแกรม **FizzBuzz** ด้วยภาษา **Java** ที่ออกแบบโครงสร้างแบบแยกส่วนกฎการทำงาน (Rule-based Design) และพัฒนาตามแนวคิด **Test-Driven Development (TDD)** ร่วมกับ **JUnit 6** จัดทำขึ้นเพื่อฝึกทักษะการจัดการเวอร์ชันซอฟต์แวร์และการทำงานร่วมกันเป็นทีมผ่าน **Git & GitHub**

* **รายวิชา:** CP353004 Software Engineering (2/2569)
* **หัวข้อปฏิบัติการ:** Lab #3 - Configuration Management using Git

---

## ขอบเขตการทำงานของระบบ

ระบบจะประมวลผลตัวเลขจำนวนเต็มตั้งแต่ `1` ถึง `100` โดยตรวจสอบลำดับความสำคัญของเงื่อนไขดังนี้:

1. **หารด้วย 3 และ 5 ลงตัว (ลำดับแรก):** แสดงผลคำว่า `"FizzBuzz"` เช่น `15, 30, 45, 90`
2. **หารด้วย 3 ลงตัว:** แสดงผลคำว่า `"Fizz"` เช่น `3, 6, 9, 99`
3. **หารด้วย 5 ลงตัว:** แสดงผลคำว่า `"Buzz"` เช่น `5, 10, 20, 100`
4. **กรณีอื่นๆ ที่ไม่เข้าเงื่อนไขข้างต้น:** แสดงค่าตัวเลขนั้นออกมาตรงๆ เช่น `1, 2, 4, 7`

---

## โครงสร้างไฟล์ภายใน Repository

```text
Lab3_Group/
├── README.md                            # คู่มือภาพรวมและการใช้งานโปรเจกต์
├── AboutMyTeam/
│   ├── Boonyapaween_5884/
│   │   └── About_Author.md              # ประวัติย่อและส่วนรับผิดชอบของบุญปวีณ
│   ├── Nuttachai_5818/
│   │   └── About_Author.md              # ประวัติย่อและส่วนรับผิดชอบของณัฏฐชัย
│   ├── Pitchaya_5965/
│   │   └── About_Author.md              # ประวัติย่อและส่วนรับผิดชอบของพิชยา
│   └── TeamWorkflow.md                  
└── Project/
    ├── .gitignore                       # ไฟล์ยกเว้นการติดตามในโฟลเดอร์โปรเจกต์
    ├── .vscode/
    │   └── settings.json                # การตั้งค่า Java Project และ Classpath ใน VS Code
    ├── lib/                             # ไฟล์ไลบรารี JUnit 6 (.jar)
    └── src/
        ├── main/
        │   ├── BuzzRule.java            # คลาสตรวจสอบเงื่อนไข Buzz
        │   ├── FizzBuzzRule.java        # คลาสตรวจสอบเงื่อนไข FizzBuzz
        │   └── FizzRule.java            # คลาสตรวจสอบเงื่อนไข Fizz
        └── test/
            ├── BuzzRuleTest.java        # ชุดทดสอบของ BuzzRule
            ├── FizzBuzzRuleTest.java    # ชุดทดสอบของ FizzBuzzRule
            └── FizzRuleTest.java        # ชุดทดสอบของ FizzRule

```

---

## สมาชิกในทีมและการแบ่งหน้าที่รับผิดชอบ

| ชื่อ-นามสกุล | รหัสนักศึกษา | GitHub | Branch | ส่วนที่รับผิดชอบ |
| --- | --- | --- | --- | --- |
| นายบุญปวีณ เรืองไพศาล | 673380588-4 | `BRHansol` | `Boonyapaween_5884` | **Fizz** (`FizzRule.java`, `FizzRuleTest.java`) |
| นายณัฏฐชัย ผลดี | 673380581-8 | `PKAcademy-Sleep` | `Nuttachai_5818` | **Buzz** (`BuzzRule.java`, `BuzzRuleTest.java`) |
<<<<<<< HEAD
| นางสาวพิชยา สิทธิพันธ์ | 673380596-5 | `pitchayasitthipan` | `Pitchaya_5965` | **FizzBuzz และ main** (`FizzBuzzRule.java`, `FizzBuzzRuleTest.java`) |
=======
| นางสาวพิชยา สิทธิพันธ์ | 673380596-5 | `pitchayasitthipan` | `Pitchaya_5965` | **FizzBuzz และ main** (`FizzBuzzRule.java`, `FizzBuzzRule.java`) |
>>>>>>> 28f785f710c94b14626981368a712b80a4872405
| **สมาชิกทุกคน** | - | - | `main` | เก็บโค้ดรวมฉบับสมบูรณ์ที่ผ่านการทดสอบแล้ว |

---

## กระบวนการพัฒนาและรวมงาน (TDD & Git Workflow)

1. **พัฒนาตามวงจร TDD บน Branch ส่วนตัว:**
สมาชิกแต่ละคนสร้าง Branch แยกของตนเอง และบันทึก Commit แยกตามลำดับขั้นเพื่อให้ตรวจสอบย้อนหลังได้ในประวัติ Git:
* **Red:** เขียน Unit Test ในโฟลเดอร์ `Project/src/test/` ก่อนเขียนโค้ดจริง (รันทดสอบแล้วไม่ผ่าน)
* **Green:** เขียนโค้ดในคลาส `Rule` ให้กระชับเพื่อทำให้ Test Case ผ่านทั้งหมด
* **Refactor:** ปรับปรุงโค้ดให้สะอาดและอ่านง่ายขึ้น โดยยังคงผลการทดสอบให้ผ่าน 100%

2. **การแก้ไข Conflict:**
<<<<<<< HEAD
หากเกิด **Merge Conflict** (เช่น ใน `About_Author.md` หรือ `FizzBuzzRule.java`) สมาชิกจะร่วมกันตรวจสอบและรวมโค้ดของทุกคนให้ครบถ้วนพร้อมรัน JUnit Test ยืนยันก่อน Commit

---
=======
หากเกิด **Merge Conflict** (เช่น ใน `About_Author.md` หรือ `FizzBuzz.java`) สมาชิกจะร่วมกันตรวจสอบและรวมโค้ดของทุกคนให้ครบถ้วนพร้อมรัน JUnit Test ยืนยันก่อน Commit ปิดงาน

>>>>>>> 28f785f710c94b14626981368a712b80a4872405
