import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//задание массивы 1
        Scanner sc = new Scanner(System.in);
      /* int x = sc.nextInt();
        double[] a = new double[x];
        double sum = 0;
       for(int i = 0; i < x; i ++){
       int z = sc.nextInt();
            a[i] = z;
            sum+=a[i];
   }
        System.out.println("Сумма масива " + sum);
        System.out.printf("Среднее число масива %.2f%n",(sum / x));



//задание 2
        int x = sc.nextInt();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int minInd = 0;
        int minIndex = 0;
        int [] a = new int[x];
        for(int i = 0; i < x; i ++){
            int y = sc.nextInt();
                a[i] = y;
                if(max < a[i]){
                    max = a[i];
                    minInd = i;
                }
                if(min > a[i]){
                    min = a[i];
                    minIndex = i ;
                }
        }
        System.out.println("Максимум  " + max + " Минимум  " + min );
        System.out.println("Мин индекс вхождения " + minInd + " ---" + minIndex );

       */

//зажание 3

        int x = sc.nextInt();
        int[] a = new int[x];
        int zero = 0;
        int big = 0;
        int smal = 0;
        for (int i = 0; i < x; i++) {
            int y = sc.nextInt();
            a[i] = y;
            if (a[i] > 0) {
                big++;
            }
            if (a[i] < 0) {
                smal++;
            }
            if (a[i] == 0) {
                zero++;
            }
        }
        System.out.println("Положительных чисел в массиве " + big + " Отрицательных " + smal + " Равные 0 " + zero);
    }
}
