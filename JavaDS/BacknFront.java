import java.util.*;
class BacknFront
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String word ");
        String str = "";
        str = sc.nextLine();
        int j = str.length()-1;
        for(int k = 0 ; k <= str.length()/2; k++){
            if(str.charAt(k) == str.charAt(j)){
                System.out.println(k);
                sc.close();
                return ;
            }
            j--;
        }
        System.out.println(-1);

    }
}