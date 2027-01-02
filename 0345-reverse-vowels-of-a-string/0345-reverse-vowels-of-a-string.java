class Solution {
    boolean isVowel(char ch)
    {
        if(ch=='a' || ch=='A' || ch=='i' || ch=='I' || ch=='e' || ch=='E' || ch=='o' || ch=='O' || ch=='u' || ch=='U')
        {
            return true;
        }
        return false;
    }
    public String reverseVowels(String s) {
        int n=s.length();
        char[] arr=s.toCharArray();
        int left=0;
        int right=n-1;
        while(left<right)
        {
            while(left< right && !isVowel(arr[left]))
            {
                left++;
            }
            while(left < right && !isVowel(arr[right]))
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