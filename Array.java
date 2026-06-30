public class Array {
    private int[] items;

    private int count;

    public Array(int size) {
        items = new int[size];
        count = 0;
    }

    public void insert(int value) {

        if (count == items.length) {
            System.out.println("Array is full!");
            return;
        }

        items[count] = value;
        count++;
    }

    public int get(int index) {

        if (index < 0 || index >= count) {
            throw new IllegalArgumentException("Invalid index");
        }

        return items[index];
    }

    public void set(int index, int value) {

        if (index < 0 || index >= count) {
            throw new IllegalArgumentException("Invalid index");
        }

        items[index] = value;
    }

    public int indexOf(int value) {

        for (int i = 0; i < count; i++) {

            if (items[i] == value) {
                return i;
            }

        }

        return -1;
    }

    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    public void remove(int index) {

        if (index < 0 || index >= count) {
            throw new IllegalArgumentException("Invalid index");
        }

        for (int i = index; i < count - 1; i++) {
            items[i] = items[i + 1];
        }

        count--;
    }

    public int size() {
        return count;
    }

    public void print() {

        System.out.print("[ ");

        for (int i = 0; i < count; i++) {
            System.out.print(items[i] + " ");
        }

        System.out.println("]");
    }

	public static void main(String[] arg){
		Array arr = new Array(3);
		arr.insert(3);
		arr.insert(2);
		arr.insert(1);
		arr.print();
	}  

}