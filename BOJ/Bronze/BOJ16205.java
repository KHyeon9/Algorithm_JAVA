import java.io.*;
import java.util.StringTokenizer;

public class BOJ16205 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());

        int num = Integer.parseInt(st.nextToken());
        String str =  st.nextToken();

        System.out.println(convert(num,str));
    }

    private static String convert(int num, String str){
        StringBuilder camel = new StringBuilder();
        StringBuilder snake = new StringBuilder();
        StringBuilder pascal = new StringBuilder();
        String regex = num == 2 ? "_" : "(?=[A-Z])";
        String[] splitStr = str.split(regex);

        for (int i = 0; i < splitStr.length; i++) {
            String upperFirst = Character.toUpperCase(splitStr[i].charAt(0))
                    + splitStr[i].substring(1);
            String lowerFirst = Character.toLowerCase(splitStr[i].charAt(0))
                    + splitStr[i].substring(1);
            camel.append(i == 0 ? lowerFirst : upperFirst);
            pascal.append(upperFirst);

            snake.append(lowerFirst);
            if (i != splitStr.length - 1) {
                snake.append("_");
            }
        }
        return camel + "\n" + snake + "\n" + pascal;
    }
}