
public class Main {
    public static void main(String[] args){
        // Задание 1
        int a = 0;
        while(true){
            ++a;
        }

        do{
            --a;
        }while(true);

        // Задание 2
        int b = 0;
        while(true){
            b++;
            if(b % 2 == 0){
                continue;
            }
            System.out.println(b);
            if(b == 100){
                break;
            }
        }
    }
}