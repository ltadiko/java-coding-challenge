package dev.lakshman.hackerrank;

public class IntegerToRoman {
    public static void main(String[] args) {
        int num = 1994;
        String[] romanUnits = new String[]{"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX" };
        String[] romanTens = new String[]{"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC" };
        String[] romanHundreds = new String[]{"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM" };
        String[] romanThousands = new String[]{"", "M", "MM", "MMM" };

        String romanStr = romanThousands[num / 1000]
                + romanHundreds[(num / 100) % 10]
                + romanTens[(num / 10) % 10]
                + romanUnits[num % 10];

        StringBuilder roman = new StringBuilder();
        if (num > 0) {
            int lastDigit = num % 10;
            roman.append(romanUnits[lastDigit]);
        }
        if (num > 9) {
            int tensDigit = (num / 10) % 10;
            roman.insert(0, romanTens[tensDigit]);
        }
        if (num > 99) {
            int hundredsDigit = (num / 100) % 10;
            roman.insert(0, romanHundreds[hundredsDigit]);
        }
        if (num > 999 && num < 4000) {
            int thousandsDigit = (num / 1000) % 10;
            roman.insert(0, romanThousands[thousandsDigit]);
        }
        System.out.println(roman);

    }
}
