static void task11(){
    int[] a = { 3,6,9,14,15,16,19,34};
    int sum=0;
    for (int i = 1; i < a.length; i+=2) {
        sum+=a[i];
    }
    System.out.println("Task11: Sum: "+sum);

    }
static void task12() {
    Scanner sc = new Scanner(System.in);
    int[] a = new int[10];
    System.out.println("Task 12: ");
    System.out.println("Enter your 10 numbers: ");
    for (int i = 0; i < a.length; i++) {
        a[i] = sc.nextInt();
    }
    int count = 0;
    for (int x : a) {
        if (x % 3 == 0) {
            count++;
        }
    }
    System.out.println(" Count: " + count);
}
static void task13() {
    int[] a = {1, 2, 3, 4, 5, 6, 7, 8};
    int index = -1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Task13 :");
    System.out.println("Enter your number: ");
    int num = sc.nextInt();
    for (int i = 0; i < a.length; i++) {
        if( a[i] == num) {
            index = i;
            break;
        }
    }
    if ( index == -1){
        System.out.println("Not found");
    }else{
        System.out.println(" Index: " + index);
    }
}
static void task14() {
    int[] a = {2, 4, 6, 8, 24, 53, 22,};
    Scanner sc = new Scanner(System.in);
    System.out.println("Task 14: ");
    System.out.println("Enter your number: ");
    int num = sc.nextInt();
    for (int i = 0; i < a.length; i++) {
        if (a[i] > num) {
            a[i] = num;
        }
    }
    for (int i = 0; i < a.length; i++) {
        System.out.print(a[i] + " ");
    }
}
static void task15(){
        int[] a ={10,20,15,5,25};
        int sum =0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        double average= sum / a.length;
        System.out.println("\nTask 15: Total: " + sum +"\nAverage: " + average );

}
    static void task16() {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[6];
        int count = 0;
        System.out.println("Task 16: ");
        System.out.println("Enter your 6 scores: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
            if (a[i] >= 60) {
                count++;
            }
        }
        System.out.println("Passed: " + count);
}
static void task17(){
    int[]a = {1,3,5,2,4,6};
    System.out.println("Task 17: ");
    for(int i=0;i<a.length;i++){
        System.out.print(a[i]+ " ");
    }
    System.out.println();
    for(int i=0;i<a.length;i++){
        System.out.print(a[i] * 2 +" ");
    }
}
static void task18() {
    int[] a = {1, 2, 3, 4, 5, 6};
    int[] b = {8, 2, 7, 4, 6, 6};
    int match =0;
    for(int i=0;i<a.length;i++){
        if( a[i]==b[i]){
            match++;
        }
    }
    System.out.println("\nTask 18:  Matches: "+match);
}
static void task19(){
    int[] [] a = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
    };
    int sum = 0;
    System.out.println("Task 19:");
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a.length;j++){
            sum+= a[i][j];
        }
        System.out.print(sum);
        if( i<a.length - 1){
            System.out.print(", ");
        }
    }
}
static void task20() {
    int[][] a = {
            {2, 8, 3, 1},
            {9, 4, 6, 5},
            {7, 0, 11, 2}
    };
    System.out.println("\nTask 20: ");
    for (int i = 0; i < a.length; i++) {
        int max = a[i][0];
        for (int j = 0; j < a.length; j++) {
            if (a[i][j] > max) {
                max = a[i][j];
            }
        }
        System.out.print(max);
        if (i < a.length - 1) {
            System.out.print(" , ");
        }
    }
}
public static void main(String[]args){
    task11();
    task12();
    task13();
    task14();
    task15();
    task16();
    task17();
    task18();
    task19();
    task20();


}

