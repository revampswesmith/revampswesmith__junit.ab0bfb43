public class FrameworkMethod {
    String testName;
    String name;
    Map<String, Test> annotations;

    public FrameworkMethod(String t, String n) {
        this.testName = t;
        this.name = n;
        this.annotations = null;
    }

    public Test getAnnotation(String name) {
        return annotations.get(name);
    }

    public List<Test> getAnnotations() {
        List<Test> r = new List<>();
        if (annotations == null) return r;
        for (String s : annotations) {
            r.add(annotations.get(s));
        }
        return r;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof FrameworkMethod)) return false;
        FrameworkMethod other = (FrameworkMethod) o;
        return Utils.obj_equals(testName, other.testName) && Utils.obj_equals(name, other.name) && annotations == other.annotations;
    }

    public String getTestName() {
        return testName;
    }

    public String getName() {
        return this.name;
    }
}