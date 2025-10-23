package Employee;

public class Employee {
    public int employeeNumber;
    public String employeeName;
    public double basicpay;

    public Employee(int employeeNumber, String employeeName) {
        this.employeeNumber = employeeNumber;
        this.employeeName = employeeName;
    }

    public void setbasicpay(double basicpay) {
        this.basicpay = basicpay;
    }

    public void setbasicpay(double basicpay, double additionalbenefits) {
        this.basicpay = basicpay + additionalbenefits;
    }

    public int getEmployeeNumber() {
        return employeeNumber;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getbasicpay() {
        return basicpay;
    }

    public void displayEmployeeinfo() {
        System.out.println("employeeNumber:" + employeeNumber);
        System.out.println("employeeName:" + employeeName);
        System.out.println("Basicpay:" + basicpay); // fixed here
    }
}

