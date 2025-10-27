public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Mercedes", "E-Class", 2018, "Black", 55000, "MB123CD"),
            new Car(2, "BMW", "X5", 2019, "White", 65000, "BM456WH"),
            new Car(3, "Mercedes", "S-Class", 2021, "Silver", 90000, "MB789SL"),
            new Car(4, "Lamborghini", "Aventador", 2015, "Yellow", 300000, "LM012AV"),
            new Car(5, "Mercedes", "GLE", 2016, "Blue", 70000, "MB345GL")
        };
        
        Car[] mercedesCars = getCarByBrend(cars, "Mercedes");
        System.out.println("Найдено машин Mercedes: " + mercedesCars.length);
        
        Car[] oldMercedesCars = getCarByBrendAndYearOperational(cars, "Mercedes", 5);
        System.out.println("Найдено машин Mercedes старше 5 лет: " + oldMercedesCars.length);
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
    
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = java.time.Year.now().getValue();
        int count = 0;
        
        for (Car car : cars) {
            if (car.getBrand().equals(brend) && (currentYear - car.getYear()) > years) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend) && (currentYear - car.getYear()) > years) {
                result[index] = car;
                index++;
            }
        }
        
        return result;
    }
}
