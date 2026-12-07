package DSA.String;

class LenghtOfLastWord {
    public int lengthOfLastWord(String s) {
        StringBuilder sb=new StringBuilder(s.trim());
        int count=0;
        for(int i=sb.length()-1;i>=0;i--){
            if(sb.charAt(i)==' '){
                break;
            }
            count++;
        }
        return count;
    }
}