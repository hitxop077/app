package com.google.android.gms.internal.icing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OTtpwH {
    public static final Class aXYSYCVY;
    public static final boolean dUI84;
    public static final boolean eLbhX59K;
    public static final Unsafe eszJ2B0a;
    public static final UhFXwfhx ivfTYNl;
    public static final long oZ7qYn;
    public static final boolean osx7Pl0E;
    public static final boolean rjljd6i;
    public static final boolean zDWsfFRp;

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    static {
        Unsafe unsafe;
        boolean z10;
        Unsafe unsafe2;
        boolean z11;
        UhFXwfhx uhFXwfhx;
        Unsafe unsafeN84TFkA9 = n84TFkA9();
        eszJ2B0a = unsafeN84TFkA9;
        aXYSYCVY = PGzD6265.eszJ2B0a();
        Class cls = Long.TYPE;
        boolean zBsO5Vo = bsO5Vo(cls);
        eLbhX59K = zBsO5Vo;
        Class cls2 = Integer.TYPE;
        boolean zBsO5Vo2 = bsO5Vo(cls2);
        zDWsfFRp = zBsO5Vo2;
        UhFXwfhx wl27nX2 = null;
        if (unsafeN84TFkA9 != null) {
            if (zBsO5Vo) {
                wl27nX2 = new Sk4GIh(unsafeN84TFkA9);
            } else if (zBsO5Vo2) {
                wl27nX2 = new Wl27nX2(unsafeN84TFkA9);
            }
        }
        ivfTYNl = wl27nX2;
        if (wl27nX2 == null || (unsafe = wl27nX2.eszJ2B0a) == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = unsafe.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (aXYSYCVY() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th2) {
                sMxPLer(th2);
            }
        }
        osx7Pl0E = z10;
        UhFXwfhx uhFXwfhx2 = ivfTYNl;
        if (uhFXwfhx2 == null || (unsafe2 = uhFXwfhx2.eszJ2B0a) == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = unsafe2.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z11 = true;
            } catch (Throwable th3) {
                sMxPLer(th3);
                z11 = false;
            }
        }
        dUI84 = z11;
        oZ7qYn = nyeBEo(byte[].class);
        nyeBEo(boolean[].class);
        eszJ2B0a(boolean[].class);
        nyeBEo(int[].class);
        eszJ2B0a(int[].class);
        nyeBEo(long[].class);
        eszJ2B0a(long[].class);
        nyeBEo(float[].class);
        eszJ2B0a(float[].class);
        nyeBEo(double[].class);
        eszJ2B0a(double[].class);
        nyeBEo(Object[].class);
        eszJ2B0a(Object[].class);
        Field fieldAXYSYCVY = aXYSYCVY();
        if (fieldAXYSYCVY != null && (uhFXwfhx = ivfTYNl) != null) {
            uhFXwfhx.dUI84(fieldAXYSYCVY);
        }
        rjljd6i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Field aXYSYCVY() {
        int i10 = PGzD6265.eszJ2B0a;
        Field fieldELbhX59K = eLbhX59K(Buffer.class, "effectiveDirectAddress");
        if (fieldELbhX59K != null) {
            return fieldELbhX59K;
        }
        Field fieldELbhX59K2 = eLbhX59K(Buffer.class, "address");
        if (fieldELbhX59K2 == null || fieldELbhX59K2.getType() != Long.TYPE) {
            return null;
        }
        return fieldELbhX59K2;
    }

    public static boolean bsO5Vo(Class cls) {
        int i10 = PGzD6265.eszJ2B0a;
        try {
            Class cls2 = aXYSYCVY;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean c1pvtY(Object obj, long j10) {
        return ((byte) ((ivfTYNl.zPJpxWz(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static boolean dUI84() {
        return osx7Pl0E;
    }

    public static /* synthetic */ boolean eImdmIyv(Object obj, long j10) {
        return ((byte) ((ivfTYNl.zPJpxWz(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static Field eLbhX59K(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int eszJ2B0a(Class cls) {
        if (dUI84) {
            return ivfTYNl.rjljd6i(cls);
        }
        return -1;
    }

    public static void ivfTYNl(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        UhFXwfhx uhFXwfhx = ivfTYNl;
        int i10 = (((int) j10) & 3) << 3;
        uhFXwfhx.qLLw0g(obj, j11, ((255 & b10) << i10) | (uhFXwfhx.zPJpxWz(obj, j11) & (~(255 << i10))));
    }

    public static void jAM6dcNA(Object obj, long j10, double d10) {
        ivfTYNl.osx7Pl0E(obj, j10, d10);
    }

    public static void mTWLV(Object obj, long j10, float f10) {
        ivfTYNl.zDWsfFRp(obj, j10, f10);
    }

    public static Unsafe n84TFkA9() {
        try {
            return (Unsafe) AccessController.doPrivileged(new IGWlX());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int nyeBEo(Class cls) {
        if (dUI84) {
            return ivfTYNl.oZ7qYn(cls);
        }
        return -1;
    }

    public static Object oZ7qYn(Class cls) {
        try {
            return eszJ2B0a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static boolean osx7Pl0E() {
        return dUI84;
    }

    public static void oyaOvpOs(Object obj, long j10, Object obj2) {
        ivfTYNl.yxejkub(obj, j10, obj2);
    }

    public static void q1ORKN(Object obj, long j10, long j11) {
        ivfTYNl.uTIfLNK0(obj, j10, j11);
    }

    public static long qLLw0g(Object obj, long j10) {
        return ivfTYNl.q1ORKN(obj, j10);
    }

    public static double rJCQt16(Object obj, long j10) {
        return ivfTYNl.ivfTYNl(obj, j10);
    }

    public static int rjljd6i(Object obj, long j10) {
        return ivfTYNl.zPJpxWz(obj, j10);
    }

    public static Object rtsRj(Object obj, long j10) {
        return ivfTYNl.uYRSwDm(obj, j10);
    }

    public static /* synthetic */ void sMxPLer(Throwable th2) {
        Logger logger = Logger.getLogger(OTtpwH.class.getName());
        Level level = Level.WARNING;
        String strValueOf = String.valueOf(th2);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 71);
        sb2.append("platform method missing - proto runtime falling back to safer methods: ");
        sb2.append(strValueOf);
        logger.logp(level, "com.google.protobuf.UnsafeUtil", "logMissingMethod", sb2.toString());
    }

    public static boolean uTIfLNK0(Object obj, long j10) {
        return ivfTYNl.eszJ2B0a(obj, j10);
    }

    public static void uYRSwDm(Object obj, long j10, boolean z10) {
        ivfTYNl.aXYSYCVY(obj, j10, z10);
    }

    public static float yxejkub(Object obj, long j10) {
        return ivfTYNl.eLbhX59K(obj, j10);
    }

    public static void zDWsfFRp(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        UhFXwfhx uhFXwfhx = ivfTYNl;
        int iZPJpxWz = uhFXwfhx.zPJpxWz(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        uhFXwfhx.qLLw0g(obj, j11, ((255 & b10) << i10) | (iZPJpxWz & (~(255 << i10))));
    }

    public static void zPJpxWz(Object obj, long j10, int i10) {
        ivfTYNl.qLLw0g(obj, j10, i10);
    }
}
