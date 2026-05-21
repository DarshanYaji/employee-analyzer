package org.company.util;

import org.company.model.Employee;

import java.io.*;
import java.util.*;

public class CsvReader {

    public static Map<Integer, Employee> read(String filePath) throws Exception {
        Map<Integer, Employee> map = new HashMap<>();

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line = br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            int id = Integer.parseInt(parts[0]);
            String first = parts[1];
            String last = parts[2];
            double salary = Double.parseDouble(parts[3]);

            Integer managerId = parts.length > 4 && !parts[4].isEmpty()
                    ? Integer.parseInt(parts[4])
                    : null;

            map.put(id, new Employee(id, first, last, salary, managerId));
        }

        br.close();

        // Build hierarchy
        for (Employee e : map.values()) {
            if (e.managerId != null) {
                map.get(e.managerId).subordinates.add(e);
            }
        }

        return map;
    }
}
