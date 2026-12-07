class Solution {
    public int[] replaceElements(int[] arr) {
        for (int i = 0; i < arr.length-1; i++) {
            int greatestNum = 0;
            System.out.print(arr[i] + ": ");

            for(int j = (i+1); j < arr.length; j++) {
                System.out.print(arr[j] + ", ");
                greatestNum = Math.max(arr[j], greatestNum);
                // if (arr[j] < greatestNum) 
                //     break;
            }
            System.out.println();
            arr[i] = greatestNum;
        }
        arr[arr.length-1] = -1;
        return arr;
    }
}