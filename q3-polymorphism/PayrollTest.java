// Name: Asantewaa Benedicta Addae | Student ID: 22457122 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4500),
            new HourlyEmployee("Yaw Asare", "H002", 20, 170),
            new CommissionEmployee("Efua Ansah", "C003", 2000, 15000, 0.05),
            new Intern("Kwame Nkansah", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
