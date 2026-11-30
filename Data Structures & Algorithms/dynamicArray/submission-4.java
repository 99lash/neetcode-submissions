class DynamicArray {
    Integer[] array = null;

    public DynamicArray(int capacity) {
        if (capacity > 0)
            this.array = new Integer[capacity];
    }

    public int get(int i) {
        return this.array[i];
    }

    public void set(int i, int n) {
        this.array[i] = n;
    }

    public void pushback(int n) {
        int lastIndex = this.getSize();
        // System.out.println(lastIndex + " " + this.getCapacity());

        if (lastIndex == this.getCapacity()) {
            this.resize();
            lastIndex = this.getSize();
        }
        this.array[lastIndex] = n;
    }

    public int popback() {
        int lastIndex = this.getSize()-1;
        int lastElement = this.array[lastIndex]; 
        this.array[lastIndex] = null;
        return lastElement;
    }

    private void resize() {
        this.array = Arrays.copyOf(this.array, this.array.length * 2);
    }

    public int getSize() {
        int elementSize = 0;
        for (Integer arr : array) {
            elementSize = (arr != null) ? elementSize+1 : elementSize;
        }
        return elementSize;
    }

    public int getCapacity() {
        // System.out.println(this.array.length);
        return this.array.length;
    }
}


/*

    [1, 3]

*/
