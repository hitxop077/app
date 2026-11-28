package C5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class NUIvmoc {
    public static int aXYSYCVY = 0;
    public static String dUI84 = "";
    public static long eLbhX59K = 0;
    public static int eszJ2B0a = 0;
    public static long ivfTYNl = 0;
    public static String oZ7qYn = "";
    public static String osx7Pl0E = "";
    public static long zDWsfFRp;

    public static void aXYSYCVY(String responseCode) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        osx7Pl0E = responseCode;
    }

    public static void dUI84() {
        eLbhX59K = System.currentTimeMillis();
        eszJ2B0a = 0;
        aXYSYCVY = 0;
        osx7Pl0E = "";
        dUI84 = "";
        oZ7qYn = "";
    }

    public static void eLbhX59K() {
        eszJ2B0a++;
    }

    public static void eszJ2B0a() {
        ivfTYNl = System.currentTimeMillis() - zDWsfFRp;
    }

    public static void ivfTYNl() {
        aXYSYCVY++;
    }

    public static void osx7Pl0E(String responseCode) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        dUI84 = responseCode;
    }

    public static void zDWsfFRp(String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        oZ7qYn = oZ7qYn + rootPath;
    }
}
