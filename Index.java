import java.util.Scanner;

public class Index {
    public static void main(String[] Arg){
        Scanner sc = new Scanner(System.in);

        int[] num = {2,3,55,5};

//        sum of all element
        int addNum = 0;
        for (int n : num){
            addNum += n;
        }
        System.out.println("Sum: "+ addNum);

//        Maximum Number
        int maxNum = num[0];
        for(int n : num){
            if(n > maxNum){
                maxNum = n;
            }
        }
        System.out.println("Maximum Number: "+ maxNum);

//        Minimum Number
        int minNum = num[0];
        for(int n : num){
            if(n < minNum){
                minNum = n;
            }
        }
        System.out.println("Minimum Number: "+ minNum);

//        Average Number

        int length = num.length;
        int averageNum = addNum / length;
        System.out.println("Average Number: "+ averageNum);

//        find & replace
        System.out.print("Enter number to find: ");
        int findNum = sc.nextInt();

        boolean found = false;

        for(int i=0; i < num.length; i++){
            if(num[i] == findNum){
                System.out.println("Number found Successfully!");

                System.out.print("Enter number to Replace: ");
                int replaceNum = sc.nextInt();

                num[i] = replaceNum;
                System.out.println("Number replace Successfully!");
                found = true;
            }
        }

        if(found){
            System.out.println("Updated Array: ");
            for(int n : num){
                System.out.print(n + " ");
            }
        } else {
            System.out.println("Number not found in the list!");
        }

    }
}
