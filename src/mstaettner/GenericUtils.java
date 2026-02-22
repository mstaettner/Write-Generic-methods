package mstaettner;

/**
 * A class with generic methods, to reverse and sum up an Array.
 *
 * @author Martin Stättner
 * @version 2026-02-22
 */
public class GenericUtils{

    /**
     * A method which reverses the elements in the given array.
     *
     * @param things the array which should be reversed.
     * @param <T> the type of the array.
     */
    public static <T> void reverse(T[] things){
        int left = 0;
        int right = things.length -1;

        while(left < right){ // equal size left and right means that we are in the middle, if lefts is greater than right -> stop
            T thingL = things[left];
            T thingR = things[right];

            things[left] = thingR;
            things[right] = thingL;

            left++;
            right--;
        }
    }

    /**
     * A method which sums the elements in the array up.
     *
     * @param things the array which should be summed up.
     * @return the sum.
     * @param <T> the type of the array, which in this case is the class Number and all of it's subclasses.
     */
    public static <T extends Number> double sum(T[] things){
        double sum = 0;
        for(T thing : things){
            sum += thing.doubleValue();
        }
        return sum;
    }
}
