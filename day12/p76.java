package day12;
//reverse half pyramid
/*
output
****
***
**
*

*/
public class p76 {
    void main(){
        int n = 4;
        for(int i = n ; i >= 1 ; i--){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
