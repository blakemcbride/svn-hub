import org.kissweb.KissTasks;

import static org.kissweb.BuildUtils.*;

/**
 * The build tasks of this application.  The usual ones are inherited from KissTasks.
 * <br><br>
 * To add a task, add a public method with no parameters.  A task named abcDef is run with "bld abc-def".
 * To change a task, override it.
 */
public class Tasks extends KissTasks {

    /**
     * The base of this application's development port block.  Give each Kiss
     * application a unique base and they can all run in development mode at
     * the same time without port clashes.
     */
    private static final int portBase = 8300;

    /**
     * Main entry point for the build system.
     *
     * @param args the arguments to the program
     * @throws Exception if the build system fails
     */
    public static void main(String[] args) throws Exception {
        new Tasks().run(args, portBase);
    }

    /**
     * The database drivers this application needs.  Remove those it does not.
     */
    @Override
    protected void databaseDrivers(ForeignDependencies dep) {
        postgresql(dep);
        sqlite(dep);
        sqlServer(dep);
        oracle(dep);
    }

    /**
     * The libraries this application needs in addition to those of Kiss.
     */
    @Override
    protected void applicationDependencies(ForeignDependencies dep) {
        //  dep.add(LIBS, "https://repo1.maven.org/maven2/org/jline/jline/3.26.3/jline-3.26.3.jar");
    }

    /**
     * The libraries this application needs that are kept in the libs directory.
     */
    @Override
    protected void applicationLocalDependencies(LocalDependencies dep) {
        // SVNKit (pure-Java Subversion) + its runtime deps.  Used by the
        // SvnHub backend services for repository browse/history/diff/admin/merge.
        dep.add(LIBS, "svnkit-1.10.11.jar");
        dep.add(LIBS, "sqljet-1.1.13.jar");
        dep.add(LIBS, "sequence-library-1.0.4.jar");
        dep.add(LIBS, "antlr-runtime-3.5.2.jar");
        dep.add(LIBS, "lz4-java-1.8.0.jar");   // SVNKit needs net.jpountz.lz4 to read FSFS data
    }
}
