package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AjKBk {
    public static final long bsO5Vo;
    public static final boolean c1pvtY;
    public static final long jAM6dcNA;
    public static final long mTWLV;
    public static final long n84TFkA9;
    public static final long oyaOvpOs;
    public static final long q1ORKN;
    public static final long qLLw0g;
    public static final long rJCQt16;
    public static final long rjljd6i;
    public static final long rtsRj;
    public static final int sMxPLer;
    public static final long uTIfLNK0;
    public static final long uYRSwDm;
    public static final long yxejkub;
    public static final long zPJpxWz;
    public static final Logger eszJ2B0a = Logger.getLogger(AjKBk.class.getName());
    public static final Unsafe aXYSYCVY = fk0tr();
    public static final Class eLbhX59K = com.google.crypto.tink.shaded.protobuf.LNd998w.aXYSYCVY();
    public static final boolean zDWsfFRp = yxejkub(Long.TYPE);
    public static final boolean ivfTYNl = yxejkub(Integer.TYPE);
    public static final N1vNRFSd osx7Pl0E = jdF33N();
    public static final boolean dUI84 = gOqrBax();
    public static final boolean oZ7qYn = yiLiUsMh();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public AAnYcst(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public double dUI84(Object obj, long j10) {
            return Double.longBitsToDouble(qLLw0g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void eLbhX59K(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public byte ivfTYNl(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void mTWLV(Object obj, long j10, double d10) {
            rtsRj(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public float oZ7qYn(Object obj, long j10) {
            return Float.intBitsToFloat(rjljd6i(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public byte osx7Pl0E(Object obj, long j10) {
            return AjKBk.c1pvtY ? AjKBk.sMxPLer(obj, j10) : AjKBk.c1pvtY(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void rJCQt16(Object obj, long j10, float f10) {
            jAM6dcNA(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void uYRSwDm(Object obj, long j10, boolean z10) {
            if (AjKBk.c1pvtY) {
                AjKBk.f4bPf(obj, j10, z10);
            } else {
                AjKBk.myMyVU(obj, j10, z10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void yxejkub(Object obj, long j10, byte b10) {
            if (AjKBk.c1pvtY) {
                AjKBk.ydGaB1bU(obj, j10, b10);
            } else {
                AjKBk.aNB31q(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public boolean zDWsfFRp(Object obj, long j10) {
            return AjKBk.c1pvtY ? AjKBk.rtsRj(obj, j10) : AjKBk.oyaOvpOs(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public long zPJpxWz(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends N1vNRFSd {
        public LNd998w(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public double dUI84(Object obj, long j10) {
            return this.eszJ2B0a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void eLbhX59K(long j10, byte[] bArr, long j11, long j12) {
            this.eszJ2B0a.copyMemory((Object) null, j10, bArr, AjKBk.rjljd6i + j11, j12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public byte ivfTYNl(long j10) {
            return this.eszJ2B0a.getByte(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void mTWLV(Object obj, long j10, double d10) {
            this.eszJ2B0a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public float oZ7qYn(Object obj, long j10) {
            return this.eszJ2B0a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public byte osx7Pl0E(Object obj, long j10) {
            return this.eszJ2B0a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void rJCQt16(Object obj, long j10, float f10) {
            this.eszJ2B0a.putFloat(obj, j10, f10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void uYRSwDm(Object obj, long j10, boolean z10) {
            this.eszJ2B0a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void yxejkub(Object obj, long j10, byte b10) {
            this.eszJ2B0a.putByte(obj, j10, b10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public boolean zDWsfFRp(Object obj, long j10) {
            return this.eszJ2B0a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public long zPJpxWz(long j10) {
            return this.eszJ2B0a.getLong(j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd {
        public Unsafe eszJ2B0a;

        public N1vNRFSd(Unsafe unsafe) {
            this.eszJ2B0a = unsafe;
        }

        public final int aXYSYCVY(Class cls) {
            return this.eszJ2B0a.arrayIndexScale(cls);
        }

        public abstract double dUI84(Object obj, long j10);

        public abstract void eLbhX59K(long j10, byte[] bArr, long j11, long j12);

        public final int eszJ2B0a(Class cls) {
            return this.eszJ2B0a.arrayBaseOffset(cls);
        }

        public abstract byte ivfTYNl(long j10);

        public final void jAM6dcNA(Object obj, long j10, int i10) {
            this.eszJ2B0a.putInt(obj, j10, i10);
        }

        public abstract void mTWLV(Object obj, long j10, double d10);

        public abstract float oZ7qYn(Object obj, long j10);

        public abstract byte osx7Pl0E(Object obj, long j10);

        public final void oyaOvpOs(Object obj, long j10, Object obj2) {
            this.eszJ2B0a.putObject(obj, j10, obj2);
        }

        public final Object q1ORKN(Object obj, long j10) {
            return this.eszJ2B0a.getObject(obj, j10);
        }

        public final long qLLw0g(Object obj, long j10) {
            return this.eszJ2B0a.getLong(obj, j10);
        }

        public abstract void rJCQt16(Object obj, long j10, float f10);

        public final int rjljd6i(Object obj, long j10) {
            return this.eszJ2B0a.getInt(obj, j10);
        }

        public final void rtsRj(Object obj, long j10, long j11) {
            this.eszJ2B0a.putLong(obj, j10, j11);
        }

        public final long uTIfLNK0(Field field) {
            return this.eszJ2B0a.objectFieldOffset(field);
        }

        public abstract void uYRSwDm(Object obj, long j10, boolean z10);

        public abstract void yxejkub(Object obj, long j10, byte b10);

        public abstract boolean zDWsfFRp(Object obj, long j10);

        public abstract long zPJpxWz(long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends N1vNRFSd {
        public RFQ3AA8(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public double dUI84(Object obj, long j10) {
            return Double.longBitsToDouble(qLLw0g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void eLbhX59K(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public byte ivfTYNl(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void mTWLV(Object obj, long j10, double d10) {
            rtsRj(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public float oZ7qYn(Object obj, long j10) {
            return Float.intBitsToFloat(rjljd6i(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public byte osx7Pl0E(Object obj, long j10) {
            return AjKBk.c1pvtY ? AjKBk.sMxPLer(obj, j10) : AjKBk.c1pvtY(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void rJCQt16(Object obj, long j10, float f10) {
            jAM6dcNA(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void uYRSwDm(Object obj, long j10, boolean z10) {
            if (AjKBk.c1pvtY) {
                AjKBk.f4bPf(obj, j10, z10);
            } else {
                AjKBk.myMyVU(obj, j10, z10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public void yxejkub(Object obj, long j10, byte b10) {
            if (AjKBk.c1pvtY) {
                AjKBk.ydGaB1bU(obj, j10, b10);
            } else {
                AjKBk.aNB31q(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public boolean zDWsfFRp(Object obj, long j10) {
            return AjKBk.c1pvtY ? AjKBk.rtsRj(obj, j10) : AjKBk.oyaOvpOs(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AjKBk.N1vNRFSd
        public long zPJpxWz(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        long jQLLw0g = qLLw0g(byte[].class);
        rjljd6i = jQLLw0g;
        zPJpxWz = qLLw0g(boolean[].class);
        qLLw0g = q1ORKN(boolean[].class);
        q1ORKN = qLLw0g(int[].class);
        uTIfLNK0 = q1ORKN(int[].class);
        uYRSwDm = qLLw0g(long[].class);
        yxejkub = q1ORKN(long[].class);
        mTWLV = qLLw0g(float[].class);
        rJCQt16 = q1ORKN(float[].class);
        jAM6dcNA = qLLw0g(double[].class);
        rtsRj = q1ORKN(double[].class);
        oyaOvpOs = qLLw0g(Object[].class);
        n84TFkA9 = q1ORKN(Object[].class);
        bsO5Vo = rJCQt16(uTIfLNK0());
        sMxPLer = (int) (jQLLw0g & 7);
        c1pvtY = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void aNB31q(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m7KrVcu(obj, j11, ((255 & b10) << i10) | (eTQUrp(obj, j11) & (~(255 << i10))));
    }

    public static byte bsO5Vo(byte[] bArr, long j10) {
        return osx7Pl0E.osx7Pl0E(bArr, rjljd6i + j10);
    }

    public static byte c1pvtY(Object obj, long j10) {
        return (byte) ((eTQUrp(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static long ceTXybVl(Field field) {
        return osx7Pl0E.uTIfLNK0(field);
    }

    public static void d3penA(Object obj, long j10, boolean z10) {
        osx7Pl0E.uYRSwDm(obj, j10, z10);
    }

    public static double eImdmIyv(Object obj, long j10) {
        return osx7Pl0E.dUI84(obj, j10);
    }

    public static int eTQUrp(Object obj, long j10) {
        return osx7Pl0E.rjljd6i(obj, j10);
    }

    public static boolean egsKh() {
        return dUI84;
    }

    public static void f4bPf(Object obj, long j10, boolean z10) {
        ydGaB1bU(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static void fIz14cTt(Object obj, long j10, double d10) {
        osx7Pl0E.mTWLV(obj, j10, d10);
    }

    public static Unsafe fk0tr() {
        try {
            return (Unsafe) AccessController.doPrivileged(new MY3jR());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object gA0EO(Object obj, long j10) {
        return osx7Pl0E.q1ORKN(obj, j10);
    }

    public static boolean gOqrBax() {
        Unsafe unsafe = aXYSYCVY;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (uTIfLNK0() == null) {
                return false;
            }
            if (com.google.crypto.tink.shaded.protobuf.LNd998w.eLbhX59K()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th2) {
            eszJ2B0a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
            return false;
        }
    }

    public static void hOK23P5(Object obj, long j10, Object obj2) {
        osx7Pl0E.oyaOvpOs(obj, j10, obj2);
    }

    public static boolean jAM6dcNA(Object obj, long j10) {
        return osx7Pl0E.zDWsfFRp(obj, j10);
    }

    public static N1vNRFSd jdF33N() {
        Unsafe unsafe = aXYSYCVY;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.crypto.tink.shaded.protobuf.LNd998w.eLbhX59K()) {
            return new LNd998w(unsafe);
        }
        if (zDWsfFRp) {
            return new RFQ3AA8(unsafe);
        }
        if (ivfTYNl) {
            return new AAnYcst(unsafe);
        }
        return null;
    }

    public static void m7KrVcu(Object obj, long j10, int i10) {
        osx7Pl0E.jAM6dcNA(obj, j10, i10);
    }

    public static float mK94T(Object obj, long j10) {
        return osx7Pl0E.oZ7qYn(obj, j10);
    }

    public static Field mTWLV(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void myMyVU(Object obj, long j10, boolean z10) {
        aNB31q(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static byte n84TFkA9(long j10) {
        return osx7Pl0E.ivfTYNl(j10);
    }

    public static long nyeBEo(long j10) {
        return osx7Pl0E.zPJpxWz(j10);
    }

    public static boolean oyaOvpOs(Object obj, long j10) {
        return c1pvtY(obj, j10) != 0;
    }

    public static int q1ORKN(Class cls) {
        if (oZ7qYn) {
            return osx7Pl0E.aXYSYCVY(cls);
        }
        return -1;
    }

    public static int qLLw0g(Class cls) {
        if (oZ7qYn) {
            return osx7Pl0E.eszJ2B0a(cls);
        }
        return -1;
    }

    public static long rJCQt16(Field field) {
        N1vNRFSd n1vNRFSd;
        if (field == null || (n1vNRFSd = osx7Pl0E) == null) {
            return -1L;
        }
        return n1vNRFSd.uTIfLNK0(field);
    }

    public static long rjljd6i(ByteBuffer byteBuffer) {
        return osx7Pl0E.qLLw0g(byteBuffer, bsO5Vo);
    }

    public static void rrOpSI(Object obj, long j10, long j11) {
        osx7Pl0E.rtsRj(obj, j10, j11);
    }

    public static boolean rtsRj(Object obj, long j10) {
        return sMxPLer(obj, j10) != 0;
    }

    public static byte sMxPLer(Object obj, long j10) {
        return (byte) ((eTQUrp(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static void sVizei(Object obj, long j10, float f10) {
        osx7Pl0E.rJCQt16(obj, j10, f10);
    }

    public static void sgXstV(byte[] bArr, long j10, byte b10) {
        osx7Pl0E.yxejkub(bArr, rjljd6i + j10, b10);
    }

    public static Field uTIfLNK0() {
        Field fieldMTWLV;
        if (com.google.crypto.tink.shaded.protobuf.LNd998w.eLbhX59K() && (fieldMTWLV = mTWLV(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldMTWLV;
        }
        Field fieldMTWLV2 = mTWLV(Buffer.class, "address");
        if (fieldMTWLV2 == null || fieldMTWLV2.getType() != Long.TYPE) {
            return null;
        }
        return fieldMTWLV2;
    }

    public static void uYRSwDm(long j10, byte[] bArr, long j11, long j12) {
        osx7Pl0E.eLbhX59K(j10, bArr, j11, j12);
    }

    public static long wtGiK9b(Object obj, long j10) {
        return osx7Pl0E.qLLw0g(obj, j10);
    }

    public static void ydGaB1bU(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iETQUrp = eTQUrp(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        m7KrVcu(obj, j11, ((255 & b10) << i10) | (iETQUrp & (~(255 << i10))));
    }

    public static boolean yiLiUsMh() {
        Unsafe unsafe = aXYSYCVY;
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
            if (com.google.crypto.tink.shaded.protobuf.LNd998w.eLbhX59K()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th2) {
            eszJ2B0a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
            return false;
        }
    }

    public static boolean yxejkub(Class cls) {
        if (!com.google.crypto.tink.shaded.protobuf.LNd998w.eLbhX59K()) {
            return false;
        }
        try {
            Class cls2 = eLbhX59K;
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

    public static boolean z3luKc() {
        return oZ7qYn;
    }

    public static Object zPJpxWz(Class cls) {
        try {
            return aXYSYCVY.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }
}
