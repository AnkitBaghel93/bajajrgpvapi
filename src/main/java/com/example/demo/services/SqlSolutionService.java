package com.example.demo.services;

import org.springframework.stereotype.Service;

@Service
public class SqlSolutionService {

    public String getSolutionBasedOnRegNo(String regNo) {
        // Extract last two digits
        String lastTwoDigits = regNo.substring(regNo.length() - 2);
        int number = Integer.parseInt(lastTwoDigits);

        System.out.println("RegNo: " + regNo);
        System.out.println("Last two digits: " + lastTwoDigits);
        System.out.println("Number: " + number);
        return getQuestion2Solution();
    }

    private String getQuestion2Solution() {

        String solution = """
            SELECT 
                e1.EMP_ID,
                e1.FIRST_NAME,
                e1.LAST_NAME,
                d.DEPARTMENT_NAME,
                COUNT(e2.EMP_ID) as YOUNGER_EMPLOYEES_COUNT
            FROM EMPLOYEE e1
            JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID
            LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT 
                AND e2.DOB > e1.DOB
            GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME
            ORDER BY e1.EMP_ID DESC;
            """;

        return solution.trim();
    }
}