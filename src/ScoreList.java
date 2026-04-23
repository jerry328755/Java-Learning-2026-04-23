public class ScoreList {
    public static void main(String[] args) {
        //张三同学的成绩
        String studentName = "张三";
        double chineseScore1 = 78.5;
        double mathScore1 = 90.5;
        double englishScore1 = 80.5;

        //李四同学的成绩
        String studentName2 = "李四";
        double chineseScore2 = 88.5;
        double mathScore2 = 60.5;
        double englishScore2 = 78.5;

        //王五同学的成绩
        String studentName3 = "王五";
        double chineseScore3 = 45.2;
        double mathScore3 = 60.5;
        double englishScore3 = 89.4;

        //列表顶部
        System.out.println("-----------------------------学生成绩单--------------------------");
        System.out.println("姓名 语文成绩 数学成绩 英语成绩");

        //列表中部
        System.out.println(studentName + " " + chineseScore1 + " " + mathScore1 + " " + englishScore1);
        System.out.println(studentName2 + " " + chineseScore2 + " " + mathScore1 + " " + englishScore2);
        System.out.println(studentName3 + " " + chineseScore3 + " " + mathScore1 + " " + englishScore3);

        //统计各科平均成绩
        double chineseAvg = (chineseScore1 + mathScore1 + englishScore1) / 3;
        double mathAvg = (mathScore1 + mathScore2 + mathScore3) / 3;
        double englishAvg = (englishScore1 + englishScore2 + englishScore3) / 3;

        //列表底部
        System.out.println("------------------------------------------------------------------");
        System.out.println("语文平均分：" + chineseAvg);
        System.out.println("数学平均分：" + mathAvg);
        System.out.println("英语平均分：" + englishAvg);

    }
}
