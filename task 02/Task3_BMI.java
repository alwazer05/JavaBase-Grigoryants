
import java.util.Scanner;

public class Task3_BMI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== КАЛЬКУЛЯТОР ИМТ ===");
        
        // Ввод веса
        System.out.println("Введите ваш вес:");
        double weight = scanner.nextDouble();
        
        // Ввод роста
        System.out.println("Введите ваш рост:");
        double height = scanner.nextDouble();
        
        // Расчет ИМТ
        double bmi = weight / (height * height);
        
        // Определение результата
        String category;
        if (bmi < 18.5) {
            category = "НЕДОСТАТОК ВЕСА";
        } else if (bmi < 25) {
            category = "НОРМАЛЬНЫЙ ВЕС";
        } else if (bmi < 30) {
            category = "ИЗБЫТОЧНЫЙ ВЕС";
        } else {
            category = "ОЖИРЕНИЕ";
        }
        
        // Вывод результатов
        System.out.println("----------------------");
        System.out.println("ВАШ РЕЗУЛЬТАТ:");
        System.out.println("ИМТ: " + String.format("%.1f", bmi));
        System.out.println("Категория: " + category);
        
        scanner.close();
    }
}