package p257ib;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AfGFIA {
    public static final int eszJ2B0a = Runtime.getRuntime().availableProcessors();

    public static final String aXYSYCVY(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static final int eszJ2B0a() {
        return eszJ2B0a;
    }
}
