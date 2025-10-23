package Employee;

public class EmployeeMain {

	public static void main(String[] args) {
		   Employee emp1 = new Employee(1, "karthika");
	        emp1.setbasicpay(70000.0);
	        emp1.setbasicpay(60000.0, 5000.0);

	        System.out.println("Employee Information:");
	        emp1.displayEmployeeinfo();
	}

}
