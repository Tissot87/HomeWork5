//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    //Task 1
        System.out.println("Task 1");
        for (int i = 1; i <= 10; i++){
            System.out.println(i);
        }

    // Task 2

        System.out.println(" ");
        System.out.println("Task 2");

        for (int i = 10; i >= 1; i--){
            System.out.println(i);
        }

    // Task 3

        System.out.println(" ");
        System.out.println("Task 3");

        for (int i = 2; i <=17; i = i +2){
            System.out.println(i);
        }

    // Task 4

        System.out.println(" ");
        System.out.println("Task 4");

        for (int i = 10; i >= -10; i--){
            System.out.println(i);
        }

    //Task 5

        System.out.println(" ");
        System.out.println("Task 5");

        for (int i = 1904; i <= 2096; i = i + 4){
            System.out.println(i + " год является високосным");
        }

    // Task 6

        System.out.println(" ");
        System.out.println("Task 6");

        for (int i = 7; i <= 98; i = i + 7){
            System.out.print(i + " ");
        }

        // Task 7

        System.out.println(" ");
        System.out.println("Task 7");

        for (int i = 1; i <= 512; i = i * 2){
            System.out.print(i + " ");
        }

        // Task 8

        System.out.println(" ");
        System.out.println("Task 8");

        int monthMoney = 27000;
        int money = 0;
        for (int i = 1; i <= 12; i++){
            money = money + monthMoney;
            System.out.println("Месяц " + i + " , сумма накоплений равна " + money + " рублей");
        }

        // Task 9

        System.out.println(" ");
        System.out.println("Task 9");

        int monthMoneyForPercentage = 27000;
        int moneyPercentage = 0;

        for (int i = 1; i <= 12; i++){
            moneyPercentage = moneyPercentage + monthMoneyForPercentage + (moneyPercentage / 100);
            System.out.println("Месяц " + i + " , сумма накоплений равна " + moneyPercentage + " рублей");
        }

        // Task 10

        System.out.println(" ");
        System.out.println("Task 10");

        int number = 2;
        int answer = 0;
        for (int i = 1; i <= 10; i++){
            answer = number * i;
            System.out.println(number + " * " + i + " = " + answer);
        }
    }
}