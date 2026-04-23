import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的年龄: ");
        int age = sc.nextInt();//执行到这里，会开始等待用户输入一个整数，知道用户按了回车键，才会拿到数据
        System.out.println("你的年龄是：" + age);
        System.out.println("请输入你的名字：");
        String name = sc.next();
        System.out.println(name + "欢迎你进入系统~~");
    }
}
