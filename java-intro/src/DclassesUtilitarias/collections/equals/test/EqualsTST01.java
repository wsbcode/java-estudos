package DclassesUtilitarias.collections.equals.test;

import DclassesUtilitarias.collections.equals.domin.SmartPhone;

public class EqualsTST01 {
    public static void main(String[] args) {
        SmartPhone s1 = new SmartPhone("1ABC1","Xiaomi");
        SmartPhone s2 = new SmartPhone("1ABC1","Xiaomi");

        System.out.println(s1.equals(s2));
    }
}
