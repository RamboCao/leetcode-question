package star.leetcode.editor.demo;

/**
 * @author Caolp
 */
public class DoubleCheckLock {

    private static volatile DoubleCheckLock instance = null;

    private static DoubleCheckLock instanceLocked = null;

    public static DoubleCheckLock getInstance() {
        if (instance == null){
            synchronized(DoubleCheckLock.class){
                if (instance == null){
                    instance = new DoubleCheckLock();
                }
            }
        }
        return instance;
    }

    public static synchronized DoubleCheckLock getInstanceLocked(){
        if (instanceLocked == null){
            return new DoubleCheckLock();
        }
        return instanceLocked;
    }

    public static void main(String[] args) {

    }

}
