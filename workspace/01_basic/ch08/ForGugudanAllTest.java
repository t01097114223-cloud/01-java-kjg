package ch08;

// 2~9단 출력
// 2 x 1 = 2 3 x 1 = 3 4 x 1 = 4 ...
// 2 x 2 = 4 3 x 2 = 6 4 x 2 = 8 ...
//...
// 2 x 9 = 18 3 x 9 = 27 4 x 9 = 36...
public class ForGugudanAllTest {
    public static void main(String[] args){
        for(int i=1; i<=9; i++){
            for(int k=2; k<=9; k++){
                System.out.printf("%d x %d = %d\t", k, i, i*k);
            }
            System.out.println();
        }
    }
}
