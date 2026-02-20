package one.digitalinnovation.gof.singleton;

public class SigletonHolder {

    private static class InstanceHolder {
        public static SingletonHolder instance = new SingletonHolder();
    }

    private SigletonHolder(){
        super();
    }
    public static SingletonHolder getInstance() {
        return InstanceHolder.instance;
    }
}
