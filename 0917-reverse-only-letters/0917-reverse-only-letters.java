class Solution {
    boolean isCharacter(char ch)
    {
        if(ch>='a' && ch<='z' || ch>='A' && ch<='Z')
        {
            return true;
        }
        return false;
    }
    public String reverseOnlyLetters(String s) {
        char[] arr=s.toCharArray();
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right)
        {
            while(left<right && !isCharacter(arr[left]))
            {
                left++;
            }
            while(left<right && !isCharacter(arr[right]))
            {
                right--;
            }
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        return new String(arr);
    }

}