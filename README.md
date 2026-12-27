# DCIT 201 - Programming I
## Assignment 1: Object-Oriented Programming Principles in Java

### Student Information

- University: University of Ghana
- Department: Computer Science
- Name: Keith Annang Gogoh
- Student ID: 22471355
- Academic Year: 2026/2027
- Semester: First Semester

### GitHub Repository

https://github.com/cyberfreak672/dcit201-assignment1-java-22471355

## Question 1: Encapsulation (Mobile Money Wallet)

This program demonstrates encapsulation through a mobile money
wallet system. Private fields protect the wallet information,
while public methods control deposits, withdrawals, transfers
and PIN changes.

### How to Run

From the repository root, execute:

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
cd ..
```

### Program Output

```text
MOBILE MONEY WALLET TEST
------------------------
Valid deposit: true
Negative deposit: false
Zero deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Successful transfer: true
Withdrawal larger than balance: false
Withdrawal exceeding daily limit: false
Negative withdrawal: false
Zero withdrawal: false
Transfer to same wallet: false
Transfer to null wallet: false
PIN change with wrong old PIN: false
Change to invalid PIN: false
Successful PIN change: true
Withdrawal using old PIN: false
Withdrawal using new PIN: true
Exception caught: Invalid phone number
Exception caught: Invalid PIN

WALLET INFORMATION
Owner: Ama Mensah
Phone: 0241234567
Masked phone: 024****567
Balance: 7400.0

FINAL WALLET DETAILS
Ama Mensah (024****567): GHS 7400.00
Transactions: 4
Kofi Asante (055****543): GHS 1500.00
Transactions: 1
```

### Explanation

#### Why is there no setBalance() method?

The setBalance() method is not provided because the wallet balance
should only change through controlled operations such as deposits,
withdrawals and transfers. This prevents users from bypassing
the transaction rules.

#### Why is there no getPin() method?

The getPin() method is not provided because the PIN is confidential.
Providing direct access to the PIN could expose it to unauthorized
users and compromise the security of the wallet.

#### What could go wrong if balance were public?

If the balance were public, external code could directly change
it without performing a valid transaction. This could allow
negative balances, unauthorized increases in funds and violations
of the daily withdrawal limit.

A successful transfer counts as one transaction for the sender
and one deposit transaction for the receiver.

---

## Question 2: Inheritance (Transport Fares)

This program demonstrates inheritance by using a parent Vehicle
class and subclasses representing different types of vehicles.
Each subclass inherits common properties and implements its
specific behaviour.

### How to Run

From the repository root, execute:

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
cd ..
```

### Class Hierarchy

```text
Vehicle
|
+-- Trotro
|
+-- Taxi
|
+-- IntercityBus
    |
    +-- VipBus
```

### Program Output

```text
TRANSPORT FARE SYSTEM
---------------------
Trotro
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Legon
Fare for 20 km: GHS 21.00

Taxi
Reg: GR-2345-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

IntercityBus
Reg: GR-3456-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

VipBus
Reg: GR-4567-24 | Capacity: 40 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00

ADDITIONAL TESTS
Reg: GR-5678-24 | Capacity: 4 | A/C: No
Taxi without A/C fare: GHS 40.00
Reg: GR-6789-24 | Capacity: 40 | Company: VIP | Wi-Fi: No
Company: VIP
Registration: GR-6789-24
Capacity: 40
```

### Attempt to Override a Final Method

The following method was temporarily added to Taxi.java:

```java
@Override
public String getRegistrationNumber() {
    return "Test Registration";
}
```

### Compiler Error

```text
Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

### Explanation

The error occurred because getRegistrationNumber() is declared
as a final method in the Vehicle class. Java does not allow
subclasses to override final methods.

This ensures that subclasses cannot change the implementation
of the registration number getter.

The temporary method was removed after the test, and the
program compiled successfully.

---

## Question 3: Polymorphism (Staff Payroll)

This program demonstrates polymorphism by calculating the
salaries of different employee types using a single Employee
array. Each employee calculates their pay according to their
specific role.

### How to Run

From the repository root, execute:

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
cd ..
```

### Program Output

