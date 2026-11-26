package day11;
//hollow rectangle
/*
output
****
*  *
*  *
*  *
****
*/
public class p74 {
    void main() {
        int n = 5 , m = 4;
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(i==0||i==n-1||j==0||j==m-1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
