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
public class BlockJUnit4ClassRunnerNew  {
    public Map<FrameworkMethod, Description> fMethodDescriptions;
    public Set<Description> integrationDescs;

    public BlockJUnit4ClassRunnerNew()  {
        this.fMethodDescriptions = new Map<>();
        this.integrationDescs = new Set<>();
    }

    public void VOLT_BlockJUnit4ClassRunnerNew(Map<FrameworkMethod, Description>  mtdDescs, Set<Description> integDescs) {
        this.fMethodDescriptions = mtdDescs;
        this.integrationDescs = integDescs;
    }

    public BlockJUnit4ClassRunnerNew(Map<FrameworkMethod, Description>  v0, Set<Description> v1) {
        this.fMethodDescriptions = v0;
        this.integrationDescs = v1;
    }


    public Description describeChild(FrameworkMethod method, boolean isIntegration) {
        Description description = fMethodDescriptions.get(method);

        if (description == null) {
            description = Description.createTestDescription(
                    method.getTestName(), method.getAnnotations(), isIntegration, method);
            fMethodDescriptions.put(method, description);
        }
        if (description.isIntegration) {
            integrationDescs.add(description);
        }

        return this.fMethodDescriptions.get(method);
    }

    public List<Description> getDescriptions() {
        List<Description> descriptions = new List<>();
        for (FrameworkMethod m : fMethodDescriptions) {
            Description d = fMethodDescriptions.get(m);
            descriptions.add(d);
        }
        return descriptions;
    }

    public Description getDescription(FrameworkMethod method) {
        return fMethodDescriptions.get(method);
    }

    public Set<Description> getIntegrationDescs() {
        return integrationDescs;
    }


    protected String testName(FrameworkMethod method) {
        return method.getName();
    }

}
