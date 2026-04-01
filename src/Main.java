import entities.CorporateEntity;
import entities.IndividualAccount;
import entities.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        double annualIncome;

        List<Person> persons = new ArrayList<>();

        System.out.println("Number of tax payers:");
        int amountPayers = sc.nextInt();

        for (int i=0; i<amountPayers; i++) {
            System.out.println("Tax payer n°" + i+1);

            System.out.println("Name:");
            name = sc.next();

            System.out.println("Annual income:");
            annualIncome = sc.nextDouble();

            System.out.println("Individual or corporate?:");
            String answer = sc.next();

            if (answer.equalsIgnoreCase("I")) {
                System.out.println("Value for health care expenses:");
                double healtExpenses = sc.nextDouble();

                persons.add(new IndividualAccount(name, annualIncome, healtExpenses));
            }
            else if (answer.equalsIgnoreCase("C")) {
                System.out.println("Number of employees:");
                int employeeAmount = sc.nextInt();

                persons.add(new CorporateEntity(name,annualIncome, employeeAmount));
            }
            else {
                System.out.println("Invalid answer");
            }


        }

        double taxSum = 0.0;
        System.out.println("Taxes paid:");
        for (Person person : persons) {
            System.out.println(person);
            taxSum += person.taxPayment();
        }
        System.out.println("Total taxes: " + taxSum);

    sc.close();
    }
}
