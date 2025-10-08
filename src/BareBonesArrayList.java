/*  BareBonesArrayList.java

    Purpose: BareBonesArrayList acts as an interface to outline the methods
        required for the implementation of an ArrayList. The interface lists
        common operations, such as adding an element or returning information
        regarding the data contained within the ArrayList.

    Input(s): N/A
    Output(s): N/A
*/

public interface BareBonesArrayList<E> {
    public void add(E a);               // Add element at the end of the list
    public void add(E a, int index);    // Add element at specified index
    public E get(int index);            // Return element at specified index
    public int getSize();               // Return the size of the ArrayList
    public int indexOf(E a);            // Search for element at specified index, return -1 if does not exist
    public E remove(int index);         // Delete element at specified index
    public void set(E a, int index);    // Update element at specified index
}
