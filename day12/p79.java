package day12;
/*
1 1 1 1 1
1 1 1 1
1 1 1
1 1
1
*/
public class p79 {
    void main(){
        int n = 5, num = 1;
        for(int i = n ; i >= 1 ; i--){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}
