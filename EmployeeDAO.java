import java.sql.*;

public class EmployeeDAO {

    DBConnection db = new DBConnection();

    // 1. Insert Department
    public void addDepartment(Department d) {

        String query = "INSERT INTO departments VALUES (?, ?)";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, d.getDepartmentId());
            ps.setString(2, d.getDepartmentName());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Department Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Get Department using ID
    public Department getDepartmentById(int id) {

        String query =
            "SELECT * FROM departments WHERE departmentId = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Department(
                        rs.getInt("departmentId"),
                        rs.getString("departmentName")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 3. Insert Employee
    public void addEmployee(Employee e) {

        String query =
            "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());

            if (e instanceof Developer) {
                ps.setString(4, "Developer");
            } else if (e instanceof Tester) {
                ps.setString(4, "Tester");
            } else if (e instanceof Manager) {
                ps.setString(4, "Manager");
            }

            ps.setInt(5, e.getDepartment().getDepartmentId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Added Successfully!");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // 4. Display Employees Department-wise
    public void displayEmployeesDepartmentWise() {

        String query =
            "SELECT e.employeeId, e.employeeName, e.salary, " +
            "e.role, d.departmentName " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.departmentId = d.departmentId " +
            "ORDER BY d.departmentName";

        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("---------------------------");
                System.out.println("Employee ID: " +
                    rs.getInt("employeeId"));

                System.out.println("Employee Name: " +
                    rs.getString("employeeName"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("Role: " +
                    rs.getString("role"));

                System.out.println("Department: " +
                    rs.getString("departmentName"));
            }

            if (!found) {
                System.out.println("No Employees Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Helper method to create the correct child object
    private Employee createEmployee(ResultSet rs)
            throws SQLException {

        Department d = new Department(
            rs.getInt("departmentId"),
            rs.getString("departmentName")
        );

        int id = rs.getInt("employeeId");
        String name = rs.getString("employeeName");
        double salary = rs.getDouble("salary");
        String role = rs.getString("role");

        if (role.equalsIgnoreCase("Developer")) {
            return new Developer(id, name, salary, d);
        } else if (role.equalsIgnoreCase("Tester")) {
            return new Tester(id, name, salary, d);
        } else if (role.equalsIgnoreCase("Manager")) {
            return new Manager(id, name, salary, d);
        }

        return null;
    }

    // 5. Search Employee using ID
    public void searchEmployee(int id) {

        String query =
            "SELECT e.*, d.departmentName " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.departmentId = d.departmentId " +
            "WHERE e.employeeId = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Employee e = createEmployee(rs);

                    if (e != null) {
                        System.out.println("Employee ID: " +
                            e.getEmployeeId());

                        System.out.println("Employee Name: " +
                            e.getEmployeeName());

                        System.out.println("Salary: " +
                            e.getSalary());

                        System.out.println("Department: " +
                            e.getDepartment().getDepartmentName());

                        System.out.println("Bonus: " +
                            e.calculateBonus());
                    }

                } else {
                    System.out.println("Employee Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. Display Employee Names with Department Names using JOIN
    public void displayEmployeeDepartments() {

        String query =
            "SELECT e.employeeName, d.departmentName " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.departmentId = d.departmentId";

        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    rs.getString("employeeName") +
                    " - " +
                    rs.getString("departmentName")
                );
            }

            if (!found) {
                System.out.println("No Records Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 7. Calculate Bonuses using Polymorphism
    public void displayBonuses() {

        String query =
            "SELECT e.*, d.departmentName " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.departmentId = d.departmentId";

        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                Employee e = createEmployee(rs);

                if (e != null) {

                    System.out.println("---------------------------");

                    System.out.println("Employee Name: " +
                        e.getEmployeeName());

                    System.out.println("Employee Role: " +
                        rs.getString("role"));

                    System.out.println("Salary: " +
                        e.getSalary());

                    System.out.println("Bonus: " +
                        e.calculateBonus());
                }
            }

            if (!found) {
                System.out.println("No Employees Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}