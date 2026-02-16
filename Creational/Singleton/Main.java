public class Main{

    public static void main(String[] args) {
        System.out.println("Singleton Design Pattern");

        DatabaseSingleton Dbinstance =  DatabaseSingleton.getDBInstance();
        System.out.println(Dbinstance);
        
        DatabaseSingleton DBInstance2 = DatabaseSingleton.getDBInstance();
        System.out.println(DBInstance2);
    }
}
