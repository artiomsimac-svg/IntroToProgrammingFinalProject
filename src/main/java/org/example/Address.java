package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Address {
    @Setter private Integer streetNo;
    @Setter private String street;
    @Setter private String city;
    @Setter private Province province;
    private String postalCode;

    public enum Province {
        QC, ON, SK, PE, NS, NL, NB, MB, BC, AB
    }

    /**
     * checks if the postal code is valid or not, meaning it is 6 in length and alternates letters and numbers
     * @param postalCode the postal code
     * @return true if the postal code is valid
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }
        for (int i = 0; i < postalCode.length(); i++) {
            if (i % 2 == 0) {
                char l = postalCode.charAt(i);
                if (!Character.isLetter(l)) {
                    return false;
                }
            } else {
                char d = postalCode.charAt(i);
                if (!Character.isDigit(d)) {
                    return false;
                }
            }
        }
        return true;
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = Util.toTitleCase(street);
            this.city = Util.toTitleCase(city);
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = null;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
