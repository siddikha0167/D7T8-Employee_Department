public class Tester extends Employee {

    public Tester(int employeeId, String employeeName,
                  double salary, Department department) {

        super(employeeId, employeeName, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.08;
    }
}