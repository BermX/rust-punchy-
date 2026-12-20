# Punchy Animation 1.0.0 (Fabric + Rust)

โปรเจกต์ต้นแบบสำหรับ Minecraft Java 26.3 / Fabric บน Windows x64

## สิ่งที่มีในชุดนี้
- Fabric client mod และ Mixin สำหรับเสริมท่าต่อยในโมเดลผู้เล่นมุมมองบุคคลที่สาม
- Mixin สำหรับปรับ swing progress ในการวาดแขนบุคคลที่หนึ่ง (ต้องตรวจสอบชื่อเมธอดกับ mappings ของชุดเกมที่ติดตั้ง)
- Rust `cdylib` สร้าง `punchy_core.dll` คำนวณเส้นโค้ง animation
- Java fallback หาก DLL ไม่อยู่หรือโหลดไม่ได้

> หมายเหตุความเข้ากันได้: Minecraft 26.3 เปลี่ยนระบบ rendering และชื่อคลาส/เมธอดบางส่วนตาม Fabric release notes. Mixin target เป็นจุดที่อาจต้องปรับตาม mappings จริงของ build ที่ใช้งาน. ชุดนี้เป็น source project สำหรับ build และทดสอบ ไม่ได้อ้างว่าได้ผ่านการทดสอบในเกมของเครื่องคุณแล้ว.

## เครื่องมือ
- JDK ตามที่ Minecraft 26.3 ต้องการ
- Rust stable + MSVC toolchain (Visual Studio Build Tools, C++ workload)
- Gradle 9.6
- Fabric Loader 0.19.5 หรือรุ่นที่เข้ากันได้
- Fabric Loom 1.17.0

## Build DLL
เปิด PowerShell ในโฟลเดอร์โปรเจกต์:

```powershell
cd rust-core
cargo build --release
```

ไฟล์ผลลัพธ์:
`rust-core\target\release\punchy_core.dll`

คัดลอกไป:
`%APPDATA%\.minecraft\config\punchy\punchy_core.dll`

หรือใช้สคริปต์ `build-all.ps1` ที่ root

## Build JAR
เปิด PowerShell ที่ root:

```powershell
gradle build
```

ไฟล์:
`fabric-bridge\build\libs\punchy-animation-1.0.0.jar`

นำ JAR ไปไว้ใน:
`%APPDATA%\.minecraft\mods\`

ติดตั้ง Fabric API เวอร์ชันที่รองรับ Minecraft 26.3 ด้วย

## Build ทั้งหมด
```powershell
.\build-all.ps1
```

## การทดสอบ
1. สำรองโฟลเดอร์เกม/โลกก่อน
2. Build DLL และ JAR
3. วาง DLL ใน `config\punchy`
4. วาง JAR ใน `mods`
5. เปิด Minecraft ด้วย Fabric 26.3
6. ทดลองโจมตีในโลกทดสอบและดู `logs/latest.log`

## ข้อจำกัดรุ่นต้นแบบ
- DLL เป็น optional: ถ้าโหลดไม่ได้ Java fallback จะทำงาน
- การแสดง third-person บนผู้เล่นอื่นขึ้นกับการ sync swing state ของ vanilla
- หาก Mixin แจ้ง `InvalidInjectionException` ให้ตรวจสอบ method descriptor ใน mappings ของ Minecraft 26.3 และแก้ `punchy.mixins.json` / target method ให้ตรงรุ่น
- ไม่ได้เพิ่มความเสียหายหรือ reach; เป็น visual animation mod เท่านั้น.
