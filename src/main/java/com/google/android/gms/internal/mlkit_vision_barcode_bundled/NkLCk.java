package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NkLCk {
    public static final Class aXYSYCVY;
    public static final long dUI84;
    public static final boolean eLbhX59K;
    public static final Unsafe eszJ2B0a;
    public static final boolean ivfTYNl;
    public static final boolean oZ7qYn;
    public static final boolean osx7Pl0E;
    public static final JYfojWs zDWsfFRp;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        JYfojWs jYfojWs;
        Unsafe unsafeQ1ORKN = q1ORKN();
        eszJ2B0a = unsafeQ1ORKN;
        int i10 = DrXCNOo9.eszJ2B0a;
        aXYSYCVY = Memory.class;
        Class cls = Long.TYPE;
        boolean zETQUrp = eTQUrp(cls);
        eLbhX59K = zETQUrp;
        Class cls2 = Integer.TYPE;
        boolean zETQUrp2 = eTQUrp(cls2);
        JYfojWs ieqQhX = null;
        if (unsafeQ1ORKN != null) {
            if (zETQUrp) {
                ieqQhX = new Rdh1Vb(unsafeQ1ORKN);
            } else if (zETQUrp2) {
                ieqQhX = new IeqQhX(unsafeQ1ORKN);
            }
        }
        zDWsfFRp = ieqQhX;
        if (ieqQhX == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = ieqQhX.eszJ2B0a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (aXYSYCVY() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th2) {
                uTIfLNK0(th2);
            }
        }
        ivfTYNl = z10;
        JYfojWs jYfojWs2 = zDWsfFRp;
        if (jYfojWs2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = jYfojWs2.eszJ2B0a.getClass();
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
                uTIfLNK0(th3);
                z11 = false;
            }
        }
        osx7Pl0E = z11;
        dUI84 = gA0EO(byte[].class);
        gA0EO(boolean[].class);
        eszJ2B0a(boolean[].class);
        gA0EO(int[].class);
        eszJ2B0a(int[].class);
        gA0EO(long[].class);
        eszJ2B0a(long[].class);
        gA0EO(float[].class);
        eszJ2B0a(float[].class);
        gA0EO(double[].class);
        eszJ2B0a(double[].class);
        gA0EO(Object[].class);
        eszJ2B0a(Object[].class);
        Field fieldAXYSYCVY = aXYSYCVY();
        if (fieldAXYSYCVY != null && (jYfojWs = zDWsfFRp) != null) {
            jYfojWs.eszJ2B0a.objectFieldOffset(fieldAXYSYCVY);
        }
        oZ7qYn = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Field aXYSYCVY() {
        int i10 = DrXCNOo9.eszJ2B0a;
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

    public static void bsO5Vo(Object obj, long j10, int i10) {
        zDWsfFRp.eszJ2B0a.putInt(obj, j10, i10);
    }

    public static void c1pvtY(Object obj, long j10, Object obj2) {
        zDWsfFRp.eszJ2B0a.putObject(obj, j10, obj2);
    }

    public static float dUI84(Object obj, long j10) {
        return zDWsfFRp.aXYSYCVY(obj, j10);
    }

    public static /* bridge */ /* synthetic */ boolean eImdmIyv(Object obj, long j10) {
        return ((byte) ((zDWsfFRp.eszJ2B0a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static Field eLbhX59K(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean eTQUrp(Class cls) {
        int i10 = DrXCNOo9.eszJ2B0a;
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

    public static int eszJ2B0a(Class cls) {
        if (osx7Pl0E) {
            return zDWsfFRp.eszJ2B0a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static int gA0EO(Class cls) {
        if (osx7Pl0E) {
            return zDWsfFRp.eszJ2B0a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void ivfTYNl(Object obj, long j10, byte b10) {
        JYfojWs jYfojWs = zDWsfFRp;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        jYfojWs.eszJ2B0a.putInt(obj, j11, ((255 & b10) << i10) | (jYfojWs.eszJ2B0a.getInt(obj, j11) & (~(255 << i10))));
    }

    public static void jAM6dcNA(Object obj, long j10, boolean z10) {
        zDWsfFRp.eLbhX59K(obj, j10, z10);
    }

    public static boolean jdF33N() {
        return ivfTYNl;
    }

    public static /* bridge */ /* synthetic */ boolean mK94T(Object obj, long j10) {
        return ((byte) ((zDWsfFRp.eszJ2B0a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static void n84TFkA9(Object obj, long j10, float f10) {
        zDWsfFRp.osx7Pl0E(obj, j10, f10);
    }

    public static boolean nyeBEo(Object obj, long j10) {
        return zDWsfFRp.dUI84(obj, j10);
    }

    public static int oZ7qYn(Object obj, long j10) {
        return zDWsfFRp.eszJ2B0a.getInt(obj, j10);
    }

    public static double osx7Pl0E(Object obj, long j10) {
        return zDWsfFRp.eszJ2B0a(obj, j10);
    }

    public static void oyaOvpOs(Object obj, long j10, double d10) {
        zDWsfFRp.ivfTYNl(obj, j10, d10);
    }

    public static Unsafe q1ORKN() {
        try {
            return (Unsafe) AccessController.doPrivileged(new LuF0Mbnr());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object qLLw0g(Object obj, long j10) {
        return zDWsfFRp.eszJ2B0a.getObject(obj, j10);
    }

    public static long rjljd6i(Object obj, long j10) {
        return zDWsfFRp.eszJ2B0a.getLong(obj, j10);
    }

    public static void rtsRj(byte[] bArr, long j10, byte b10) {
        zDWsfFRp.zDWsfFRp(bArr, dUI84 + j10, b10);
    }

    public static void sMxPLer(Object obj, long j10, long j11) {
        zDWsfFRp.eszJ2B0a.putLong(obj, j10, j11);
    }

    public static /* bridge */ /* synthetic */ void uTIfLNK0(Throwable th2) {
        Logger.getLogger(NkLCk.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    public static boolean wtGiK9b() {
        return osx7Pl0E;
    }

    public static void zDWsfFRp(Object obj, long j10, byte b10) {
        JYfojWs jYfojWs = zDWsfFRp;
        long j11 = (-4) & j10;
        int i10 = jYfojWs.eszJ2B0a.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        jYfojWs.eszJ2B0a.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    public static Object zPJpxWz(Class cls) {
        try {
            return eszJ2B0a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }
}
