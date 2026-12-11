package MavenProject.FirstMavenProject.dao;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			StudentManagementSystem sms = new StudentManagementSystem();
			while (true) {
				System.out.println("Display Application Menu");
				System.out.println("1->getEmployeeById");
				System.out.println("2->getAllEmployee");
				System.out.println("3->addEmployees");
				System.out.println("4->update");
				System.out.println("5->deleteStudent");
				System.out.println("other->exit");
				int choice = sc.nextInt();
				switch (choice) {
					case 1 -> {
						System.out.println("enter id:1->getEmployeeById");
						int id = sc.nextInt();
						sms.getEmployeeById(id);
					}
					case 2 -> {
						sms.getAllEmployee();
						break;
					}
					case 3 -> {
						System.out.println("enter Menu A->name B->city C->rollnumber D->password");
						int id = sc.nextInt();
						String name = sc.next();
						String city = sc.next();
						int rollnumber = sc.nextInt();
						String password = sc.next();
						sms.addStudent(id, name, city, rollnumber, password);
						break;
					}
					case 4 -> {
						System.out.println("enter id:1->updateById");
						int id = sc.nextInt();
						/*String name=sc.next();
						String city=sc.next();
						int rollnumber=sc.nextInt();
						String password=sc.next();*/
						sms.update(id);
						break;
					}
					case 5 -> {
						System.out.println("enter id:1->deleteStudent");
						int id = sc.nextInt();
						sms.deleteStudent(id);
						break;
					}
					default -> {
						System.out.println("Thanks for using My Application");
						return;
					}
				}

			}
		}
	}
}
