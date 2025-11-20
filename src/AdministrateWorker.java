public class AdministrateWorker extends Employee{


        AdministrateWorker(String name, int age){
            super(name, age);
        }

        @Override
        public String works(){
            return "Administrate Worker " + name + "Manages documentations and administrative processes.";
        }


}
