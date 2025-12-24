public class Task2_Courier {
    public static void main(String[] args) {
        int floors = 10;
        int apartmentsPerFloor = 5;
        int totalApartments = 0;

        System.out.println("Начало доставки посылок...");
        
        for (int floor = 1; floor <= floors; floor++) {
            System.out.println("--- Этаж " + floor + " ---");
            
            for (int apartment = 1; apartment <= apartmentsPerFloor; apartment++) {
                System.out.println("Доставка в квартиру: " + apartment);
                totalApartments++;
            }
        }

        System.out.println("\nВсе посылки доставлены!");
        System.out.println("Общее количество доставленных посылок: " + totalApartments);
        System.out.println("Обслужено этажей: " + floors);
        System.out.println("Квартир на этаже: " + apartmentsPerFloor);
    }
} 
