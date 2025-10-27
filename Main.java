public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Mercedes", "E-Class", 2020, "Black", 55000, "MB123CD"),
            new Car(2, "BMW", "X5", 2019, "White", 65000, "BM456WH"),
            new Car(3, "Mercedes", "S-Class", 2021, "Silver", 90000, "MB789SL")
        };
        
        Car[] mercedesCars = getCarByBrend(cars, "Mercedes");
        System.out.println("Найдено машин Mercedes: " + mercedesCars.length);
    }
    
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend)) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend)) {
                result[index] = car;
                index++;
            }
        }
        
        return result;
    }
}
