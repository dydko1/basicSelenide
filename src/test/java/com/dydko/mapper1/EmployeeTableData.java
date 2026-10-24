package com.dydko.mapper1;

import java.util.List;

public class EmployeeTableData {

    public static List<String> headers = List.of(
            "Name", "Position", "Office", "Age", "Start date", "Salary"
    );

    public static List<List<String>> rows = List.of(
            List.of("Airi Satou", "Accountant", "Tokyo",
                    "33", "2008-11-28", "$162,700"),

            List.of("Bradley Greer", "Software Engineer", "London",
                    "41", "2012-10-13", "$132,000"),

            List.of("Bruno Nash", "Software Engineer", "London",
                    "38", "2011-05-03", "$163,500")
    );
}
