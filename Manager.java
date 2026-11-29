public class Manager extends Employee {

    public Manager(int employeeId, String employeeName,
                   double salary, Department department) {

        super(employeeId, employeeName, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }
}