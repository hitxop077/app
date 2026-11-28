package coil.util;

import android.graphics.Bitmap;
import android.os.Build;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[l2hxr7s.W7Cnq5.values().length];
            try {
                iArr[l2hxr7s.W7Cnq5.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l2hxr7s.W7Cnq5.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    public static final float eLbhX59K(l2hxr7s.RFQ3AA8 rfq3aa8, l2hxr7s.W7Cnq5 w7Cnq5) {
        if (rfq3aa8 instanceof l2hxr7s.RFQ3AA8.MY3jR) {
            return ((l2hxr7s.RFQ3AA8.MY3jR) rfq3aa8).eszJ2B0a;
        }
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return Float.MIN_VALUE;
        }
        if (i10 == 2) {
            return Float.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final long eszJ2B0a(p090cr.W7Cnq5 w7Cnq5, p090cr.GU39Hcg gU39Hcg, long j10, long j11) {
        if (gU39Hcg.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte b10 = gU39Hcg.getByte(0);
        long size = j11 - ((long) gU39Hcg.size());
        long j12 = j10;
        while (j12 < size) {
            p090cr.W7Cnq5 w7Cnq6 = w7Cnq5;
            long jHdY4U1I = w7Cnq6.hdY4U1I(b10, j12, size);
            if (jHdY4U1I == -1 || w7Cnq6.vBYu1(jHdY4U1I, gU39Hcg)) {
                return jHdY4U1I;
            }
            j12 = jHdY4U1I + 1;
            w7Cnq5 = w7Cnq6;
        }
        return -1L;
    }

    public static final Bitmap.Config zDWsfFRp(Bitmap.Config config) {
        return (config == null || aXYSYCVY(config)) ? Bitmap.Config.ARGB_8888 : config;
    }
}
