class Solution {
    public String replaceDigits(String s) {
        char arr[]=s.toCharArray();
        for(int i=1;i<s.length();i+=2)
        {
            char ch=arr[i-1];
            arr[i]=(char)(ch+arr[i]-'0');
        }
        return String.valueOf(arr);
    }
}