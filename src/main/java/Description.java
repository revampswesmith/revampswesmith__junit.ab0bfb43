public class Description {
    private String name;
    private List<Test> annotations;
    public boolean isIntegration;

    public FrameworkMethod mtd;


    public String getName() {
        return name;
    }
    public Description(String name, List<Test> annotations, boolean isIntegration, FrameworkMethod mtd) {
        this.name = name;
        this.annotations = null;
        this.isIntegration = isIntegration;
        this.mtd = mtd;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof Description)) return false;
        Description other = (Description) o;
        return Utils.obj_equals(name, other.name) && isIntegration == other.isIntegration && Utils.obj_equals(mtd, other.mtd)
                && annotations == other.annotations;
    }

    public static Description createTestDescription(String name, List<Test> annotations, boolean isIntegration, FrameworkMethod mtd) {
        return new Description(name, annotations, isIntegration, mtd);
    }
}