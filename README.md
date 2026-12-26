# DCIT 201: Programming I - Assignment 1

**Name:** Asantewaa Benedicta Addae  
**Student ID:** 22457122  
**Repository:** https://github.com/asantewaabenny/dcit201-assignment1-java-22457122.git

Each question is in its own folder and compiles on its own. Java 16 or newer is needed.

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Valid deposit of 8000: true
Deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws more than balance: false
Ama breaks daily limit (4500): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 5678: true
Withdraw 100 with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7100.00
Kofi Boateng (020****543): GHS 300.00
```

### Answers
`balance` has no setter because it should only change through `deposit`, `withdraw` and `transfer`, which check the rules first. A `setBalance()` would let any code set any amount and skip those checks. There is no `getPin()` because the PIN is a secret: other code never needs to read it, only to supply it to be checked.

If `balance` were public, any class could write `wallet.balance = 1000000;` or make it negative. Money could appear or disappear without the PIN, the daily limit or the transaction count being involved.

## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2222-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GE-9999-25 | Capacity: 33 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Answers
Class hierarchy:
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error after trying to override `getRegistrationNumber()` in `Taxi`:
```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle reports its registration number in the same way.

## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Asare | Hourly | GHS 3500.00
C003 | Efua Ansah | Commission | GHS 2750.00
I004 | Kwame Nkansah | Intern | GHS 1200.00
Total payroll: GHS 11950.00
Default bonus for Akosua Owusu: GHS 450.00
15% bonus for Akosua Owusu: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Asare worked 170.0 hours
Efua Ansah sold GHS 15000.00
Kwame Nkansah is on a fixed amount
```

### Answers
**Compile-time polymorphism** is method overloading: the two `calculateBonus` methods in `Payroll`. The compiler chooses one from the number and types of the arguments.

**Run-time polymorphism** is method overriding: `calculatePay()` and `getRole()` in the subclasses, called from `toString()` and `totalPayroll()`.

The array type is `Employee[]`, but each element is still an object of its own class. Java chooses the overridden method from the actual object at run time (dynamic binding), not from the type of the variable, so each employee prints the correct role.

## Question 4: Abstraction

### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
Long SMS length: 184
SMS to 0241234567: Fees deadline is Friday. [GHS 0.05]
SMS to 0209876543: Reminder: the DCIT 201 lab ses... [GHS 0.10]
FAILED (SMS): invalid recipient 12345
Email to student@st.ug.edu.gh: Your results are now available... [GHS 0.00]
Push to tok_abc12345: Class starts in 10 minutes. [GHS 0.00]
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### Answers
Compiler error after trying `new Notification(...)` in `main`:
```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```
`Notification` is abstract: it has methods with no body (`getChannel`, `isValidRecipient`, `getCost`), so an object of it would be incomplete. Only its concrete subclasses can be created.

`Notification` is an abstract class because all notifications share state (recipient and message), a constructor and the `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have and others (push) do not. It needs no shared state, and a class can implement an interface while already extending another class.

## AI use statement

I used an AI tool (Claude, by Anthropic). It wrote the Java classes, the test programs and this README, including the written answers, and ran the code to produce the output shown.
