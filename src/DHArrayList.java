/*  DHArrayList.java

    Purpose: DHArrayList implements the methods defined by BareBonesArrayList.

    Input(s): N/A
    Output(s): N/A
*/
public class DHArrayList<E> implements BareBonesArrayList<E> {
    // DHArrayList Data
    private int size;       // Number of elements in the ArrayList
    private int capacity;   // Number of elements that the ArrayList can hold
    private E[] myArray;    // Reference to the ArrayList
    private static final int INITIAL_CAPACITY = 10; // Default ArrayList capacity
    // DHArrayList Constructor
    public DHArrayList() {

        this.capacity = INITIAL_CAPACITY;
        this.size = 0;
        myArray = (E[]) new Object[this.capacity];

    }
    // Overloaded DHArrayList Constructor, user-specified capacity
    public DHArrayList(int capacity) {

        this.capacity = capacity;
        this.size = 0;
        myArray = (E[]) new Object[this.capacity];

    }
    /*  Method Name: add
        Description: The method adds an element to the end of the ArrayList.

        @returns N/A
    */
    @Override
    public void add(E a) {

        // Check if there is space to add
        if(this.size < this.capacity) {

            // There is space in the ArrayList, insert data at index = size
            myArray[size] = a;
            size++;

        }
        else {

            // There is no space in the ArrayList, call reallocate()
            System.out.printf("There is no space, calling reallocate().\n");
            this.reallocate();
            this.add(a);

        }
        
    }
    /*  Method Name: add
        Description: The method adds an element to the ArrayList at a specified index.

        @returns N/A
    */
    @Override
    public void add(E a, int index) {

        // Check validity of index
        if(index < 0 || index > size) {

            System.out.printf("Invalid index!\n");
            return;

        }
        else if(index == size) {

            // Add element at the end of the ArrayList
            this.add(a);

        }
        else {

            // Index is valid, shift elements 
            // Check if there is space to shift, if not reallocate
            if(this.size == this.capacity) {
                this.reallocate();
            }

            // Shift elements from end of the ArrayList to the index
            // Copy elements by one space, starting from the end of the ArrayList
            for(int i = size; i > index; i--) {
                this.myArray[i] = this.myArray[i - 1];
            }

            this.myArray[index] = a; // Insert element at specified index
            this.size++; // Increase the number of elements in the ArrayList

        }
        
    }
    /*  Method Name: get
        Description: The method returns the element at a specified index.

        @returns Object
    */
    @Override
    public E get(int index) {

        // Check the validity of the index
        if(index < 0 || index >= size) {

            System.out.printf("Invalid index!\n");
            return null;

        }

        return myArray[index]; // Since index is valid, return element at given index

    }
    /*  Method Name: getSize
        Description: The method returns the number of elements in the ArrayList.

        @returns Integer
    */
    @Override
    public int getSize() { return this.size; }
    /*  Method Name: indexOf
        Description: The method returns the index of an element in the ArrayList. If the
            element is not found, it returns -1 instead.

        @returns Integer
    */
    @Override
    public int indexOf(E a) {

        // Iterate over the ArrayList and find the element
        // If the element is found, return the element
        for(int i = 0; i < size; i++) {

            // If the element is found, return the index of the element
            if(myArray[i].equals(a)) { return i; }

        }

        return -1; // The element does not exist, return -1

    }
    /*  Method Name: reallocate
        Description: The method doubles the size of the array and copies the initial
            ArrayList elements into a new ArrayList.

        @returns N/A
    */
    private void reallocate() {
        // If capacity is set to 0 for some reason, increase by 1
        if(this.capacity == 0) { this.capacity++; }
        // Else, double the capacity and create a new array
        else { this.capacity *= 2; }

        E[] temp = (E[]) new Object[this.capacity];
        // Iterate over initial array, then copy elements into new array
        for(int i = 0; i < myArray.length; i++) {
            temp[i] = myArray[i];
        }
        this.myArray = temp; // Set reference to the new array
    }
    /*  Method Name: remove
        Description: The method removes an element at a specified index.

        @returns Object
    */
    @Override
    public E remove(int index) {
        // Check the validity of the index
        if(index < 0 || index >= size) {

            System.out.printf("Invalid index!\n");
            return null;

        }

        // Temporary variable to store the deleted element
        E temp = myArray[index];
        // Iterate over the ArrayList, shifting elements to the left once
        for(int i = index; i < size - 1; i++) {
            this.myArray[i] = this.myArray[i + 1];
        }

        this.size--; // Decrease the number of existing elements by 1
        return temp; // Return the deleted element
    }
    /*  Method Name: set
        Description: The method modifies the element at a specified index.

        @returns N/A
    */
    @Override
    public void set(E a, int index) {
        // Check the validity of the index
        if(index < 0 || index >= size) {
            System.out.printf("Invalid index!\n");
            return;
        }
        myArray[index] = a; // The index is valid, set element at given index
        return;
    }
    /*  Method Name: toString
        Description: The method converts the ArrayList data into a String and returns it.

        @returns String
    */
    public String toString() {
        // Initialize a StringBuilder object
        StringBuilder strBldr = new StringBuilder();
        // Iterate over the ArrayList elements, append to StringBuilder object
        for(int i = 0; i < this.size; i++) {
            strBldr.append(myArray[i]);
            strBldr.append(" ");
        }
        return strBldr.toString(); // Return StringBuilder object as a String
    }
}