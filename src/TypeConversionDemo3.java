public class TypeConversionDemo3 {
    public static void main(String[] args) {
        //强制爱~~~
        int a = 1;
//        byte b = a;    大的不能赋给小的
        byte b = (byte) a;//alt + enter 强制类型转换
        System.out.println(b);
        int c = 1500;
        byte d = (byte) c;
        System.out.println(d);

        double e = 99.5;
        int f = (int) e;
        System.out.println(f);

    }
}
