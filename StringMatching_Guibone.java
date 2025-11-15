public class StringMatching_Guibone {
    public static int find(String text,String pattern){
        for(int i=0;i<=text.length()-pattern.length();i++){
            int j=0;
            while(j<pattern.length() && text.charAt(i+j)==pattern.charAt(j)) j++;
            if(j==pattern.length()) return i;
        }
        return -1;
    }
    public static void main(String[] args){
        String t="HELLOWORLD", p="WORLD";
        System.out.println(find(t,p));
    }
}
