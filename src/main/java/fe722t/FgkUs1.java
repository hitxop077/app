package fe722t;

import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FgkUs1 {
    public static volatile boolean aXYSYCVY;
    public static final FgkUs1 eszJ2B0a = new FgkUs1();

    public static String aXYSYCVY() {
        StringBuilder sb2 = new StringBuilder(64);
        for (char c10 = 'A'; c10 < '['; c10 = (char) (c10 + 1)) {
            sb2.append(c10);
        }
        for (char c11 = 'a'; c11 < '{'; c11 = (char) (c11 + 1)) {
            sb2.append(c11);
        }
        for (char c12 = '0'; c12 < ':'; c12 = (char) (c12 + 1)) {
            sb2.append(c12);
        }
        sb2.append("-_");
        String string = sb2.toString();
        char[] cArr = new char[14];
        for (int i10 = 0; i10 < 14; i10++) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "o1ozA7wq687wz6".charAt(i10), 0, false, 6, (Object) null);
            cArr[i10] = iIndexOf$default >= 0 ? string.charAt((iIndexOf$default + 50) % 64) : "o1ozA7wq687wz6".charAt(i10);
        }
        return new String(cArr);
    }

    public final void eszJ2B0a() {
        if (aXYSYCVY) {
            return;
        }
        synchronized (this) {
            try {
                if (!aXYSYCVY) {
                    System.loadLibrary(aXYSYCVY());
                    aXYSYCVY = true;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
