package org.company.rules;

import org.company.model.Employee;
import org.company.result.Violation;

import java.util.*;

public class SalaryRule implements Rule {

    @Override
    public List<Violation> apply(Employee ceo) {
        List<Violation> list = new ArrayList<>();
        traverse(ceo, list);
        return list;
    }

    private void traverse(Employee e, List<Violation> list) {

        if (!e.subordinates.isEmpty()) {

            double avg = e.subordinates.stream()
                    .mapToDouble(s -> s.salary)
                    .average()
                    .orElse(0);

            double min = avg * 1.2;
            double max = avg * 1.5;

            if (e.salary < min) {
                list.add(new Violation(
                        e.firstName + " earns LESS by " + (min - e.salary)));
            }

            if (e.salary > max) {
                list.add(new Violation(
                        e.firstName + " earns MORE by " + (e.salary - max)));
            }
        }

        for (Employee sub : e.subordinates) {
            traverse(sub, list);
        }
    }
}
