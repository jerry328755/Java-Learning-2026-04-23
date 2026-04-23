public class OperatorDemo3 {
    public static void main(String[] args) {
//        目标：掌握运算逻辑符的使用
//        需求：要求必须满足尺寸大于等于6.95，且内存必须大于等于8
        double size = 6.8;
        int storage = 16;
        boolean rs = size >= 6.95 & storage >= 8;//&,前后条件的结果必须都是true，结果才是true
        System.out.println(rs);
    }
}
