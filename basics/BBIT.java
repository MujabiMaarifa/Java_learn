public class BBIT {
    public static void main(String[] args)
    {
        String text, mystery;
        text = "espresso caffe latte americano cappuccino caffe mocha";
        mystery = text.substring(15,20);
        //the output will be latte
        System.out.println(mystery);

        //next query
        String text1, text2, text3;
        text1 = "a" + "b";
        text2 = "c";
        text3 = text1 + text2 + text1;

        System.out.println(text3);

        
    }
}

