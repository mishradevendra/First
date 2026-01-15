package MyProject;

public class Singleton {
    private static volatile Singleton instance;  // volatile ensures visibility

    private Singleton() {}  // Private constructor

    public static Singleton getInstance() {
        if (instance == null) {  // First check (no lock)
            synchronized (Singleton.class) {
                if (instance == null) {  // Second check (double-checked)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
