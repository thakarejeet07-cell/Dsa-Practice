package Strings;

public class RabinKarpEasy{
    public static void main(String[] args) {
        String text = "ABCCDABCDABCD";
        String pattern = "ABCD";
        int d = 256;
        int q = 101;
        search(pattern, text, d, q);
    }
    public static void search(String pattern,String text,int d,int q){
        int m = pattern.length();
        int n = text.length();
        int phash = 1;
        int chash = 1;
        int h=1;

        for(int i=0;i<m;i++){
            h = (h * d) % q;
        }

        for(int i = 0; i < m; i++){
            phash = (phash * d + pattern.charAt(i)) * q;
            chash = (chash * d + text.charAt(i)) * q;
        }

        for(int i=0;i<n-m;i++){
            if(phash == chash){
                boolean isMatch = true;
                for(int j=0;j<m;j++){
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        isMatch = false;
                        break;
                    }
                }
                if (isMatch) {
                    System.out.println("  >>> Pattern found at starting index: " + i);
                }
            }
            if(i<n-m){
                chash = (d * (chash - text.charAt(i) + text.charAt(i + m) ) % d);

                if(chash < 0){
                    chash = chash + q;
                }
            }
        }
    }
}