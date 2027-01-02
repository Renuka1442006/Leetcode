class Solution {

    public int secondHighest(String s) {
        //List<Integer> arr=new ArrayList<>():
        int n=s.length();
        int maxdigit=-1;
        int seclar=-1;
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int digit=ch-'0';
                if(digit>maxdigit)
                {
                    seclar=maxdigit;
                    maxdigit=digit;
                }
                if(digit>seclar && digit<maxdigit)
                {
                    seclar=digit;
                }
               
            }
        }
        return seclar;
    }
}