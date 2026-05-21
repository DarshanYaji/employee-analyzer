package org.company.rules;

import org.company.model.Employee;
import org.company.result.Violation;

import java.util.List;

public interface Rule {
    List<Violation> apply(Employee ceo);
}
