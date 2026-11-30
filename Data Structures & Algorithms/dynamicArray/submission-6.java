class DynamicArray {
    private int[] array = null;
    private int size;
    private int capacity;

    public DynamicArray(int capacity) {
        this.array = new int[capacity];
        this.capacity = capacity;
        this.size = 0;
    }

    public int get(int i) {
        return this.array[i];
    }

    public void set(int i, int n) {
        this.array[i] = n;
    }

    public void pushback(int n) {
        if (this.size == this.capacity)
            this.resize();
        this.array[this.size++] = n;
    }

    public int popback() {
        int pop = this.array[this.size-1];
        this.size--;
        return pop;
    }

    private void resize() {
        this.capacity*=2;

        // this.array = Arrays.copyOf(this.array, this.capacity);
        // not using `Arrays.copyOf();`
        int[] resized = new int[this.capacity];
        for (int i = 0; i < this.array.length; i++) {
            resized[i] = array[i];
        }
        this.array = resized;
    }

    public int getSize() {
        return this.size;
    }

    public int getCapacity() {
        return this.capacity;
    }
}