```text
STAFF PAYROLL SYSTEM
--------------------
EMP001 | Ama Mensah | Salaried | Pay: GHS 4000.00
EMP002 | Kofi Asante | Hourly | Pay: GHS 3800.00
EMP003 | Akua Boateng | Commission | Pay: GHS 3500.00
EMP004 | Kwame Owusu | Intern | Pay: GHS 1200.00

Total payroll: GHS 12500.00

BONUS CALCULATIONS
Default bonus (10%): GHS 400.00
Custom bonus (15%): GHS 600.00

EMPLOYEE DESCRIPTIONS
Ama Mensah is paid a fixed amount.
Kofi Asante worked 180.0 hours.
Akua Boateng sold GHS 10000.0.
Kwame Owusu is paid a fixed amount.

ADDITIONAL HOURLY TESTS
Pay for 150 hours: GHS 3000.00
Pay for 160 hours: GHS 3200.00
```

### Explanation

#### Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method
overloading in the Payroll class.

The two overloaded methods are:

```java
calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
```

Both methods have the same name but different parameter lists.
The compiler determines which method to call based on the
arguments provided.

The first method calculates a default bonus of 10%, while
the second method calculates a custom percentage. A value
of 15 represents 15%.

#### Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding
in the employee subclasses.

HourlyEmployee and CommissionEmployee override calculatePay(),
while HourlyEmployee, CommissionEmployee and Intern override
getRole().

Java determines which overridden method to execute at runtime
based on the actual object.

#### Why Does Each Employee Display the Correct Role?

Although the array is declared as Employee[], it contains
objects belonging to different subclasses.

When getRole() is called, Java executes the implementation
belonging to the actual object rather than simply using the
Employee class implementation.

This behaviour is known as dynamic method dispatch.

The toString() method calls getRole() and calculatePay(),
allowing each employee to display the correct role and pay.

---

## Question 4: Abstraction (Student Notification Service)

This program demonstrates abstraction through an abstract
Notification class and a Schedulable interface.

The system handles SMS, email and push notifications without
requiring the notification service to know the internal
implementation of each notification type.

### How to Run

From the repository root, execute:

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
cd ..
```

### Program Output

```text
STUDENT NOTIFICATION SERVICE
----------------------------
SMS | To: 0241234567 | Message: Your lecture starts at 8 AM. | Cost: GHS 0.05
Email | To: student@example.com | Message: Your examination timetable is ... | Cost: GHS 0.00
Push | To: tok_12345678 | Message: You have a new faculty announc... | Cost: GHS 0.00
SMS failed: Invalid recipient 12345
Email failed: Invalid recipient student.example.com
Push failed: Invalid recipient tok_123
SMS | To: 0559876543 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10

Total cost: GHS 0.15

SCHEDULED NOTIFICATIONS
SMS to 0241234567 scheduled for 2027-01-10 08:00
Email to student@example.com scheduled for 2027-01-10 08:00
SMS to 0559876543 scheduled for 2027-01-10 08:00

ADDITIONAL SMS COST TESTS
160 characters: GHS 0.05
161 characters: GHS 0.10
```

### Attempt to Instantiate an Abstract Class

The following statement was temporarily added to the main
method in NotificationTest.java:

```java
Notification test = new Notification("0241234567", "Test message");
```

### Compiler Error

```text
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Test message");
                            ^
1 error
```

### Explanation

The error occurred because Notification is an abstract class.
An abstract class cannot be instantiated directly because it
may contain methods without implementations.

Objects must instead be created from concrete subclasses
such as SmsNotification, EmailNotification and PushNotification.

The temporary statement was removed after the test.

#### Why Is Notification an Abstract Class?

Notification is an abstract class because all notification
types share common fields and behaviour, including the recipient,
message, constructor, getters and send() method.

However, each notification type has its own implementation
of getChannel(), isValidRecipient() and getCost().

An abstract class allows common code to be reused while
requiring subclasses to implement their specific behaviour.

#### Why Is Schedulable an Interface?

Schedulable is an interface because scheduling is an additional
capability that applies only to certain notification types.

SMS and email notifications implement Schedulable, while
push notifications do not.

The interface defines the schedule() method without requiring
all notification types to support scheduling.

The notification service simulates sending and scheduling
notifications. It does not connect to an external messaging
service.

---

## Development Tools

- Java Development Kit (JDK 21)
- Visual Studio Code
- Windows PowerShell
- Git
- GitHub

## AI Usage Declaration

I used ChatGPT to assist with understanding the assignment
requirements, generating Java code, explaining object-oriented
programming concepts, designing test cases, interpreting
compiler errors and preparing this README.

I created the files, compiled and executed the programs,
performed the required compiler-error tests and committed
and pushed the work to GitHub.

AI assistance was used based on the lecturer's updated
permission regarding the use of AI tools.

## Conclusion

This assignment demonstrates the four fundamental principles
of object-oriented programming in Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction