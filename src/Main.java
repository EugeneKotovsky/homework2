import java.util.Scanner;
import static ru.netology.service.CustomsService.calculateCustoms;


class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Введите цену товара (в руб.): ");
        int price = sc.nextInt();
        System.out.print("Введите вес товара (в кг.):");
        int weight = sc.nextInt();

        System.out.println("Размер пошлины (в руб.) составит: " + calculateCustoms(price, weight));
    }

}