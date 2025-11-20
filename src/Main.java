public class Main {

    public static void main(String[] args){

        System.out.println("This is a personel application");
        Teacher t1 = new Teacher("Ada Lovelace", 35);
        AdministrateWorker a1 = new AdministrateWorker("Bill Clinton", 40);

        System.out.println(t1.works());
        System.out.println(a1.works());
    }


}
