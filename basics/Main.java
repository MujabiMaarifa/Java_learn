//every application begins with a class name, and that class must match the filename.n 
//
class Main{
    public static void main(String[] args) {
        //data types ->byte
        byte myNum = 100;
        System.out.println(myNum);

        //array
        char[] arr = {'d', 'a', 'v', 'i', 'd'};
        int i;
        for(i =0; i< arr.length; i++)
        {
            System.out.print(arr[i ]);
        }
        //float data type
        float num = 2435.465f;
        System.out.println();
        System.out.println(num);

        //scientific e can be used to indicate power of 10
        float a = 23e3f;
        System.out.println(a);

        //double data type
        double b = 274e2d;
        System.out.println(b);

        //long data type
        long c = 7723648723874286248l;
        System.out.println(c);

        short d = 727;
        System.out.println(d);
    }
}
