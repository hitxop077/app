package p119dr;

import java.util.GregorianCalendar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JmXmcSi {
    public static final byte[] aXYSYCVY = new byte[0];
    public static final int eszJ2B0a = -1;

    public static final int aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final byte[] eLbhX59K() {
        return aXYSYCVY;
    }

    public static final long eszJ2B0a(int i10, int i11, int i12, int i13, int i14, int i15) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(i10, i11 - 1, i12, i13, i14, i15);
        return gregorianCalendar.getTime().getTime();
    }
}
