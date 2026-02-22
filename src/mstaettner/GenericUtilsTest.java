package mstaettner;

import java.util.Arrays;

/**
 * Test class of the GenericUtils class.
 *
 * @author Martin Stättner
 * @version 2026-02-22
 */
public class GenericUtilsTest {
    public static void main(String[] args){
        String[] cars = {"BMW", "Toyota", "Honda", "Chrysler"};
        GenericUtils.reverse(cars);
        System.out.println(Arrays.toString(cars));

        System.out.println();

        Float[] floats = {3.1f, 5.6f, 2.7f};
        System.out.println(GenericUtils.sum(floats));
        // String[] numbers = {"1", "2", "3", "4", "5"};
        // GenericUtils.sum(numbers); --> ISN'T POSSIBLE (String isn't a subclass of Number or Number itself)

    }
}
