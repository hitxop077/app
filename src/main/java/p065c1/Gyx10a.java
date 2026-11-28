package p065c1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Gyx10a {
    public final NUIvmoc eszJ2B0a;

    public Gyx10a(NUIvmoc nUIvmoc) {
        this.eszJ2B0a = nUIvmoc;
    }

    public static void eLbhX59K(String str, StringBuilder sb2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append('\n');
        }
        sb2.append(str);
    }

    public static void zDWsfFRp(String[] strArr, StringBuilder sb2) {
        if (strArr != null) {
            for (String str : strArr) {
                eLbhX59K(str, sb2);
            }
        }
    }

    public final NUIvmoc aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public abstract String eszJ2B0a();

    public final String toString() {
        return eszJ2B0a();
    }
}
