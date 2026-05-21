package org.company.rules;

import org.company.model.Employee;
import org.company.result.Violation;

import java.util.*;

public class ReportingLineRule implements Rule {

    @Override
    public List<Violation> apply(Employee ceo) {
        List<Violation> result = new ArrayList<>();
        check(ceo, 0, result);
        return result;
    }

    private void check(Employee e, int depth, List<Violation> result) {

        if (depth > 4) {
            result.add(new Violation(
                    e.firstName + " exceeds reporting line by " + (depth - 4)));
        }

        for (Employee sub : e.subordinates) {
            check(sub, depth + 1, result);
        }
    }
}