class Solution {
    boolean isAnagram(String s1,String s2)
    {
        int n1=s1.length();
        int n2=s2.length();
        if(n1!=n2)
        {
            return false;
        }
        char arr1[]=s1.toCharArray();
        char arr2[]=s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i=0;i<n1;i++)
        {
            if(arr1[i]!=arr2[i])
            {
                return false;
            }
        }
        return true;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        int n=strs.length;
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++)
        {
            List<String> ana=new ArrayList<>();
            if(!visited[i])
            {
                ana.add(strs[i]);
                visited[i]=true;
            }
            else
            {
                continue;
            }
            for(int j=i+1;j<n;j++)
            {
                if(visited[j])
                {
                    continue;
                }
                if(isAnagram(strs[i],strs[j]))
                {
                    ana.add(strs[j]);
                    visited[j]=true;
                }
            }
            ans.add(ana);
        }
        return ans;
    }
}