import org.sosy_lab.sv_benchmarks.Verifier;
import java.util.Iterator;
public class Main {

    public static void main(String[] args) {
//        testConstructor();
//        testDescribeChild();
//        testGetDescriptions();
        testGetDescription();
    }
    public static void testConstructor() {
        BlockJUnit4ClassRunnerOrig o = new BlockJUnit4ClassRunnerOrig();
        Verifier.assume(cex_harness(o));
        BlockJUnit4ClassRunnerNew n = new BlockJUnit4ClassRunnerNew();
        assert(check(o, n));
//        assert bcr.consistencyCheck();
    }

    public static void testDescribeChild() {
        BlockJUnit4ClassRunnerOrig o = nondetBlockJUnit4ClassRunnerOrig(1);
        BlockJUnit4ClassRunnerNew n = nondetBlockJUnit4ClassRunnerNew(1);
        Verifier.assume(check(o, n));
        FrameworkMethod v0 = nondetFrameworkMethod(0);
        boolean v1 = Verifier.nondetBoolean();
        Description r1 = o.describeChild(v0, v1);
        Verifier.assume(cex_harness(o));
        Description r2 = n.describeChild(v0, v1);
        assert(check(o, n));
        assert(Utils.obj_equals(r1, r2));
    }

    public static void testGetDescriptions() {
        BlockJUnit4ClassRunnerOrig o = nondetBlockJUnit4ClassRunnerOrig(1);
        BlockJUnit4ClassRunnerNew n = nondetBlockJUnit4ClassRunnerNew(1);
        Verifier.assume(check(o, n));
        List<Description> r1 = o.getDescriptions();
        Verifier.assume(cex_harness(o));
        List<Description> r2 = n.getDescriptions();
        assert(check(o, n));
        assert(Utils.obj_equals(r1, r2));
    }

    public static void testGetIntegrationDescs() {
        BlockJUnit4ClassRunnerOrig o = nondetBlockJUnit4ClassRunnerOrig(1);
        BlockJUnit4ClassRunnerNew n = nondetBlockJUnit4ClassRunnerNew(1);
        Verifier.assume(check(o, n));
        Set<Description> r1 = o.getIntegrationDescs();
        Verifier.assume(cex_harness(o));
        Set<Description> r2 = n.getIntegrationDescs();
        assert(check(o, n));
        assert(Utils.obj_equals(r1, r2));
    }

    public static void testGetDescription() {
        BlockJUnit4ClassRunnerOrig o = nondetBlockJUnit4ClassRunnerOrig(1);
        BlockJUnit4ClassRunnerNew n = nondetBlockJUnit4ClassRunnerNew(1);
        Verifier.assume(check(o, n));
        FrameworkMethod v0 = nondetFrameworkMethod(0);
        Description r1 = o.getDescription(v0);
        Verifier.assume(cex_harness(o));
        Description r2 = n.getDescription(v0);
        assert(check(o, n));
        assert(Utils.obj_equals(r1, r2));
    }

    public static Boolean genBool(boolean b) {
        return b;
    }


    public static boolean check(BlockJUnit4ClassRunnerOrig o, BlockJUnit4ClassRunnerNew n) {
        if (o.descriptions == null || n.fMethodDescriptions == null || n.integrationDescs == null)
            return false;
        if (o.descriptions.size() != n.fMethodDescriptions.size())
            return false;
        for(FrameworkMethod mtd : n.fMethodDescriptions) {
            Description d = n.fMethodDescriptions.get(mtd);
            if (!o.descriptions.contains(d) || !Utils.obj_equals(d.mtd, mtd))
                return false;
            if (d.isIntegration) {
                if (!n.integrationDescs.contains(d))
                    return false;}
        }
        for(Description d : n.integrationDescs) {
            if (!d.isIntegration)
                return false;
            if (!Utils.obj_equals(d, n.fMethodDescriptions.get(d.mtd)))
                return false;
        }
        return true;
    }

    public static FrameworkMethod nondetFrameworkMethod(int depth) {
        return new FrameworkMethod(nondetString(Verifier.nondetInt()), nondetString(Verifier.nondetInt()));
    }

    public static List<Description> nondetList_Description(int depth) {
        int i = 0;
        List<Description> r = new List<>();
        if (i < depth && Verifier.nondetBoolean()) {
            Description v0 = nondetDescription(depth);
            r.add(v0);
        }
        if (i < depth && Verifier.nondetBoolean()) {
            Description v0 = nondetDescription(depth);
            r.add(v0);
        }
        return r;
    }

    public static Set<Description> nondetSet_Description(int depth) {
        int i = 0;
        Set<Description> r = new Set<>();
        if (i < depth && Verifier.nondetBoolean()) {
            Description v0 = nondetDescription(depth);
            r.add(v0);
            i++;
        }
        if (i < depth && Verifier.nondetBoolean()) {
            Description v0 = nondetDescription(depth);
            r.add(v0);
        }
        i++;
        return r;
    }

    public static boolean cex_harness(BlockJUnit4ClassRunnerOrig o) {
        BlockJUnit4ClassRunnerNew n = nondetBlockJUnit4ClassRunnerNew(2);
        return check(o, n);
    }

    public static Map<FrameworkMethod, Description> nondetMap_FrameworkMethod_Description(int depth) {
        Map<FrameworkMethod, Description> r = new Map<>();
        int i = 0;
        if (i < depth && Verifier.nondetBoolean()) {
            i++;
            FrameworkMethod v0 = nondetFrameworkMethod(depth);
            Description v1 = nondetDescription(depth);
            r.put(v0, v1);
        }
        if (i < depth && Verifier.nondetBoolean()) {
            FrameworkMethod v0 = nondetFrameworkMethod(depth);
            Description v1 = nondetDescription(depth);
            r.put(v0, v1);
        }
        return r;
    }

    public static Test nondetTest(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        int v1 = Verifier.nondetInt();
        return new Test(v0, v1);
    }

    public static BlockJUnit4ClassRunnerNew nondetBlockJUnit4ClassRunnerNew(int depth) {
        Map<FrameworkMethod, Description> v0 = nondetMap_FrameworkMethod_Description(depth);
        Set<Description> v1 = nondetSet_Description(depth);
        return new BlockJUnit4ClassRunnerNew(v0, v1);
    }

    public static Description nondetDescription(int depth) {
        int i = 0;
        String v0 = nondetString(Verifier.nondetInt());
        List<Test> v1 = null;
        boolean v2 = Verifier.nondetBoolean();
        FrameworkMethod v3 = nondetFrameworkMethod(depth);
        return new Description(v0, v1, v2, v3);
    }

    public static BlockJUnit4ClassRunnerOrig nondetBlockJUnit4ClassRunnerOrig(int depth) {
        int i = 0;
        BlockJUnit4ClassRunnerOrig r = new BlockJUnit4ClassRunnerOrig();
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                FrameworkMethod v0 = nondetFrameworkMethod(depth);
                r.describeChild(v0, Verifier.nondetBoolean());
            }
            i++;
        }
        return r;
    }
    public static boolean equalObjs(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }
    public static String nondetString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

}