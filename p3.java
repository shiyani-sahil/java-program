public class p3 {
    public static void main(String args[])
    {
        int n=Integer.parseInt(args[0]);
        int sum=0;
        System.out.println("the sum of all even number till "+n);

        for(int i=0;i<=n;i++)
            if(i%2==0)
            sum += i;

        System.out.println("sum ="+sum);

    }
    
}
