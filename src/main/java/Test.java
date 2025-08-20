public class Test {
    private String name;
    int timeout;

    public Test(String name, int timeout) {
        this.name = name;
        this.timeout = timeout;
    }

    public String getName() {
        return this.name;
    }

//    public Class<? extends Throwable> expected() {
//        return this.cls;
//    }

    public long getTimeout() {
        return timeout;
    }
}