package day14;
/*Hollow rhombus
output

    *****
   *   *
  *   *
 *   *
*****


 */
public class p89 {
    void main() {
        int n = 5 ;
        for(int i = 1 ; i <= n ; i++){
            for(int  j = 1 ; j <= n-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= n ; j++){
                if(i == 1 || i == n || j == 1 || j == n)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
