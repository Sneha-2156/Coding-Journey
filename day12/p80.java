package day12;
/*
output
1
1 1
1 1 1
1 1 1 1
1 1 1 1 1
 */
public class p80 {
    void main(){
        int n = 5, num = 1;
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}
