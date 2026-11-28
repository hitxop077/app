package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: loaded from: classes.dex */
public abstract class ZIAa4n {
    public static final int bsO5Vo;
    public static final long jAM6dcNA;
    public static final long mTWLV;
    public static final long n84TFkA9;
    public static final long oZ7qYn;
    public static final long oyaOvpOs;
    public static final long q1ORKN;
    public static final long qLLw0g;
    public static final long rJCQt16;
    public static final long rjljd6i;
    public static final long rtsRj;
    public static final boolean sMxPLer;
    public static final long uTIfLNK0;
    public static final long uYRSwDm;
    public static final long yxejkub;
    public static final long zPJpxWz;
    public static final Unsafe eszJ2B0a = egsKh();
    public static final Class aXYSYCVY = androidx.datastore.preferences.protobuf.LNd998w.aXYSYCVY();
    public static final boolean eLbhX59K = rJCQt16(Long.TYPE);
    public static final boolean zDWsfFRp = rJCQt16(Integer.TYPE);
    public static final N1vNRFSd ivfTYNl = fk0tr();
    public static final boolean osx7Pl0E = kOOHmYh();
    public static final boolean dUI84 = jNLC3lHE();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends N1vNRFSd {
        public AAnYcst(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean bsO5Vo() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public double dUI84(Object obj, long j10) {
            return Double.longBitsToDouble(qLLw0g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void eLbhX59K(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public byte ivfTYNl(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void mTWLV(Object obj, long j10, double d10) {
            rtsRj(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public float oZ7qYn(Object obj, long j10) {
            return Float.intBitsToFloat(rjljd6i(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public byte osx7Pl0E(Object obj, long j10) {
            return ZIAa4n.sMxPLer ? ZIAa4n.eImdmIyv(obj, j10) : ZIAa4n.mK94T(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void rJCQt16(Object obj, long j10, float f10) {
            jAM6dcNA(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void uYRSwDm(Object obj, long j10, boolean z10) {
            if (ZIAa4n.sMxPLer) {
                ZIAa4n.ydGaB1bU(obj, j10, z10);
            } else {
                ZIAa4n.aNB31q(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void yxejkub(Object obj, long j10, byte b10) {
            if (ZIAa4n.sMxPLer) {
                ZIAa4n.sVizei(obj, j10, b10);
            } else {
                ZIAa4n.m7KrVcu(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean zDWsfFRp(Object obj, long j10) {
            return ZIAa4n.sMxPLer ? ZIAa4n.n84TFkA9(obj, j10) : ZIAa4n.bsO5Vo(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public long zPJpxWz(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class LNd998w extends N1vNRFSd {
        public LNd998w(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean bsO5Vo() {
            if (!super.bsO5Vo()) {
                return false;
            }
            try {
                Class<?> cls = this.eszJ2B0a.getClass();
                Class cls2 = Long.TYPE;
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
                ZIAa4n.f4bPf(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public double dUI84(Object obj, long j10) {
            return this.eszJ2B0a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void eLbhX59K(long j10, byte[] bArr, long j11, long j12) {
            this.eszJ2B0a.copyMemory((Object) null, j10, bArr, ZIAa4n.oZ7qYn + j11, j12);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public byte ivfTYNl(long j10) {
            return this.eszJ2B0a.getByte(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void mTWLV(Object obj, long j10, double d10) {
            this.eszJ2B0a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean n84TFkA9() {
            if (!super.n84TFkA9()) {
                return false;
            }
            try {
                Class<?> cls = this.eszJ2B0a.getClass();
                Class cls2 = Long.TYPE;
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
                ZIAa4n.f4bPf(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public float oZ7qYn(Object obj, long j10) {
            return this.eszJ2B0a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public byte osx7Pl0E(Object obj, long j10) {
            return this.eszJ2B0a.getByte(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void rJCQt16(Object obj, long j10, float f10) {
            this.eszJ2B0a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void uYRSwDm(Object obj, long j10, boolean z10) {
            this.eszJ2B0a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void yxejkub(Object obj, long j10, byte b10) {
            this.eszJ2B0a.putByte(obj, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean zDWsfFRp(Object obj, long j10) {
            return this.eszJ2B0a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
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

        public boolean bsO5Vo() {
            Unsafe unsafe = this.eszJ2B0a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return ZIAa4n.yxejkub() != null;
            } catch (Throwable th2) {
                ZIAa4n.f4bPf(th2);
                return false;
            }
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

        public boolean n84TFkA9() {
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
                ZIAa4n.f4bPf(th2);
                return false;
            }
        }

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

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean bsO5Vo() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public double dUI84(Object obj, long j10) {
            return Double.longBitsToDouble(qLLw0g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void eLbhX59K(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public byte ivfTYNl(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void mTWLV(Object obj, long j10, double d10) {
            rtsRj(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public float oZ7qYn(Object obj, long j10) {
            return Float.intBitsToFloat(rjljd6i(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public byte osx7Pl0E(Object obj, long j10) {
            return ZIAa4n.sMxPLer ? ZIAa4n.eImdmIyv(obj, j10) : ZIAa4n.mK94T(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void rJCQt16(Object obj, long j10, float f10) {
            jAM6dcNA(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void uYRSwDm(Object obj, long j10, boolean z10) {
            if (ZIAa4n.sMxPLer) {
                ZIAa4n.ydGaB1bU(obj, j10, z10);
            } else {
                ZIAa4n.aNB31q(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public void yxejkub(Object obj, long j10, byte b10) {
            if (ZIAa4n.sMxPLer) {
                ZIAa4n.sVizei(obj, j10, b10);
            } else {
                ZIAa4n.m7KrVcu(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public boolean zDWsfFRp(Object obj, long j10) {
            return ZIAa4n.sMxPLer ? ZIAa4n.n84TFkA9(obj, j10) : ZIAa4n.bsO5Vo(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.ZIAa4n.N1vNRFSd
        public long zPJpxWz(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        long jUTIfLNK0 = uTIfLNK0(byte[].class);
        oZ7qYn = jUTIfLNK0;
        rjljd6i = uTIfLNK0(boolean[].class);
        zPJpxWz = uYRSwDm(boolean[].class);
        qLLw0g = uTIfLNK0(int[].class);
        q1ORKN = uYRSwDm(int[].class);
        uTIfLNK0 = uTIfLNK0(long[].class);
        uYRSwDm = uYRSwDm(long[].class);
        yxejkub = uTIfLNK0(float[].class);
        mTWLV = uYRSwDm(float[].class);
        rJCQt16 = uTIfLNK0(double[].class);
        jAM6dcNA = uYRSwDm(double[].class);
        rtsRj = uTIfLNK0(Object[].class);
        oyaOvpOs = uYRSwDm(Object[].class);
        n84TFkA9 = rtsRj(yxejkub());
        bsO5Vo = (int) (jUTIfLNK0 & 7);
        sMxPLer = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void aNB31q(Object obj, long j10, boolean z10) {
        m7KrVcu(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static boolean bsO5Vo(Object obj, long j10) {
        return mK94T(obj, j10) != 0;
    }

    public static void bzHsCEa(Object obj, long j10, Object obj2) {
        ivfTYNl.oyaOvpOs(obj, j10, obj2);
    }

    public static byte c1pvtY(byte[] bArr, long j10) {
        return ivfTYNl.osx7Pl0E(bArr, oZ7qYn + j10);
    }

    public static boolean ceTXybVl() {
        return dUI84;
    }

    public static boolean d3penA() {
        return osx7Pl0E;
    }

    public static byte eImdmIyv(Object obj, long j10) {
        return (byte) ((wtGiK9b(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static double eTQUrp(Object obj, long j10) {
        return ivfTYNl.dUI84(obj, j10);
    }

    public static Unsafe egsKh() {
        try {
            return (Unsafe) AccessController.doPrivileged(new MY3jR());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void f4bPf(Throwable th2) {
        Logger.getLogger(ZIAa4n.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static void fIz14cTt(byte[] bArr, long j10, byte b10) {
        ivfTYNl.yxejkub(bArr, oZ7qYn + j10, b10);
    }

    public static N1vNRFSd fk0tr() {
        Unsafe unsafe = eszJ2B0a;
        if (unsafe == null) {
            return null;
        }
        if (!androidx.datastore.preferences.protobuf.LNd998w.eLbhX59K()) {
            return new LNd998w(unsafe);
        }
        if (eLbhX59K) {
            return new RFQ3AA8(unsafe);
        }
        if (zDWsfFRp) {
            return new AAnYcst(unsafe);
        }
        return null;
    }

    public static long gA0EO(Object obj, long j10) {
        return ivfTYNl.qLLw0g(obj, j10);
    }

    public static void gOqrBax(Object obj, long j10, long j11) {
        ivfTYNl.rtsRj(obj, j10, j11);
    }

    public static void hOK23P5(Object obj, long j10, float f10) {
        ivfTYNl.rJCQt16(obj, j10, f10);
    }

    public static Field jAM6dcNA(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean jNLC3lHE() {
        N1vNRFSd n1vNRFSd = ivfTYNl;
        if (n1vNRFSd == null) {
            return false;
        }
        return n1vNRFSd.n84TFkA9();
    }

    public static long jdF33N(long j10) {
        return ivfTYNl.zPJpxWz(j10);
    }

    public static boolean kOOHmYh() {
        N1vNRFSd n1vNRFSd = ivfTYNl;
        if (n1vNRFSd == null) {
            return false;
        }
        return n1vNRFSd.bsO5Vo();
    }

    public static void m7KrVcu(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        yiLiUsMh(obj, j11, ((255 & b10) << i10) | (wtGiK9b(obj, j11) & (~(255 << i10))));
    }

    public static byte mK94T(Object obj, long j10) {
        return (byte) ((wtGiK9b(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static void mTWLV(long j10, byte[] bArr, long j11, long j12) {
        ivfTYNl.eLbhX59K(j10, bArr, j11, j12);
    }

    public static long myMyVU(Field field) {
        return ivfTYNl.uTIfLNK0(field);
    }

    public static boolean n84TFkA9(Object obj, long j10) {
        return eImdmIyv(obj, j10) != 0;
    }

    public static float nyeBEo(Object obj, long j10) {
        return ivfTYNl.oZ7qYn(obj, j10);
    }

    public static boolean oyaOvpOs(Object obj, long j10) {
        return ivfTYNl.zDWsfFRp(obj, j10);
    }

    public static Object q1ORKN(Class cls) {
        try {
            return eszJ2B0a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static long qLLw0g(ByteBuffer byteBuffer) {
        return ivfTYNl.qLLw0g(byteBuffer, n84TFkA9);
    }

    public static boolean rJCQt16(Class cls) {
        if (!androidx.datastore.preferences.protobuf.LNd998w.eLbhX59K()) {
            return false;
        }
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

    public static void rrOpSI(Object obj, long j10, double d10) {
        ivfTYNl.mTWLV(obj, j10, d10);
    }

    public static long rtsRj(Field field) {
        N1vNRFSd n1vNRFSd;
        if (field == null || (n1vNRFSd = ivfTYNl) == null) {
            return -1L;
        }
        return n1vNRFSd.uTIfLNK0(field);
    }

    public static byte sMxPLer(long j10) {
        return ivfTYNl.ivfTYNl(j10);
    }

    public static void sVizei(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iWtGiK9b = wtGiK9b(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        yiLiUsMh(obj, j11, ((255 & b10) << i10) | (iWtGiK9b & (~(255 << i10))));
    }

    public static void sgXstV(Object obj, long j10, boolean z10) {
        ivfTYNl.uYRSwDm(obj, j10, z10);
    }

    public static int uTIfLNK0(Class cls) {
        if (dUI84) {
            return ivfTYNl.eszJ2B0a(cls);
        }
        return -1;
    }

    public static int uYRSwDm(Class cls) {
        if (dUI84) {
            return ivfTYNl.aXYSYCVY(cls);
        }
        return -1;
    }

    public static int wtGiK9b(Object obj, long j10) {
        return ivfTYNl.rjljd6i(obj, j10);
    }

    public static void ydGaB1bU(Object obj, long j10, boolean z10) {
        sVizei(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static void yiLiUsMh(Object obj, long j10, int i10) {
        ivfTYNl.jAM6dcNA(obj, j10, i10);
    }

    public static Field yxejkub() {
        Field fieldJAM6dcNA;
        if (androidx.datastore.preferences.protobuf.LNd998w.eLbhX59K() && (fieldJAM6dcNA = jAM6dcNA(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldJAM6dcNA;
        }
        Field fieldJAM6dcNA2 = jAM6dcNA(Buffer.class, "address");
        if (fieldJAM6dcNA2 == null || fieldJAM6dcNA2.getType() != Long.TYPE) {
            return null;
        }
        return fieldJAM6dcNA2;
    }

    public static Object z3luKc(Object obj, long j10) {
        return ivfTYNl.q1ORKN(obj, j10);
    }
}
