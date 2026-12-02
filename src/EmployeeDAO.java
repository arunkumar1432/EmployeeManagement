import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {


    public static boolean addEmployee(Employee employee) {
        try (Connection con = DBConnection.getConnection(); PreparedStatement pp = con.prepareStatement("INSERT INTO employees (id, name, salary) VALUES (?, ?, ?)")) {


            pp.setInt(1, employee.getId());
            pp.setString(2, employee.getName());
            pp.setDouble(3, employee.getSalary());

            int res = pp.executeUpdate();

            return res > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error while adding employee", e);
        }
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();

        try (Connection con = DBConnection.getConnection(); PreparedStatement pre = con.prepareStatement("SELECT * FROM employees")) {


            ResultSet res = pre.executeQuery();

            while (res.next()) {
                Employee e = new Employee(res.getInt("id"), res.getString("name"), res.getDouble("salary"));
                employees.add(e);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error while retrieving employees", e);
        }
        return employees;
    }

    public Employee getEmployeeById(int id) {

        try (Connection con = DBConnection.getConnection(); PreparedStatement pre = con.prepareStatement("SELECT * FROM employees WHERE id = ?")) {

            pre.setInt(1, id);

            try (ResultSet res = pre.executeQuery()) {

                if (res.next()) {
                    return new Employee(
                            res.getInt("id"),
                            res.getString("name"),
                            res.getDouble("salary")
                    );
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Error while retrieving employees\", e");
        }
    }

    public boolean updateSalary(int id, double salary) {

        try (Connection con = DBConnection.getConnection(); PreparedStatement pre = con.prepareStatement("UPDATE employees SET salary = ? WHERE id = ?")) {


            pre.setDouble(1, salary);
            pre.setInt(2, id);

            int updateSalary = pre.executeUpdate();

            return updateSalary > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error while updating", e);
        }
    }

    public boolean deleteEmployee(int id) {
        try (Connection con = DBConnection.getConnection(); PreparedStatement pre = con.prepareStatement("DELETE FROM employees WHERE id = ?")) {

            pre.setInt(1, id);

            int res = pre.executeUpdate();

            return res > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error while deleting", e);
        }
    }
}
