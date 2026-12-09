# git-group-repository

โครงการ **FizzBuzz** พัฒนาด้วยภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit 5**
ส่วนหนึ่งของ Lab#3 – Configuration Management using Git วิชา CP353004 Software Engineering ปีการศึกษา 2/2569

## โจทย์
แสดงตัวเลข 1–100 โดย
- ตัวเลขที่หาร 3 ลงตัว แสดง **Fizz**
- ตัวเลขที่หาร 5 ลงตัว แสดง **Buzz**
- ตัวเลขที่หารทั้ง 3 และ 5 ลงตัว แสดง **FizzBuzz**

## สมาชิกและหน้าที่
| ชื่อ | รหัสนักศึกษา | Branch | หน้าที่ |
|---|---|---|---|
| อาณัฐ อารีย์ | 673380432-5 | `Arnat_4325` | Unit Test (JUnit) + FizzBuzz |
| วรปรัชญ์ พิมพ์อุบล | 673380426-0 | `Woraprat_4260` | Fizz + แสดงผล 1–100 |
| เนติภัทร ภูครองเพชร | 673380434-1 | `Netiphat_4341` | Buzz |

## โครงสร้าง Repository
```
├── AboutMyTeam/TeamWorkflow.md   ข้อมูลทีมและกระบวนการทำงาน
├── About_Author.md               ข้อมูลสมาชิกแต่ละคน
└── Project/                      Source code (Maven)
    ├── pom.xml
    └── src/
        ├── main/java/FizzBuzz.java
        └── test/java/FizzBuzzTest.java
```

## วิธีรัน
ต้องมี Java 21 ขึ้นไป และ Maven
```bash
cd Project
mvn test                                         # รัน Unit test ทั้งหมด (19 tests)
mvn -q compile && java -cp target/classes FizzBuzz   # แสดงผล 1–100
```