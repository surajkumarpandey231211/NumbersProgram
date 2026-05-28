public class ReplaceNumByAny {

    public static void isReplace(int num) {

        String str = String.valueOf(num);

        str = str.replace('7', '0');

        System.out.println(str);
    }

    public static void main(String[] args) {

        isReplace(41072707);
    }
}