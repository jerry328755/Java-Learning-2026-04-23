public class VariableDemo2 {
    public static void main(String[] args) {
        byte a=127;
//        byte b=128;//越界了
        short b=13244;
//        short b=132444;//越界了
        int i=422424;
        long l=422424L;//必须带后缀L才是long类型，否则默认为int类型、
        float f=422424.0f;//一般更常用double类型
        double d=422424.0;//默认类型，可以不带后缀

        //引用数据类型
        String name="hangman";
        System.out.println(name);

    }
}
