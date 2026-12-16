package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;

    /**
     * Checks if a department name is valid.
     * @param departmentName given
     * @return true if the name is valid, false if invalid
     */
    public static boolean isDepartmentNameValid(String departmentName){
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }
        for(int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            boolean isLetter = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');

            if (!isLetter && c != ' ') {
                return false;
            }
        }
        return true;
    }
}
