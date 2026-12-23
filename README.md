# dcit201-assignment-java-22482896
**Name:** Frederick Asante Brenya
**Student ID:** 22482896
**Repository:** https://github.com/Frederick-Asante/dcit201-assignment-java-22482896/tree/main

## How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

```
cd q2-inheritance
javac *.java
java VehicleTest
```

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation

### Output

```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 1000: true
Transfer 500 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws 9000: false
Ama withdraws 4000 (over daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 6500.00, transactions: 3
Kofi Boateng (020****543): GHS 500.00, transactions: 1
```

### Answers

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules and count the transaction. There is no `getPin()` because the PIN is a secret: the class only needs to compare it with what the caller types.

If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN check, the daily limit and the transaction count.

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Answers

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives:

```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may replace it.

## Question 3: Polymorphism

### Output

```
S001 | Akua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 3000.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus for Akua Owusu: GHS 400.00
15% bonus for Akua Owusu: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Addo is on a fixed amount
```

### Answers

Compile-time polymorphism: the two overloaded `calculateBonus` methods. The compiler chooses one from the arguments.

Run-time polymorphism: the overrides of `calculatePay()`, `getRole()` and `toString()`. The version that runs depends on the object's actual class.

The array type `Employee[]` only limits which methods can be called. When `toString()` calls `getRole()`, Java looks at the real object (for example an `Intern`) and runs its version.

## Question 4: Abstraction

### Output

```
SMS to 0241234567: Lectures start on Monday. (cost GHS 0.05)
Email to ama@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
Push to tok_abc12345: Assignment 1 is due soon. (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder. Reminder. Reminder. ... (cost GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

### Answers

Trying `new Notification("a", "b")` in `main` gives:

```
NotificationTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

A plain notification has no channel, recipient rule or cost, so Java does not allow one to be created.

`Notification` is an abstract class because all channels share state (recipient and message) and code (the `final send()` method). `Schedulable` is an interface because it is only an ability that some channels have (SMS and email) and others do not (push).

## AI use statement
