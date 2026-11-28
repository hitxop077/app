package wjvz9nzo;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {
    public static volatile Handler eLbhX59K;
    public static final char[] eszJ2B0a = "0123456789abcdef".toCharArray();
    public static final char[] aXYSYCVY = new char[64];

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void aXYSYCVY() {
        if (!oyaOvpOs()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean bsO5Vo(int i10, int i11) {
        return n84TFkA9(i10) && n84TFkA9(i11);
    }

    public static void c1pvtY(Runnable runnable) {
        q1ORKN().removeCallbacks(runnable);
    }

    public static Queue dUI84(int i10) {
        return new ArrayDeque(i10);
    }

    public static String eImdmIyv(byte[] bArr) {
        String strOsx7Pl0E;
        char[] cArr = aXYSYCVY;
        synchronized (cArr) {
            strOsx7Pl0E = osx7Pl0E(bArr, cArr);
        }
        return strOsx7Pl0E;
    }

    public static boolean eLbhX59K(m4vzy.MY3jR mY3jR, m4vzy.MY3jR mY3jR2) {
        if (mY3jR == null) {
            return mY3jR2 == null;
        }
        return mY3jR.m7KrVcu(mY3jR2);
    }

    public static void eszJ2B0a() {
        if (!rtsRj()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    public static boolean ivfTYNl(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int jAM6dcNA(boolean z10, int i10) {
        return mTWLV(z10 ? 1 : 0, i10);
    }

    public static int mTWLV(int i10, int i11) {
        return (i11 * 31) + i10;
    }

    public static boolean n84TFkA9(int i10) {
        return i10 > 0 || i10 == Integer.MIN_VALUE;
    }

    public static int oZ7qYn(int i10, int i11, Bitmap.Config config) {
        return i10 * i11 * zPJpxWz(config);
    }

    public static String osx7Pl0E(byte[] bArr, char[] cArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = b10 & UByte.MAX_VALUE;
            int i12 = i10 * 2;
            char[] cArr2 = eszJ2B0a;
            cArr[i12] = cArr2[i11 >>> 4];
            cArr[i12 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public static boolean oyaOvpOs() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static Handler q1ORKN() {
        if (eLbhX59K == null) {
            synchronized (Bv3FS.class) {
                try {
                    if (eLbhX59K == null) {
                        eLbhX59K = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eLbhX59K;
    }

    public static List qLLw0g(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static int rJCQt16(Object obj, int i10) {
        return mTWLV(obj == null ? 0 : obj.hashCode(), i10);
    }

    public static int rjljd6i(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static boolean rtsRj() {
        return !oyaOvpOs();
    }

    public static void sMxPLer(Runnable runnable) {
        q1ORKN().post(runnable);
    }

    public static int uTIfLNK0(float f10) {
        return uYRSwDm(f10, 17);
    }

    public static int uYRSwDm(float f10, int i10) {
        return mTWLV(Float.floatToIntBits(f10), i10);
    }

    public static int yxejkub(int i10) {
        return mTWLV(i10, 17);
    }

    public static boolean zDWsfFRp(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int zPJpxWz(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i10 = MY3jR.eszJ2B0a[config.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                return i10 != 4 ? 4 : 8;
            }
        }
        return i11;
    }
}
