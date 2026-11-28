package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class A7mylo {
    public static final Class aXYSYCVY;
    public static final boolean dUI84;
    public static final boolean eLbhX59K;
    public static final Unsafe eszJ2B0a;
    public static final AAnYcst ivfTYNl;
    public static final long oZ7qYn;
    public static final boolean osx7Pl0E;
    public static final boolean rjljd6i;
    public static final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public Unsafe eszJ2B0a;

        public AAnYcst(Unsafe unsafe) {
            this.eszJ2B0a = unsafe;
        }

        public abstract void aXYSYCVY(Object obj, long j10, byte b10);

        public abstract void dUI84(Object obj, long j10, boolean z10);

        public abstract void eLbhX59K(Object obj, long j10, double d10);

        public abstract double eszJ2B0a(Object obj, long j10);

        public final void ivfTYNl(Object obj, long j10, int i10) {
            this.eszJ2B0a.putInt(obj, j10, i10);
        }

        public final boolean oZ7qYn() {
            Unsafe unsafe = this.eszJ2B0a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                A7mylo.q1ORKN(th2);
                return false;
            }
        }

        public final void osx7Pl0E(Object obj, long j10, long j11) {
            this.eszJ2B0a.putLong(obj, j10, j11);
        }

        public final int q1ORKN(Object obj, long j10) {
            return this.eszJ2B0a.getInt(obj, j10);
        }

        public abstract boolean qLLw0g(Object obj, long j10);

        public abstract float rjljd6i(Object obj, long j10);

        public final long uTIfLNK0(Object obj, long j10) {
            return this.eszJ2B0a.getLong(obj, j10);
        }

        public abstract void zDWsfFRp(Object obj, long j10, float f10);

        public final boolean zPJpxWz() {
            Unsafe unsafe = this.eszJ2B0a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return A7mylo.wtGiK9b() != null;
            } catch (Throwable th2) {
                A7mylo.q1ORKN(th2);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public MY3jR(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void aXYSYCVY(Object obj, long j10, byte b10) {
            if (A7mylo.rjljd6i) {
                A7mylo.n84TFkA9(obj, j10, b10);
            } else {
                A7mylo.eImdmIyv(obj, j10, b10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void dUI84(Object obj, long j10, boolean z10) {
            if (A7mylo.rjljd6i) {
                A7mylo.qLLw0g(obj, j10, z10);
            } else {
                A7mylo.jAM6dcNA(obj, j10, z10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void eLbhX59K(Object obj, long j10, double d10) {
            osx7Pl0E(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final double eszJ2B0a(Object obj, long j10) {
            return Double.longBitsToDouble(uTIfLNK0(obj, j10));
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final boolean qLLw0g(Object obj, long j10) {
            return A7mylo.rjljd6i ? A7mylo.jdF33N(obj, j10) : A7mylo.gA0EO(obj, j10);
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final float rjljd6i(Object obj, long j10) {
            return Float.intBitsToFloat(q1ORKN(obj, j10));
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void zDWsfFRp(Object obj, long j10, float f10) {
            ivfTYNl(obj, j10, Float.floatToIntBits(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public RFQ3AA8(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void aXYSYCVY(Object obj, long j10, byte b10) {
            if (A7mylo.rjljd6i) {
                A7mylo.n84TFkA9(obj, j10, b10);
            } else {
                A7mylo.eImdmIyv(obj, j10, b10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void dUI84(Object obj, long j10, boolean z10) {
            if (A7mylo.rjljd6i) {
                A7mylo.qLLw0g(obj, j10, z10);
            } else {
                A7mylo.jAM6dcNA(obj, j10, z10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void eLbhX59K(Object obj, long j10, double d10) {
            osx7Pl0E(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final double eszJ2B0a(Object obj, long j10) {
            return Double.longBitsToDouble(uTIfLNK0(obj, j10));
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final boolean qLLw0g(Object obj, long j10) {
            return A7mylo.rjljd6i ? A7mylo.jdF33N(obj, j10) : A7mylo.gA0EO(obj, j10);
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final float rjljd6i(Object obj, long j10) {
            return Float.intBitsToFloat(q1ORKN(obj, j10));
        }

        @Override // com.google.android.gms.internal.measurement.A7mylo.AAnYcst
        public final void zDWsfFRp(Object obj, long j10, float f10) {
            ivfTYNl(obj, j10, Float.floatToIntBits(f10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    static {
        AAnYcst mY3jR;
        Unsafe unsafeMTWLV = mTWLV();
        eszJ2B0a = unsafeMTWLV;
        aXYSYCVY = SQB1Upd.eszJ2B0a();
        boolean zETQUrp = eTQUrp(Long.TYPE);
        eLbhX59K = zETQUrp;
        boolean zETQUrp2 = eTQUrp(Integer.TYPE);
        zDWsfFRp = zETQUrp2;
        if (unsafeMTWLV == null) {
            mY3jR = null;
        } else if (zETQUrp) {
            mY3jR = new RFQ3AA8(unsafeMTWLV);
        } else if (zETQUrp2) {
            mY3jR = new MY3jR(unsafeMTWLV);
        } else {
            mY3jR = null;
        }
        ivfTYNl = mY3jR;
        osx7Pl0E = mY3jR == null ? false : mY3jR.zPJpxWz();
        dUI84 = mY3jR == null ? false : mY3jR.oZ7qYn();
        oZ7qYn = yxejkub(byte[].class);
        yxejkub(boolean[].class);
        rtsRj(boolean[].class);
        yxejkub(int[].class);
        rtsRj(int[].class);
        yxejkub(long[].class);
        rtsRj(long[].class);
        yxejkub(float[].class);
        rtsRj(float[].class);
        yxejkub(double[].class);
        rtsRj(double[].class);
        yxejkub(Object[].class);
        rtsRj(Object[].class);
        Field fieldWtGiK9b = wtGiK9b();
        if (fieldWtGiK9b != null && mY3jR != null) {
            mY3jR.eszJ2B0a.objectFieldOffset(fieldWtGiK9b);
        }
        rjljd6i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Object aXYSYCVY(Class cls) {
        try {
            return eszJ2B0a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void bsO5Vo(Object obj, long j10, boolean z10) {
        ivfTYNl.dUI84(obj, j10, z10);
    }

    public static long c1pvtY(Object obj, long j10) {
        return ivfTYNl.uTIfLNK0(obj, j10);
    }

    public static void dUI84(Object obj, long j10, float f10) {
        ivfTYNl.zDWsfFRp(obj, j10, f10);
    }

    public static void eImdmIyv(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        oZ7qYn(obj, j11, ((255 & b10) << i10) | (oyaOvpOs(obj, j11) & (~(255 << i10))));
    }

    public static boolean eTQUrp(Class cls) {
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

    public static double eszJ2B0a(Object obj, long j10) {
        return ivfTYNl.eszJ2B0a(obj, j10);
    }

    public static boolean fk0tr(Object obj, long j10) {
        return ivfTYNl.qLLw0g(obj, j10);
    }

    public static /* synthetic */ boolean gA0EO(Object obj, long j10) {
        return ((byte) (oyaOvpOs(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3)))) != 0;
    }

    public static /* synthetic */ void jAM6dcNA(Object obj, long j10, boolean z10) {
        eImdmIyv(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static /* synthetic */ boolean jdF33N(Object obj, long j10) {
        return ((byte) (oyaOvpOs(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3)))) != 0;
    }

    public static boolean mK94T() {
        return osx7Pl0E;
    }

    public static Unsafe mTWLV() {
        try {
            return (Unsafe) AccessController.doPrivileged(new LcwHaE());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n84TFkA9(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iOyaOvpOs = oyaOvpOs(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        oZ7qYn(obj, j11, ((255 & b10) << i10) | (iOyaOvpOs & (~(255 << i10))));
    }

    public static Object nyeBEo(Object obj, long j10) {
        return ivfTYNl.eszJ2B0a.getObject(obj, j10);
    }

    public static void oZ7qYn(Object obj, long j10, int i10) {
        ivfTYNl.ivfTYNl(obj, j10, i10);
    }

    public static void osx7Pl0E(Object obj, long j10, double d10) {
        ivfTYNl.eLbhX59K(obj, j10, d10);
    }

    public static int oyaOvpOs(Object obj, long j10) {
        return ivfTYNl.q1ORKN(obj, j10);
    }

    public static /* synthetic */ void q1ORKN(Throwable th2) {
        Logger.getLogger(A7mylo.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: " + String.valueOf(th2));
    }

    public static /* synthetic */ void qLLw0g(Object obj, long j10, boolean z10) {
        n84TFkA9(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static void rjljd6i(Object obj, long j10, long j11) {
        ivfTYNl.osx7Pl0E(obj, j10, j11);
    }

    public static int rtsRj(Class cls) {
        if (dUI84) {
            return ivfTYNl.eszJ2B0a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static boolean sMxPLer() {
        return dUI84;
    }

    public static void uTIfLNK0(byte[] bArr, long j10, byte b10) {
        ivfTYNl.aXYSYCVY(bArr, oZ7qYn + j10, b10);
    }

    public static float uYRSwDm(Object obj, long j10) {
        return ivfTYNl.rjljd6i(obj, j10);
    }

    public static Field wtGiK9b() {
        Field fieldZDWsfFRp = zDWsfFRp(Buffer.class, "effectiveDirectAddress");
        if (fieldZDWsfFRp != null) {
            return fieldZDWsfFRp;
        }
        Field fieldZDWsfFRp2 = zDWsfFRp(Buffer.class, "address");
        if (fieldZDWsfFRp2 == null || fieldZDWsfFRp2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZDWsfFRp2;
    }

    public static int yxejkub(Class cls) {
        if (dUI84) {
            return ivfTYNl.eszJ2B0a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static Field zDWsfFRp(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zPJpxWz(Object obj, long j10, Object obj2) {
        ivfTYNl.eszJ2B0a.putObject(obj, j10, obj2);
    }
}
