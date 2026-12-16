package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@EqualsAndHashCode
@Getter
@Setter
@ToString
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }

    /**
     * Checks if the postalCode given is a valid Postal Code such as CDCDCD
     * Where C is a letter and D a digit
     * @param postalCode given
     * @return true if Postal Code is valid or else false
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char c = postalCode.charAt(i);
            boolean isLetter = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
            boolean isDigit = c >= '0' && c <= '9';

            if (i % 2 == 0 && !isLetter) {
                return false;
            }
            if (i % 2 == 1 && !isDigit) {
                return false;
            }
        }

        return true;
    }
}
