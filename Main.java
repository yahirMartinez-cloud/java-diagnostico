

public class Main {
   public static int fac(int a){
       int res =1;
       if (a>0) {
           res = a * fac(a - 1);
       }
       return res;
   }

    public static void main(String[] args) {
        System.out.println(fac(10));
    }
}