# DCIT 201 Assignment 1- Object-Oriented Programming Principles in Java

## a). Student Information
* Full Name:VANDERPUYE PRINCESS
* Student ID:22435208

## 2. Repository Link
*https://github.com/princessvanderpuye19/dcit201-assignment1-java-22435208.git

## How you can Run Each Question
All the files have no `package` statements. Use a terminal in each question folder and run the commands below:

### Question 1: Encapsulation (`q1-encapsulation`)
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance (`q2-inheritance`)
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism (`q3-polymorphism`)
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction (`q4-abstraction`)
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## d) Program Outputs

### Question 1 Output
successfully deposited into wallet1. Current balance: 6000.0
successfully withdrawn from wallet1. Current balance: 5800.0
successfully transferred from wallet1 to wallet2. Wallet 1 Balance: 4800.0
Wallet 2 Balance after receiving transfer: 1000.0
Successfully changed PIN (6658->7772)
Error: Phone number must be exactly ten digits
Final Wallet States
Alice (024****567): GHS 4800.00
Bob (054****793): GHS 1000.00
```

###  Question 2 Output
Registration Number: GR-1234-25, Capacity:20 Route: Accra - Adenta
20 km tripFare: GHS 26.00
Registration Number: GR-3456-13, Capacity:15, Air Conditioned: Yes
20 km tripFare: GHS 69.00
Registration Number: GR-3443-17, Capacity: 10, Company: MetroTransport
20 km tripFare: GHS 50.00
Registration Number: GE-8876-22, Capacity: 30, Company: VIP, WiFi: Yes
20 km tripFare: GHS 90.00
```

### Question 3 Output
```=== Staff Details ===
Ama Mensah (STF-001): GHS 4500.00
Kwame Boateng (STF-002): GHS 4375.00
Efua Owusu (STF-003): GHS 2750.00
Kojo Ansah (STF-004): GHS 1200.00

=== Total Payroll ===
Total: GHS 12825.00

=== Bonus Check (for Efua Owusu) ===
Default (10%): GHS 275.00
Custom (15%): GHS 412.50

=== Descriptions ===
Employee is on a fixed amount.
Hourly employee worked 170.0 hours.
Commission employee.
Employee is on a fixed amount.
```

### Question 4 Output
```== Sending All Notifications ===
Sent via SMS to 0241234567: Meeting postponed till further notice.
Sent via SMS to 0559876543: Reminder: The project presentation starts promptly at 8:00 AM tomorrow in the CEO'S office. Please bring your work ID card and ensure your files are ready and up to date.
Sent via Email to vandy29@gmail.com: Your meal purchase from Bolt was succeful.
Sent via Push to tok_device987654321: Your library book is due tomorrow!
Failed to send notification: invalid recipient 241234567

Total Cost of Valid Notifications: GHS 0.15

=== Scheduling Valid Schedulable Notifications ===
[SMS] Scheduled for 2021-12-26 05:00 -> To: 0241234567
[SMS] Scheduled for 2021-12-26 05:00 -> To: 0559876543
[Email] Scheduled for 2021-12-26 05:00 -> To: vandy29@gmail.com
```

## e) "In Your README" Answers
- **Question 1 (Encapsulation):**
No setBalance(): Prevents bypassing rules (negative amounts, insufficient funds, the GHS 5,000 daily limit, and transaction counting).
No getPin(): Keeps the PIN secret so outside code cannot read or steal it.
If balance were public: Any code could set it to any value (e.g., negative or huge amounts), breaking wallet integrity and skipping limits

- **Question 2 (Inheritance):** 
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle — overridden method is final
Explanation: getRegistrationNumber() is marked final in Vehicle, so subclasses cannot change.

- **Question 3 (Polymorphism):** Storing all staff inside an `Employee[]` array allows `Payroll.totalPayroll()` to call `e.calculatePay()` on every object without checking its concrete type. At runtime, Java dynamically dispatches the overridden `calculatePay()` method belonging to each subclass.

- **Question 4 (Abstraction):** 
Compiler error (from new Notification(...)):
error: Notification is abstract; cannot be instantiated
Explanation: Notification is abstract (incomplete), so only concrete subclasses can be instantiated.

Notification is an abstract class because all channels share state (recipient, message) and concrete logic (send()). Schedulable is an interface because scheduling is an optional capability that only SmsNotification and EmailNotification implement.

## f) AI Usage Statement
I used Chrome AI assistant to clarify the assignment instructions, verify the codes I wrote and structure this `README.md` file. I used approximately 10% AI assitance while writing the code and tested all the codes myself.
