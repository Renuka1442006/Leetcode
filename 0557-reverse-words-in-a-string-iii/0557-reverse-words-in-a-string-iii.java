class Solution {
    public String reverseWords(String s) {
        String[] arr=s.split(" ");
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            char[] ch=arr[i].toCharArray();
            int left=0;
            int right=ch.length-1;
            while(left<right)
            {
                char temp=ch[left];
                ch[left]=ch[right];
                ch[right]=temp;
                left++;
                right--;
            }
            arr[i]=new String(ch);
        }
        StringBuffer ans=new StringBuffer();
        for(int i=0;i<n;i++)
        {
            ans.append(arr[i]);
            if(i!=n-1)
                ans.append(" ");

        }
        return ans.toString();
    }
}