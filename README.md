# DCIT 201 Assignment 1 — OOP in Java

- **Name:** Philemon Agyei
- **Student ID:** 22485881
- **Repository:** https://github.com/agyeiphilemon574-boop/dcit201-assignment1-java-22485881

## How to Run (JDK 21)

- **Q1:** `javac -d q1-encapsulation\bin q1-encapsulation\*.java && java -cp q1-encapsulation\bin WalletTest`
- **Q2:** `javac -d q2-inheritance\bin q2-inheritance\*.java && java -cp q2-inheritance\bin VehicleTest`
- **Q3:** `javac -d q3-polymorphism\bin q3-polymorphism\*.java && java -cp q3-polymorphism\bin PayrollTest`
- **Q4:** `javac -d q4-abstraction\bin q4-abstraction\*.java && java -cp q4-abstraction\bin AbstractionTest`

## Outputs

### Q1 Output
```text
Deposit 1500: true
Deposit -50: false
Withdraw wrong PIN: false
Withdraw 300: true
Transfer 400: true
Change PIN: true
Philemon Agyei (024****567): GHS 800.00
Ama Mensah (055****543): GHS 400.00d

```

### Q2 Output
```text
Reg: GR-1001-24 | Capacity: 15 | Fare (20 km): GHS 35.00
Reg: GW-2045-25 | Capacity: 4 | A/C: Yes | Fare (20 km): GHS 45.60
Reg: GT-3310-24 | Capacity: 45 | Company: STC | Fare (20 km): GHS 42.00
Reg: GN-8890-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | Fare (20 km): GHS 67.50
```

### Q3 Output
```text
[EMP001] Kojo Mensah (Salaried) - Pay: GHS 4500.00
  Kojo Mensah is on a fixed monthly salary.
[EMP002] Akua Boateng (Hourly) - Pay: GHS 6387.50
  Akua Boateng worked 175.0 hours.
[EMP003] Kwame Owusu (Commission) - Pay: GHS 3200.00
  Kwame Owusu made GHS 15000.0 in sales.
[22485881] Philemon Agyei (Intern) - Pay: GHS 1200.00
  Philemon Agyei is on a fixed stipend of GHS 1200.0.
Total Payroll: GHS 15287.50
Bonus 10%: GHS 320.00 | 15%: GHS 480.00
```

### Q4 Output
```text
Authorizing GHS 1850.00 on MTN MoMo...
Dispatching USSD confirmation for Invoice INV-2026-01 (Lab Server Hosting)
[MoMo] Paid GHS 1850.00 -> Invoice INV-2026-01 (Lab Server Hosting)
Authorizing GHS 2200.00 on MTN MoMo...
Dispatching USSD confirmation for Contractor Philemon Agyei (40.0 hrs)
[MoMo] Paid GHS 2200.00 -> Contractor Philemon Agyei (40.0 hrs)
```

## README Questions & Answers

- **Q1 (Encapsulation):** Balance changes must go through validated methods so invariants and daily limits cannot be bypassed; exposing `getPin()` leaks credentials. If `balance` were `public`, external code could set negative balances or skip limits.
- **Q2 (Inheritance):** Hierarchy is `Vehicle` -> `Taxi`, `Bus`, `VipBus`. Overriding a `final` `getRegistrationNumber()` in `Bus` fails to compile, protecting immutable registration IDs.
- **Q3 (Polymorphism):** Overloaded `calculateBonus` methods demonstrate compile-time polymorphism; `Employee[]` invoking `calculatePay()`/`getRole()` demonstrates runtime dynamic dispatch.
- **Q4 (Abstraction):** `new Notification(...)` fails to compile because abstract classes cannot be instantiated. Shared state/behavior stays in the abstract class while interfaces/implementations separate contracts.

## AI Tool Usage
Used AI assistance to structure classes, test edge cases, verify Git/CLI commands, and draft README notes; all code was compiled, tested, and verified manually.
