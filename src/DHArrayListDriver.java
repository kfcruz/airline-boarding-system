/*  DHArrayListDriver.java

    Purpose: DHArrayList tests the methods implemented by DHArrayList.

    Input(s): N/A
    Output(s): N/A
*/

public class DHArrayListDriver {

    public static void main(String[] args) {

        // Testing methods implemented by DHArrayList
        // Creating a DHArrayList object of type Integer
        DHArrayList<Integer> list = new DHArrayList<>(1);

        // Testing the add method
        list.add(10);
        System.out.printf("Adding element 10: " + list.toString() + "\n");
        list.add(20);
        System.out.printf("Adding element 20: " + list.toString() + "\n");
        list.add(30);
        System.out.printf("Adding element 30: " + list.toString() + "\n");
        list.add(40);
        System.out.printf("Adding element 40: " + list.toString() + "\n");
        list.add(50);
        System.out.printf("Adding element 50: " + list.toString() + "\n");
        list.add(60);
        System.out.printf("Adding element 60: " + list.toString() + "\n");

        // Testing the add method with index
        list.add(100, 3);
        System.out.printf("Adding element 100 @ index 3: " + list.toString() + "\n");

        // Testing the remove method
        list.remove(2);
        System.out.printf("Removing element @ index 2: " + list.toString() + "\n");

        // Testing the get method
        int value = list.get(0);
        System.out.printf("The value at index 0 is: %d\n", value);

        // Testing the getSize method
        System.out.printf("Size of the DHArrayList: %d\n", list.getSize());

        // Testing the set method
        list.set(99, 0);
        System.out.printf("Setting element 99 @ index 0: " + list.toString() + "\n");

        // Testing the indexOf method
        int index = list.indexOf(100);
        System.out.printf("Index of element 100: %d\n", index);

    }
    
}
