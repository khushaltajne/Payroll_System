package com.java.oops.payroll_system;

import java.util.Scanner;

public class ApplicableTax {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter whom you want to calculate \n1.Employee\n2.Manager \n3.Trainer \n4.Sourcing");
        int choice = Integer.parseInt(sc.nextLine()); // use nextLine consistently

        switch (choice) {
            case 1 -> {
                // EMPLOYEE
                System.out.print("Enter Employee Id : ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Employee Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Employee Salary : ");
                double salary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Employee Dearness Allowance : ");
                double da = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Employee House Rent Allowance : ");
                double hra = Double.parseDouble(sc.nextLine());

                Employee e1 = new Employee(id, name, salary, hra, da);
                System.out.println(e1);
                System.out.println("Tax paid is " + TaxUtil.calculateTax(e1));
            }

            case 2 -> {
                // MANAGER
                System.out.print("Enter Manager Id : ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Manager Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Manager Salary : ");
                double salary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Manager Dearness Allowance : ");
                double da = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Manager House Rent Allowance : ");
                double hra = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Manager Project Allowance : ");
                double pa = Double.parseDouble(sc.nextLine());

                Manager m1 = new Manager(id, name, salary, hra, da, pa);
                System.out.println(m1);
                System.out.println("Tax paid is " + TaxUtil.calculateTax(m1));
            }

            case 3 -> {
                // TRAINER
                System.out.print("Enter Trainer Id : ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Trainer Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Trainer Salary : ");
                double salary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Trainer Dearness Allowance : ");
                double da = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Trainer House Rent Allowance : ");
                double hra = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Trainer Batch Count : ");
                int bc = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Trainer Perk Per Batch : ");
                double perk = Double.parseDouble(sc.nextLine());

                Trainer t1 = new Trainer(id, name, salary, hra, da, bc, perk);
                System.out.println(t1);
                System.out.println("Tax paid is " + TaxUtil.calculateTax(t1));
            }

            case 4 -> {
                // SOURCING
                System.out.print("Enter Source Id : ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Source Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Source Salary : ");
                double salary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Source Dearness Allowance : ");
                double da = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Source House Rent Allowance : ");
                double hra = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Source Enrollment Target : ");
                int et = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Source Enrollment Reached : ");
                int er = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Source Perk Per Enrollment : ");
                double perk = Double.parseDouble(sc.nextLine());

                Sourcing s1 = new Sourcing(id, name, salary, hra, da, et, er, perk);
                System.out.println(s1);
                System.out.println("Tax paid is " + TaxUtil.calculateTax(s1));
            }

            default -> System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
