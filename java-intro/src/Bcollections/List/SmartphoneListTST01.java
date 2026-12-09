package Bcollections.List;

import Bcollections.equals.domin.SmartPhone;

import java.util.ArrayList;
import java.util.List;

public class SmartphoneListTST01 {
    public static void main(String[] args) {
        SmartPhone s1 = new SmartPhone("1ABC1", "Xiaomi");
        SmartPhone s2 = new SmartPhone("23233", "Pixel");
        SmartPhone s3 = new SmartPhone("67868", "Samsung");
        List<SmartPhone> smartphones = new ArrayList<SmartPhone>(6);

        smartphones.add(s1);
        smartphones.add(s2);
        smartphones.add(0,s3);


        for (SmartPhone smartPhone : smartphones) {
            System.out.println(smartPhone);
        }

        SmartPhone s4 = new SmartPhone("CP01OL19", "Motorola");

        System.out.println(smartphones.contains(s4));
        int indexSmartphone4 = smartphones.indexOf(s4);
        System.out.println(smartphones.get(indexSmartphone4));
    }
}
