import java.sql.*;
import java.util.Scanner;

public class Main {

    // ---------- CRUD Methods ----------

    public static void addEmployee(Connection con, String name, String email, String dept, double salary) throws SQLException {
        String query = "INSERT INTO employees(name, email, department, salary) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, name);
        pst.setString(2, email);
        pst.setString(3, dept);
        pst.setDouble(4, salary);
        int rows = pst.executeUpdate();
        System.out.println(rows + " employee added!");
    }

    public static void viewEmployees(Connection con) throws SQLException {
        String query = "SELECT * FROM employees";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        System.out.println("ID | Name | Email | Department | Salary");
        System.out.println("---------------------------------------");
        while(rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                               rs.getString("name") + " | " +
                               rs.getString("email") + " | " +
                               rs.getString("department") + " | " +
                               rs.getDouble("salary"));
        }
    }

    public static void updateEmployee(Connection con, int id, double newSalary) throws SQLException {
        String query = "UPDATE employees SET salary = ? WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setDouble(1, newSalary);
        pst.setInt(2, id);
        int rows = pst.executeUpdate();
        System.out.println(rows + " employee updated!");
    }

    public static void deleteEmployee(Connection con, int id) throws SQLException {
        String query = "DELETE FROM employees WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, id);
        int rows = pst.executeUpdate();
        System.out.println(rows + " employee deleted!");
    }

    // ---------- Main Method ----------

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employeedb";
        String user = "root";
        String password = "Shreya@28"; // <-- Replace with your MySQL password

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful!");

            Scanner sc = new Scanner(System.in);
            int choice = 0;

            do {
                System.out.println("\n--- Employee Database Menu ---");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee Salary");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch(choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                        System.out.print("Salary: ");
                        double salary = sc.nextDouble();
                        addEmployee(con, name, email, dept, salary);
                        break;
                    case 2:
                        viewEmployees(con);
                        break;
                    case 3:
                        System.out.print("Employee ID to update: ");
                        int updateId = sc.nextInt();
                        System.out.print("New Salary: ");
                        double newSalary = sc.nextDouble();
                        updateEmployee(con, updateId, newSalary);
                        break;
                    case 4:
                        System.out.print("Employee ID to delete: ");
                        int deleteId = sc.nextInt();
                        deleteEmployee(con, deleteId);
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } while(choice != 5);

            sc.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}