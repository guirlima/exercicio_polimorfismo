package aplication;
import aplication.entities.Employee;
import aplication.entities.OutsourcedEmployee;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Program {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);


        System.out.println("How many employees?");
        int n = sc.nextInt();
        List<Employee> employees = new ArrayList<Employee>();

        for(int i=0; i<n; i++) {
            System.out.println("Employee #" + (i + 1));
            System.out.println("What is employee name?");
            String name = sc.next();
            System.out.println("What is employee worked hours?");
            int hours = sc.nextInt();
            System.out.println("What is employee value per hour?");
            double valueperHour = sc.nextDouble();
            System.out.println("What is the employee outsourced?");
            String outsourced = sc.next();
            if (outsourced.equals("yes")) {
            System.out.print("What is the additional charge?");
            double additionalCharge = sc.nextDouble();
            employees.add(new OutsourcedEmployee(name,hours,valueperHour,additionalCharge));
            }else {
            employees.add(new Employee(name,hours,valueperHour));
            }
        }

        for(Employee e: employees){
            System.out.println("Name: " + e.getName() + ", Salary: "+ e.payment());
        }
    }




}
