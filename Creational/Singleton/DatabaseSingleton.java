class DatabaseSingleton {

    private static DatabaseSingleton DbInstance;

    // make Contructor Private
    private DatabaseSingleton() {
    }

    public static DatabaseSingleton getDBInstance() {
        if (DbInstance == null) {
            synchronized(DatabaseSingleton.class) {
                if (DbInstance == null) {
                    DbInstance = new DatabaseSingleton();
                }
            }
        }

        return DbInstance;
    }
}
