public class p5 {
    public static void main(String[] args) {
        float a=Float.parseFloat(args[0]);
        float b=Float.parseFloat(args[1]);
        float c=Float.parseFloat(args[2]);

        float max=a>b?(a>c?a:c):(b>c?b:c);
        float min=a<b?(a<c?a:c):(b<c?b:c);
        System.out.println(a+" "+b+" "+c);
        
        System.out.println("maximun number "+max);
        System.out.println("minimum number "+min);
    }
}
