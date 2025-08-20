/**
 * Implements the JUnit 4 standard test case class model, as defined by the
 * annotations in the org.junit package. Many users will never notice this
 * class: it is now the default test class runner, but it should have exactly
 * the same behavior as the old test class runner ({@code JUnit4ClassRunner}).
 *
 * BlockJUnit4ClassRunner has advantages for writers of custom JUnit runners
 * that are slight changes to the default behavior, however:
 *
 * <ul>
 * <li>It has a much simpler implementation based on {@link Statement}s,
 * allowing new operations to be inserted into the appropriate point in the
 * execution flow.
 *
 * <li>It is published, and extension and reuse are encouraged, whereas {@code
 * JUnit4ClassRunner} was in an internal package, and is now deprecated.
 * </ul>
 *
 * @since 4.5
 */
import java.util.Iterator;
public class BlockJUnit4ClassRunnerOrig {
    public List<Description> descriptions;

    public BlockJUnit4ClassRunnerOrig()  {
        descriptions = new List<>();
    }

    public void VOLT_BlockJUnit4ClassRunner(List<Description> descs) {
        this.descriptions = descs;
    }

    public Description describeChild(FrameworkMethod method, boolean isIntegration) {
        Description description = getDesc(method);
        if (description == null) {
            description = Description.createTestDescription(
                    method.getTestName(), method.getAnnotations(), isIntegration, method);
            descriptions.add(description);
        }

        return description;
    }

    public List<Description> getDescriptions() {
        List<Description> ds = new List<>();
        for (Description d : descriptions) {
            ds.add(d);
        }
        return ds;
    }

    private Description getDesc(FrameworkMethod method) {
        for(Description d : descriptions) {
            if (method.equals(d.mtd))
                return d;
        }
        return null;
    }

    public Description getDescription(FrameworkMethod method) {
        for(Description d : descriptions) {
            if (method.equals(d.mtd))
                return d;
        }
        return null;
    }

    public Set<Description> getIntegrationDescs() {
        Set<Description> integrationDescs = new Set<>();
        for(Description d : descriptions) {
            if (d.isIntegration)
                integrationDescs.add(d);
        }
        return integrationDescs;
    }

    protected String testName(FrameworkMethod method) {
        return method.getName();
    }

}
