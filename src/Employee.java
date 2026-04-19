public class Employee extends User {
    private int employeeId;

    public Employee(String username, String password, String role, int employeeId) {
        super(username, password, role);
        this.employeeId = employeeId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
}
