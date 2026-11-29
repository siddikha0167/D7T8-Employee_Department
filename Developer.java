public class Developer extends Employee {

    public Developer(int employeeId, String employeeName,
                     double salary, Department department) {

        super(employeeId, employeeName, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}