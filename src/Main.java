public class Main {
    public static void main(String[] args) {
        //        Vehicle[] vehicles = {new Car("Ford", 400, "1", 4500), new Motorcycle("Honda", 500), new Truck("Brand", 50)};
//
//        for (Vehicle v : vehicles)
//            v.Move();
//
//        Car car1 = new Car("Ford", 350);
//        Car car2 = new Car("Ford", 350);
//
//        if (car1.equals(car2))
//            System.out.println("Masinile au aceleasi caracteristici!");
//        else
//            System.out.println("Masinile nu au aceleasi caracteristici!");


        Car car1 = new Car("Ford", 350, "10", 5000, false);

        car1.setRented(true);
        try{
            car1.rent();
        }catch (Exception e){
            //System.out.println("Vehiculul este deja inchiriat!");
            System.out.println(e.getMessage()); //sa afiseze mesajul erorii
        }finally { //finally se va executa mereu, fie ca avem exceptii, fie ca nu avem
            System.out.println("se executa intotdeauna");
            //o inchidere de conexiune, care poate nu se inchide uneori in catch
        }
    }
}
