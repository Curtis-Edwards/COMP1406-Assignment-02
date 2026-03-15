public class AutoParkSellingTestProgram {
    public static void main(String[] args){
        AutoPark park1 = createPark1();
        System.out.println(park1.getName() + "'s Starting Stock is:");
        park1.displayItems();
        System.out.println();

        park1.sellItems(0, 1); //$35000.0
        park1.sellItems(0, 2); //$70000.0
        park1.sellItems(0, 1); //$35000.0
        park1.sellItems(3, 5); //$105000.0
        park1.sellItems(3, 5); //$105000.0
        park1.sellItems(7, 9); //$171000.0
        park1.sellItems(0, 1); //$35000.0
        park1.sellItems(7, 2); //$0.0  (not enough stock)
        park1.sellItems(8, 3); //$1170.0
        //Total revenue:             $557,170.00

        //uncomment and try the following
        park1.sellItems();

        System.out.println(park1.getName() + "'s Ending Stock is:");
        park1.displayItems();
        System.out.println();
        System.out.println(park1.getName() + "'s total revenue was: $" + String.format("%,.2f", park1.getRevenue()));


        AutoPark park2 = createPark2();
        System.out.println("\n\n"+ park2.getName() + "'s Starting Stock Is:");
        park2.displayItems();
        System.out.println();

        park2.sellItems(2, 1); //$35000.0
        park2.sellItems(0, 2); //$40000.0
        park2.sellItems(0, 1); //$20000.0
        park2.sellItems(3, 5); //$60000.0
        park2.sellItems(2, 10); //$0.0 (not enough stock)
        park2.sellItems(7, 9); //$171000.0
        park2.sellItems(9, 2); //$700.0
        park2.sellItems(7, 2); //$0.0 (not enough stock)
        //Total revenue:             $326,700.00

        //uncomment and try the following
        park2.sellItems();

        System.out.println(park2.getName() + "'s Ending Stock Is:");
        park2.displayItems();
        System.out.println();
        System.out.println(park2.getName() + "'s total revenue was: $" + String.format("%,.2f", park2.getRevenue()));

    }

    public static AutoPark createPark1() {
        AutoPark park1 = new AutoPark("Car-nival Parking Paradise");
        Sedan s1 = new Sedan("Hyundai", "Sonata", "Black", 2020, 35000, 10);
        Sedan s2 = new Sedan("BMW", "3 Series", "White", 2022, 42000, 10);
        park1.addItem(s1);
        park1.addItem(s2);
        SUV suv1 = new SUV("Chevy", "Trailblazer", "Red", 2021, true,32000,10);
        SUV suv2 = new SUV("Jeep", "Grand Cherokee", "Green", 2018, false,21000,10);
        park1.addItem(suv1);
        park1.addItem(suv2);
        Truck t1 = new Truck("Toyota", "Tacoma", 2019, "goods",true,28000,10);
        Truck t2 = new Truck("Ford", "Ranger", 2022, "equipment",false,30000,10);
        park1.addItem(t1);
        park1.addItem(t2);
        Minivan v1 = new Minivan("Ford", "Transit", 2020, "goods",true,22000,10);
        Minivan v2 = new Minivan("Ram", "ProMaster", 2019, "equipment",false,19000,10);
        park1.addItem(v1);
        park1.addItem(v2);
        Tire tire1 = new Tire(10,30,true,390, 20);
        Tire tire2 = new Tire(12,35,false,320,20);
        park1.addItem(tire1);
        park1.addItem(tire2);
        return park1;
    }


    public static AutoPark createPark2() {
        AutoPark park2 = new AutoPark("VroomVille Vehicle Haven");
        Sedan s1 = new Sedan("Honda", "Accord", "White", 2019, 20000, 10);
        Sedan s2 = new Sedan("Toyota", "Camry", "Gray", 2022, 32000, 10);
        park2.addItem(s1);
        park2.addItem(s2);
        SUV suv1 = new SUV("Ford", "Explorer", "Blue", 2020, true,35000,10);
        SUV suv2 = new SUV("Dodge", "Journey", "Red", 2015, false,12000,10);
        park2.addItem(suv1);
        park2.addItem(suv2);
        Truck t1 = new Truck("RAM", "1500", 2022, "goods",true,55000,10);
        Truck t2 = new Truck("Nissan", "Frontier", 2016, "equipment",false,23000,10);
        park2.addItem(t1);
        park2.addItem(t2);
        Minivan v1 = new Minivan("Mercedes-Benz", "Sprinter", 2021, "goods",true,65000,10);
        Minivan v2 = new Minivan("Chevrolet", "Express", 2018, "equipment",false,19000,10);
        park2.addItem(v1);
        park2.addItem(v2);
        Tire tire1 = new Tire(12,35,true,400, 20);
        Tire tire2 = new Tire(8,45,false,350,20);
        park2.addItem(tire1);
        park2.addItem(tire2);
        return park2;
    }
}
