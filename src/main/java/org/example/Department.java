package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    @Setter private String departmentName;

    private static int nextId = 1;

    /**
     * checks if the department name is valid, meaning it contains only letters and spaces
     * @param departmentName the department name
     * @return true if the department name is valid
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            if (!Character.isLetter(c) && !Character.isSpaceChar(c)) {
                return false;
            }
        }
        return true;
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }

    }
}
