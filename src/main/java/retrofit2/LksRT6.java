package retrofit2;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LksRT6 {
    public static final RkdvoZ aXYSYCVY;
    public static final RFQ3AA8 eLbhX59K;
    public static final Executor eszJ2B0a;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            eszJ2B0a = null;
            aXYSYCVY = new RkdvoZ();
            eLbhX59K = new RFQ3AA8();
        } else if (property.equals("Dalvik")) {
            eszJ2B0a = new MY3jR();
            aXYSYCVY = new RkdvoZ.MY3jR();
            eLbhX59K = new RFQ3AA8.MY3jR();
        } else {
            eszJ2B0a = null;
            aXYSYCVY = new RkdvoZ.AAnYcst();
            eLbhX59K = new RFQ3AA8.MY3jR();
        }
    }
}
