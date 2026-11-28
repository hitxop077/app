package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Bv3FS {
    public static final String[] eszJ2B0a = {"System.out", "stdout", "sysout"};
    public static final AAnYcst aXYSYCVY = ivfTYNl();
    public static final MY3jR eLbhX59K = dUI84();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        Stderr,
        Stdout
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        DEBUG(0),
        INFO(1),
        WARN(2),
        ERROR(3);

        int levelInt;

        MY3jR(int i10) {
            this.levelInt = i10;
        }

        private int getLevelInt() {
            return this.levelInt;
        }
    }

    public static final void aXYSYCVY(String str) {
        zDWsfFRp().getClass();
    }

    public static MY3jR dUI84() {
        String property = System.getProperty("slf4j.internal.verbosity");
        if (property == null || property.isEmpty()) {
            return MY3jR.INFO;
        }
        if (property.equalsIgnoreCase("DEBUG")) {
            return MY3jR.DEBUG;
        }
        if (property.equalsIgnoreCase("ERROR")) {
            return MY3jR.ERROR;
        }
        return property.equalsIgnoreCase("WARN") ? MY3jR.WARN : MY3jR.INFO;
    }

    public static final void eLbhX59K(String str, Throwable th2) {
        zDWsfFRp().getClass();
        zDWsfFRp().getClass();
        th2.printStackTrace(zDWsfFRp());
    }

    public static void eszJ2B0a(String str) {
        if (oZ7qYn(MY3jR.DEBUG)) {
            zDWsfFRp().getClass();
        }
    }

    public static AAnYcst ivfTYNl() {
        String property = System.getProperty("slf4j.internal.report.stream");
        if (property == null || property.isEmpty()) {
            return AAnYcst.Stderr;
        }
        for (String str : eszJ2B0a) {
            if (str.equalsIgnoreCase(property)) {
                return AAnYcst.Stdout;
            }
        }
        return AAnYcst.Stderr;
    }

    public static boolean oZ7qYn(MY3jR mY3jR) {
        return mY3jR.levelInt >= eLbhX59K.levelInt;
    }

    public static void osx7Pl0E(String str) {
        if (oZ7qYn(MY3jR.INFO)) {
            zDWsfFRp().getClass();
        }
    }

    public static final void rjljd6i(String str) {
        if (oZ7qYn(MY3jR.WARN)) {
            zDWsfFRp().getClass();
        }
    }

    public static PrintStream zDWsfFRp() {
        return aXYSYCVY.ordinal() != 1 ? System.err : System.out;
    }
}
