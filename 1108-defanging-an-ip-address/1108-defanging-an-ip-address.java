class Solution {
    public String defangIPaddr(String address) {
        // StringBuilder str=new StringBuilder();
        // int n=address.length();
        // for(int i=0;i<n;i++)
        // {
        //     char ch=address.charAt(i);
        //     if(ch=='.')
        //     {
        //         str.append("[.]");
        //     }
        //     else
        //         str.append(ch);
        // }
        // return str.toString();
        return address.replace(".","[.]");
    }
}