package day11;
//half pyramid
/*
output
*
**
***
****
*/
public record p75() {
    void main(){
        int n = 4;
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
