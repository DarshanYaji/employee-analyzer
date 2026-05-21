package org.company;

import org.company.model.Employee;
import org.company.rules.*;
import org.company.util.CsvReader;
import org.company.result.Violation;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Map<Integer, Employee> map = CsvReader.read("employees.csv");

        Employee ceo = map.values().stream()
                .filter(e -> e.managerId == null)
                .findFirst()
                .orElseThrow();

        List<Rule> rules = List.of(
                new SalaryRule(),
                new ReportingLineRule()
        );

        List<Violation> results = new ArrayList<>();

        for (Rule rule : rules) {
            results.addAll(rule.apply(ceo));
        }

        System.out.println("\n--- Violations ---");

        for (Violation v : results) {
            System.out.println(v.message);
        }
    }
}
