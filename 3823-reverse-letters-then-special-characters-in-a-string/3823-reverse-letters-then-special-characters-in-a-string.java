class Solution {
    public String reverseByType(String s) {

        char[] arr = s.toCharArray();
        int n = arr.length;

        // Pass 1: Reverse lowercase letters
        int left = 0;
        int right = n - 1;

        while (left < right) {

            while (left < right && !Character.isLowerCase(arr[left])) {
                left++;
            }

            while (left < right && !Character.isLowerCase(arr[right])) {
                right--;
            }

            if (left < right) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        // Pass 2: Reverse special characters
        left = 0;
        right = n - 1;

        while (left < right) {

            while (left < right && Character.isLowerCase(arr[left])) {
                left++;
            }

            while (left < right && Character.isLowerCase(arr[right])) {
                right--;
            }

            if (left < right) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }
}