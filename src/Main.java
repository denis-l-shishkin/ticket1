import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        String result = st.toLowerCase().replaceAll("\\s", "");
        int length = result.length();
        boolean flag = false;

        for(int i = 0; i < length / 2; i++){
            if (result.charAt(i) == result.charAt(length - 1 - i)){
                flag = true;
            } else {
                flag = false;
                break;
            }
        }

        if (flag){
            System.out.println("Строка \"" + st + "\" является палиндромом.");
        } else {
            System.out.println("Строка \"" + st + "\" не является палиндромом.");
        }
    }
}