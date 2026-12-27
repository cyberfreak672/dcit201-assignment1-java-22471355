// Name: Keith Annang Gogoh
// Student ID: 22471355
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 4000),
            new HourlyEmployee("Kofi Asante", "EMP002", 20, 180),
            new CommissionEmployee("Akua Boateng", "EMP003",
                    2500, 10000, 0.10),
            new Intern("Kwame Owusu", "EMP004")
        };

        System.out.println("STAFF PAYROLL SYSTEM");
        System.out.println("--------------------");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println("\nBONUS CALCULATIONS");

        System.out.printf("Default bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("\nADDITIONAL HOURLY TESTS");

        HourlyEmployee regular = new HourlyEmployee(
                "Yaw Addo", "EMP005", 20, 150);

        HourlyEmployee exact = new HourlyEmployee(
                "Abena Osei", "EMP006", 20, 160);

        System.out.printf("Pay for 150 hours: GHS %.2f%n",
                regular.calculatePay());

        System.out.printf("Pay for 160 hours: GHS %.2f%n",
                exact.calculatePay());
    }
}