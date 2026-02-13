package university_payroll;

import java.util.Scanner;

public interface Salary {
	double calculateSalary();

}

class Employee implements Salary {

	protected int id;
	protected String name;
	protected double baseSalary;

	static int counter = 100;

	public final double fixed_bonus = 1000;

	public Employee(int id, String name, double baseSalary) {

		this.id = ++counter;
		this.name = name;
		this.baseSalary = baseSalary;
	}

	@Override
	public double calculateSalary() {

		return baseSalary + fixed_bonus;
	}

	void display() {
		System.out.println("id: " +id+ "| name: " + name + " | Salary: " + calculateSalary());
	}
}

class Professor extends Employee {
	private double reseachAllowance;

	public Professor(int id, String name, double baseSalary, double researchAllowance) {
		super(id, name, baseSalary);
		this.reseachAllowance = reseachAllowance;
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateSalary() {
		return baseSalary + reseachAllowance + fixed_bonus;

	}
}

class GuestLecturer extends Employee {

	private int lectureHours;
	private double hourlyRate;

	GuestLecturer(String name, double hourlyRate, int lectureHours) {
		super(lectureHours, name, 0); // base salary is 0 for guest
		this.hourlyRate = hourlyRate;
		this.lectureHours = lectureHours;
	}

	@Override
	public double calculateSalary() {
		return (lectureHours * hourlyRate) + fixed_bonus;
	}
}

class LabAssistant extends Employee {

	private double labAllowance;

	LabAssistant(String name, double baseSalary, double labAllowance) {
		super(counter, name, baseSalary);
		this.labAllowance = labAllowance;
	}

	@Override
	public double calculateSalary() {
		return baseSalary + labAllowance + fixed_bonus;
	}
}

class PayrollMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Employee employees[] = new Employee[5];
		int index = 0;

		while (true) {
			System.out.println("\n====== University Payroll System ======");
			System.out.println("1. Add Professor");
			System.out.println("2. Add Guest Lecturer");
			System.out.println("3. Add Lab Assistant");
			System.out.println("4. Show All Employees");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.print("Enter Professor Name: ");
				String pname = sc.next();

				System.out.print("Enter Base Salary: ");
				double pbase = sc.nextDouble();

				System.out.print("Enter Research Allowance: ");
				double ra = sc.nextDouble();

				employees[index++] = new Professor(index, pname, pbase, ra);
				System.out.println("Professor Added.");
				break;

			case 2:
				System.out.print("Enter Guest Lecturer Name: ");
				String gname = sc.next();

				System.out.print("Enter Hourly Rate: ");
				double hr = sc.nextDouble();

				System.out.print("Enter Total Lecture Hours: ");
				int lh = sc.nextInt();

				employees[index++] = new GuestLecturer(gname, hr, lh);
				System.out.println("Guest Lecturer Added.");
				break;

			case 3:
				System.out.print("Enter Lab Assistant Name: ");
				String lname = sc.next();

				System.out.print("Enter Base Salary: ");
				double lbase = sc.nextDouble();

				System.out.print("Enter Lab Allowance: ");
				double la = sc.nextDouble();

				employees[index++] = new LabAssistant(lname, lbase, la);
				System.out.println("Lab Assistant Added.");
				break;

			case 4:
				System.out.println("\n---- Monthly Salary Report ----");
				for (Employee e : employees) {
					if (e != null) {
						e.display(); // Polymorphism
					}
				}
				break;

			case 5:
				System.out.println("Exiting...");
				return;

			default:
				System.out.println("Invalid Choice!");
			}
		}
	}
}
