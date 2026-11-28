package p269io.netty.util.internal;

import Ia.O5Z56VT6;
import com.paytm.network.CellularNetworkHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.atomic.AtomicLong;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {
    public static final long aXYSYCVY;
    public static final boolean bsO5Vo;
    public static final long dUI84;
    public static final long eLbhX59K;
    public static final p269io.netty.util.internal.logging.LNd998w eszJ2B0a;
    public static final long ivfTYNl;
    public static final boolean jAM6dcNA;
    public static final Object mTWLV;
    public static final Unsafe n84TFkA9;
    public static final Constructor oZ7qYn;
    public static final long osx7Pl0E;
    public static final Class oyaOvpOs;
    public static final boolean q1ORKN;
    public static final int qLLw0g;
    public static final boolean rJCQt16;
    public static final Method rjljd6i;
    public static final Method rtsRj;
    public static final long sMxPLer;
    public static final Throwable uTIfLNK0;
    public static final boolean uYRSwDm;
    public static final Throwable yxejkub;
    public static final long zDWsfFRp;
    public static final Method zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ClassLoader run() {
            return ClassLoader.getSystemClassLoader();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg implements PrivilegedAction {
        public final /* synthetic */ AtomicLong eszJ2B0a;

        public GU39Hcg(AtomicLong atomicLong) {
            this.eszJ2B0a = atomicLong;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                Class<?> cls = Class.forName("java.nio.Bits", false, VI3TfJlk.jdF33N());
                int iGOqrBax = VI3TfJlk.gOqrBax();
                if (iGOqrBax >= 9) {
                    try {
                        Field declaredField = cls.getDeclaredField(iGOqrBax >= 11 ? "MAX_MEMORY" : "maxMemory");
                        if (declaredField.getType() == Long.TYPE) {
                            Unsafe unsafe = VI3TfJlk.n84TFkA9;
                            this.eszJ2B0a.lazySet(unsafe.getLong(unsafe.staticFieldBase(declaredField), unsafe.staticFieldOffset(declaredField)));
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        Field declaredField2 = cls.getDeclaredField(iGOqrBax >= 11 ? "UNALIGNED" : "unaligned");
                        if (declaredField2.getType() == Boolean.TYPE) {
                            Unsafe unsafe2 = VI3TfJlk.n84TFkA9;
                            return Boolean.valueOf(unsafe2.getBoolean(unsafe2.staticFieldBase(declaredField2), unsafe2.staticFieldOffset(declaredField2)));
                        }
                    } catch (NoSuchFieldException unused2) {
                    }
                }
                Method declaredMethod = cls.getDeclaredMethod("unaligned", null);
                Throwable thAXYSYCVY = Jg4Z0Io9.aXYSYCVY(declaredMethod, true);
                return thAXYSYCVY != null ? thAXYSYCVY : declaredMethod.invoke(null, null);
            } catch (ClassNotFoundException e10) {
                return e10;
            } catch (IllegalAccessException e11) {
                return e11;
            } catch (NoSuchMethodException e12) {
                return e12;
            } catch (SecurityException e13) {
                return e13;
            } catch (InvocationTargetException e14) {
                return e14;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return VI3TfJlk.rtsRj(VI3TfJlk.class).loadClass("jdk.internal.misc.Unsafe").getDeclaredMethod("getUnsafe", null).invoke(null, null);
            } catch (Throwable th2) {
                return th2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH implements PrivilegedAction {
        public final /* synthetic */ Object eszJ2B0a;

        public JQAVH(Object obj) {
            this.eszJ2B0a = obj;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return this.eszJ2B0a.getClass().getDeclaredMethod("allocateUninitializedArray", Class.class, Integer.TYPE);
            } catch (NoSuchMethodException | SecurityException e10) {
                return e10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements PrivilegedAction {
        public final /* synthetic */ Unsafe eszJ2B0a;

        public LNd998w(Unsafe unsafe) {
            this.eszJ2B0a = unsafe;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                Class<?> cls = this.eszJ2B0a.getClass();
                Class cls2 = Long.TYPE;
                cls.getDeclaredMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                if (VI3TfJlk.gOqrBax() > 23) {
                    cls.getDeclaredMethod("objectFieldOffset", Field.class);
                    cls.getDeclaredMethod("staticFieldOffset", Field.class);
                    cls.getDeclaredMethod("staticFieldBase", Field.class);
                    cls.getDeclaredMethod("arrayBaseOffset", Class.class);
                    cls.getDeclaredMethod("arrayIndexScale", Class.class);
                    cls.getDeclaredMethod("allocateMemory", cls2);
                    cls.getDeclaredMethod("reallocateMemory", cls2, cls2);
                    cls.getDeclaredMethod("freeMemory", cls2);
                    Class cls3 = Byte.TYPE;
                    cls.getDeclaredMethod("setMemory", cls2, cls2, cls3);
                    cls.getDeclaredMethod("setMemory", Object.class, cls2, cls2, cls3);
                    cls.getDeclaredMethod("getBoolean", Object.class, cls2);
                    cls.getDeclaredMethod("getByte", cls2);
                    cls.getDeclaredMethod("getByte", Object.class, cls2);
                    cls.getDeclaredMethod("getInt", cls2);
                    cls.getDeclaredMethod("getInt", Object.class, cls2);
                    cls.getDeclaredMethod("getLong", cls2);
                    cls.getDeclaredMethod("getLong", Object.class, cls2);
                    cls.getDeclaredMethod("putByte", cls2, cls3);
                    cls.getDeclaredMethod("putByte", Object.class, cls2, cls3);
                    Class cls4 = Integer.TYPE;
                    cls.getDeclaredMethod("putInt", cls2, cls4);
                    cls.getDeclaredMethod("putInt", Object.class, cls2, cls4);
                    cls.getDeclaredMethod("putLong", cls2, cls2);
                    cls.getDeclaredMethod("putLong", Object.class, cls2, cls2);
                    cls.getDeclaredMethod("addressSize", null);
                }
                if (VI3TfJlk.gOqrBax() >= 23) {
                    long jAllocateMemory = this.eszJ2B0a.allocateMemory(8L);
                    this.eszJ2B0a.putLong(jAllocateMemory, 42L);
                    this.eszJ2B0a.freeMemory(jAllocateMemory);
                }
                return null;
            } catch (NoSuchMethodException e10) {
                e = e10;
                return e;
            } catch (SecurityException e11) {
                e = e11;
                return e;
            } catch (UnsupportedOperationException e12) {
                e = e12;
                return e;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return ByteBuffer.class.getDeclaredMethod("alignedSlice", Integer.TYPE);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        public final /* synthetic */ Class eszJ2B0a;

        public MY3jR(Class cls) {
            this.eszJ2B0a = cls;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ClassLoader run() {
            return this.eszJ2B0a.getClassLoader();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements PrivilegedAction {
        public final /* synthetic */ Unsafe eszJ2B0a;

        public N1vNRFSd(Unsafe unsafe) {
            this.eszJ2B0a = unsafe;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                this.eszJ2B0a.getClass().getDeclaredMethod("storeFence", null);
                return null;
            } catch (NoSuchMethodException | SecurityException e10) {
                return e10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                Throwable thAXYSYCVY = Jg4Z0Io9.aXYSYCVY(declaredField, false);
                return thAXYSYCVY != null ? thAXYSYCVY : declaredField.get(null);
            } catch (IllegalAccessException | NoClassDefFoundError | NoSuchFieldException | SecurityException e10) {
                return e10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 implements PrivilegedAction {
        public final /* synthetic */ ByteBuffer eszJ2B0a;

        public W7Cnq5(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Object obj;
            try {
                int iGOqrBax = VI3TfJlk.gOqrBax();
                Class cls = Long.TYPE;
                Constructor<?> declaredConstructor = iGOqrBax >= 21 ? this.eszJ2B0a.getClass().getDeclaredConstructor(cls, cls) : this.eszJ2B0a.getClass().getDeclaredConstructor(cls, Integer.TYPE);
                Throwable thAXYSYCVY = Jg4Z0Io9.aXYSYCVY(declaredConstructor, true);
                obj = declaredConstructor;
                return thAXYSYCVY != null ? thAXYSYCVY : obj;
            } catch (NoSuchMethodException e10) {
                obj = e10;
            } catch (SecurityException e11) {
                obj = e11;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b implements PrivilegedAction {
        public final /* synthetic */ ByteBuffer aXYSYCVY;
        public final /* synthetic */ Unsafe eszJ2B0a;

        public XbU7b(Unsafe unsafe, ByteBuffer byteBuffer) {
            this.eszJ2B0a = unsafe;
            this.aXYSYCVY = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                Field declaredField = Buffer.class.getDeclaredField("address");
                if (this.eszJ2B0a.getLong(this.aXYSYCVY, this.eszJ2B0a.objectFieldOffset(declaredField)) == 0) {
                    return null;
                }
                return declaredField;
            } catch (NoSuchFieldException | SecurityException e10) {
                return e10;
            }
        }
    }

    static {
        ByteBuffer byteBufferAllocateDirect;
        Unsafe unsafe;
        boolean z10;
        Field field;
        long jAllocateMemory;
        Constructor constructor;
        boolean zMatches;
        Object obj;
        Method method;
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(VI3TfJlk.class);
        eszJ2B0a = lNd998wAXYSYCVY;
        qLLw0g = bzHsCEa();
        q1ORKN = fIz14cTt();
        Throwable thUTIfLNK0 = uTIfLNK0();
        uTIfLNK0 = thUTIfLNK0;
        rJCQt16 = LksRT6.eszJ2B0a("org.graalvm.nativeimage.imagecode");
        jAM6dcNA = uYRSwDm();
        rtsRj = sMxPLer();
        oyaOvpOs = mTWLV();
        if (thUTIfLNK0 != null) {
            z10 = false;
            byteBufferAllocateDirect = null;
            unsafe = null;
            field = null;
        } else {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
            Object objDoPrivileged = AccessController.doPrivileged(new RFQ3AA8());
            if (objDoPrivileged instanceof Throwable) {
                thUTIfLNK0 = (Throwable) objDoPrivileged;
                if (lNd998wAXYSYCVY.isTraceEnabled()) {
                    lNd998wAXYSYCVY.debug("sun.misc.Unsafe.theUnsafe: unavailable", thUTIfLNK0);
                } else {
                    lNd998wAXYSYCVY.debug("sun.misc.Unsafe.theUnsafe: unavailable: {}", thUTIfLNK0.getMessage());
                }
                unsafe = null;
            } else {
                unsafe = (Unsafe) objDoPrivileged;
                lNd998wAXYSYCVY.debug("sun.misc.Unsafe.theUnsafe: available");
            }
            if (unsafe != null) {
                Object objDoPrivileged2 = AccessController.doPrivileged(new LNd998w(unsafe));
                if (objDoPrivileged2 == null) {
                    lNd998wAXYSYCVY.debug("sun.misc.Unsafe base methods: all available");
                } else {
                    thUTIfLNK0 = (Throwable) objDoPrivileged2;
                    if (lNd998wAXYSYCVY.isTraceEnabled()) {
                        lNd998wAXYSYCVY.debug("sun.misc.Unsafe method unavailable:", thUTIfLNK0);
                    } else {
                        lNd998wAXYSYCVY.debug("sun.misc.Unsafe method unavailable: {}", thUTIfLNK0.getMessage());
                    }
                    unsafe = null;
                }
            }
            if (unsafe == null) {
                z10 = false;
            } else {
                Object objDoPrivileged3 = AccessController.doPrivileged(new N1vNRFSd(unsafe));
                if (objDoPrivileged3 == null) {
                    lNd998wAXYSYCVY.debug("sun.misc.Unsafe.storeFence: available");
                    z10 = true;
                } else {
                    if (lNd998wAXYSYCVY.isTraceEnabled()) {
                        lNd998wAXYSYCVY.debug("sun.misc.Unsafe.storeFence: unavailable", (Throwable) objDoPrivileged3);
                    } else {
                        lNd998wAXYSYCVY.debug("sun.misc.Unsafe.storeFence: unavailable: {}", ((Throwable) objDoPrivileged3).getMessage());
                    }
                    z10 = false;
                }
            }
            if (unsafe != null) {
                Object objDoPrivileged4 = AccessController.doPrivileged(new XbU7b(unsafe, byteBufferAllocateDirect));
                if (objDoPrivileged4 instanceof Field) {
                    field = (Field) objDoPrivileged4;
                    lNd998wAXYSYCVY.debug("java.nio.Buffer.address: available");
                } else {
                    Throwable th2 = (Throwable) objDoPrivileged4;
                    if (lNd998wAXYSYCVY.isTraceEnabled()) {
                        lNd998wAXYSYCVY.debug("java.nio.Buffer.address: unavailable", th2);
                    } else {
                        lNd998wAXYSYCVY.debug("java.nio.Buffer.address: unavailable: {}", th2.getMessage());
                    }
                    unsafe = null;
                    thUTIfLNK0 = th2;
                    field = null;
                }
            } else {
                field = null;
            }
            if (unsafe != null) {
                long jArrayIndexScale = unsafe.arrayIndexScale(byte[].class);
                if (jArrayIndexScale != 1) {
                    lNd998wAXYSYCVY.debug("unsafe.arrayIndexScale is {} (expected: 1). Not using unsafe.", Long.valueOf(jArrayIndexScale));
                    thUTIfLNK0 = new UnsupportedOperationException("Unexpected unsafe.arrayIndexScale");
                    unsafe = null;
                }
            }
        }
        yxejkub = thUTIfLNK0;
        n84TFkA9 = unsafe;
        if (unsafe == null) {
            aXYSYCVY = -1L;
            eLbhX59K = -1L;
            osx7Pl0E = -1L;
            dUI84 = -1L;
            zDWsfFRp = -1L;
            ivfTYNl = -1L;
            bsO5Vo = false;
            sMxPLer = -1L;
            oZ7qYn = null;
            rjljd6i = null;
            uYRSwDm = false;
            obj = null;
        } else {
            try {
                Object objDoPrivileged5 = AccessController.doPrivileged(new W7Cnq5(byteBufferAllocateDirect));
                if (objDoPrivileged5 instanceof Constructor) {
                    jAllocateMemory = unsafe.allocateMemory(1L);
                    try {
                        ((Constructor) objDoPrivileged5).newInstance(Long.valueOf(jAllocateMemory), 1);
                        constructor = (Constructor) objDoPrivileged5;
                        lNd998wAXYSYCVY.debug("direct buffer constructor: available");
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        constructor = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (jAllocateMemory != -1) {
                            n84TFkA9.freeMemory(jAllocateMemory);
                        }
                        throw th;
                    }
                } else {
                    if (lNd998wAXYSYCVY.isTraceEnabled()) {
                        lNd998wAXYSYCVY.debug("direct buffer constructor: unavailable", (Throwable) objDoPrivileged5);
                    } else {
                        lNd998wAXYSYCVY.debug("direct buffer constructor: unavailable: {}", ((Throwable) objDoPrivileged5).getMessage());
                    }
                    constructor = null;
                    jAllocateMemory = -1;
                }
                if (jAllocateMemory != -1) {
                    n84TFkA9.freeMemory(jAllocateMemory);
                }
                oZ7qYn = constructor;
                aXYSYCVY = akPTh9t(field);
                Unsafe unsafe2 = n84TFkA9;
                eLbhX59K = unsafe2.arrayBaseOffset(byte[].class);
                zDWsfFRp = unsafe2.arrayBaseOffset(int[].class);
                ivfTYNl = unsafe2.arrayIndexScale(int[].class);
                osx7Pl0E = unsafe2.arrayBaseOffset(long[].class);
                dUI84 = unsafe2.arrayIndexScale(long[].class);
                AtomicLong atomicLong = new AtomicLong(-1L);
                Object objDoPrivileged6 = AccessController.doPrivileged(new GU39Hcg(atomicLong));
                if (objDoPrivileged6 instanceof Boolean) {
                    Boolean bool = (Boolean) objDoPrivileged6;
                    zMatches = bool.booleanValue();
                    eszJ2B0a.debug("java.nio.Bits.unaligned: available, {}", bool);
                } else {
                    zMatches = LksRT6.eLbhX59K("os.arch", "").matches("^(i[3-6]86|x86(_64)?|x64|amd64)$");
                    Throwable th4 = (Throwable) objDoPrivileged6;
                    p269io.netty.util.internal.logging.LNd998w lNd998w = eszJ2B0a;
                    if (lNd998w.isTraceEnabled()) {
                        lNd998w.debug("java.nio.Bits.unaligned: unavailable, {}", Boolean.valueOf(zMatches), th4);
                    } else {
                        lNd998w.debug("java.nio.Bits.unaligned: unavailable, {}, {}", Boolean.valueOf(zMatches), th4.getMessage());
                    }
                }
                bsO5Vo = zMatches;
                sMxPLer = atomicLong.get() >= 0 ? atomicLong.get() : -1L;
                if (gOqrBax() >= 9) {
                    Object objDoPrivileged7 = AccessController.doPrivileged(new HicDZW());
                    if (objDoPrivileged7 instanceof Throwable) {
                        obj = null;
                        method = null;
                    } else {
                        Object e10 = AccessController.doPrivileged(new JQAVH(objDoPrivileged7));
                        if (e10 instanceof Method) {
                            try {
                                method = (Method) e10;
                                obj = objDoPrivileged7;
                                objDoPrivileged7 = e10;
                            } catch (IllegalAccessException e11) {
                                e10 = e11;
                                Object obj2 = e10;
                                obj = objDoPrivileged7;
                                objDoPrivileged7 = obj2;
                                method = null;
                            } catch (InvocationTargetException e12) {
                                e10 = e12;
                                Object obj3 = e10;
                                obj = objDoPrivileged7;
                                objDoPrivileged7 = obj3;
                                method = null;
                            }
                        } else {
                            Object obj4 = e10;
                            obj = objDoPrivileged7;
                            objDoPrivileged7 = obj4;
                            method = null;
                        }
                    }
                    if (objDoPrivileged7 instanceof Throwable) {
                        p269io.netty.util.internal.logging.LNd998w lNd998w2 = eszJ2B0a;
                        if (lNd998w2.isTraceEnabled()) {
                            lNd998w2.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable", (Throwable) objDoPrivileged7);
                        } else {
                            lNd998w2.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable: {}", ((Throwable) objDoPrivileged7).getMessage());
                        }
                    } else {
                        eszJ2B0a.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): available");
                    }
                } else {
                    eszJ2B0a.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable prior to Java9");
                    obj = null;
                    method = null;
                }
                rjljd6i = method;
                uYRSwDm = z10;
            } catch (Throwable th5) {
                th = th5;
                jAllocateMemory = -1;
            }
        }
        if (gOqrBax() > 9) {
            zPJpxWz = (Method) AccessController.doPrivileged(new Lx1jI());
        } else {
            zPJpxWz = null;
        }
        mTWLV = obj;
        eszJ2B0a.debug("java.nio.DirectByteBuffer.<init>(long, {int,long}): {}", oZ7qYn != null ? CellularNetworkHelper.OUTCOME_AVAILABLE : CellularNetworkHelper.OUTCOME_UNAVAILABLE);
    }

    public static boolean aNB31q() {
        return q1ORKN;
    }

    public static ByteBuffer aXYSYCVY(ByteBuffer byteBuffer, int i10) {
        try {
            return (ByteBuffer) zPJpxWz.invoke(byteBuffer, Integer.valueOf(i10));
        } catch (IllegalAccessException e10) {
            throw new Error(e10);
        } catch (InvocationTargetException e11) {
            throw new Error(e11);
        }
    }

    public static long akPTh9t(Field field) {
        return n84TFkA9.objectFieldOffset(field);
    }

    public static void baBvqf(byte[] bArr, int i10, long j10) {
        n84TFkA9.putLong(bArr, eLbhX59K + ((long) i10), j10);
    }

    public static int bsO5Vo(byte[] bArr, int i10) {
        return n84TFkA9.getInt(bArr, eLbhX59K + ((long) i10));
    }

    public static int bzHsCEa() {
        int iKOOHmYh = fIz14cTt() ? 6 : kOOHmYh();
        eszJ2B0a.debug("Java version: {}", Integer.valueOf(iKOOHmYh));
        return iKOOHmYh;
    }

    public static long c1pvtY(long j10) {
        return n84TFkA9.getLong(j10);
    }

    public static boolean ceTXybVl() {
        return n84TFkA9 != null;
    }

    public static void cn2fu(Object obj, long j10, int i10) {
        if (!uYRSwDm) {
            n84TFkA9.putIntVolatile(obj, j10, i10);
            return;
        }
        Unsafe unsafe = n84TFkA9;
        unsafe.putInt(obj, j10, i10);
        unsafe.storeFence();
    }

    public static int d3penA(byte[] bArr, int i10, int i11) {
        int i12;
        long j10 = eLbhX59K + ((long) i10);
        int i13 = i11 & 7;
        long j11 = ((long) i13) + j10;
        int iYdGaB1bU = -1028477387;
        for (long j12 = (j10 - 8) + ((long) i11); j12 >= j11; j12 -= 8) {
            iYdGaB1bU = f4bPf(n84TFkA9.getLong(bArr, j12), iYdGaB1bU);
        }
        if (i13 == 0) {
            return iYdGaB1bU;
        }
        if (((i13 != 2) && (i13 != 4)) && (i13 != 6)) {
            iYdGaB1bU = (iYdGaB1bU * (-862048943)) + myMyVU(n84TFkA9.getByte(bArr, j10));
            j10++;
            i12 = 461845907;
        } else {
            i12 = -862048943;
        }
        if ((i13 != 5) & (i13 != 1) & (i13 != 4)) {
            iYdGaB1bU = (iYdGaB1bU * i12) + ydGaB1bU(n84TFkA9.getShort(bArr, j10));
            j10 += 2;
            i12 = i12 != -862048943 ? -862048943 : 461845907;
        }
        return i13 >= 4 ? (iYdGaB1bU * i12) + sgXstV(n84TFkA9.getInt(bArr, j10)) : iYdGaB1bU;
    }

    public static void dUI84(long j10, long j11, long j12) {
        if (gOqrBax() <= 8) {
            rjljd6i(j10, j11, j12);
        } else {
            n84TFkA9.copyMemory(j10, j11, j12);
        }
    }

    public static void dhljW(long j10, int i10) {
        n84TFkA9.putInt(j10, i10);
    }

    public static boolean e13FQ6() {
        return bsO5Vo;
    }

    public static long eImdmIyv(Object obj, long j10) {
        return n84TFkA9.getLong(obj, j10);
    }

    public static ByteBuffer eLbhX59K(int i10) {
        return wZvYQ(n84TFkA9.allocateMemory(Math.max(1, i10)), i10);
    }

    public static Object eTQUrp(Object obj, long j10) {
        return n84TFkA9.getObject(obj, j10);
    }

    public static boolean egsKh() {
        return oZ7qYn != null;
    }

    public static int eszJ2B0a() {
        return n84TFkA9.addressSize();
    }

    public static int f4bPf(long j10, int i10) {
        return (i10 * (-862048943)) + (sgXstV((int) j10) * 461845907) + ((int) ((j10 & 2242545357458243584L) >>> 32));
    }

    public static boolean fIz14cTt() {
        boolean zEquals = "Dalvik".equals(LksRT6.aXYSYCVY("java.vm.name"));
        if (zEquals) {
            eszJ2B0a.debug("Platform: Android");
        }
        return zEquals;
    }

    public static boolean fk0tr() {
        return zPJpxWz != null;
    }

    public static Throwable gA0EO() {
        return yxejkub;
    }

    public static int gOqrBax() {
        return qLLw0g;
    }

    public static void gbFHS2(byte[] bArr, int i10, short s10) {
        n84TFkA9.putShort(bArr, eLbhX59K + ((long) i10), s10);
    }

    public static boolean hOK23P5(Thread thread) {
        Method method;
        Class<?> cls;
        if (thread != null && (method = rtsRj) != null) {
            Class cls2 = oyaOvpOs;
            if (cls2 != null) {
                return cls2.isInstance(thread);
            }
            if (!(thread instanceof O5Z56VT6) && (cls = thread.getClass()) != Thread.class && cls.getSuperclass() != Thread.class) {
                try {
                    return ((Boolean) method.invoke(thread, null)).booleanValue();
                } catch (Throwable th2) {
                    if (th2 instanceof Error) {
                        throw th2;
                    }
                    throw new Error(th2);
                }
            }
        }
        return false;
    }

    public static void htsFy(byte[] bArr, int i10, byte b10) {
        n84TFkA9.putByte(bArr, eLbhX59K + ((long) i10), b10);
    }

    public static long ivfTYNl() {
        return sMxPLer;
    }

    public static byte jAM6dcNA(byte[] bArr, int i10) {
        return n84TFkA9.getByte(bArr, eLbhX59K + ((long) i10));
    }

    public static int jNLC3lHE(String str) {
        String[] strArrSplit = str.split("\\.");
        int[] iArr = new int[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            iArr[i10] = Integer.parseInt(strArrSplit[i10]);
        }
        int i11 = iArr[0];
        return i11 == 1 ? iArr[1] : i11;
    }

    public static ClassLoader jdF33N() {
        return System.getSecurityManager() == null ? ClassLoader.getSystemClassLoader() : (ClassLoader) AccessController.doPrivileged(new AAnYcst());
    }

    public static int kOOHmYh() {
        return jNLC3lHE(LksRT6.eLbhX59K("java.specification.version", "1.6"));
    }

    public static boolean m7KrVcu() {
        return jAM6dcNA;
    }

    public static long mK94T(byte[] bArr, int i10) {
        return n84TFkA9.getLong(bArr, eLbhX59K + ((long) i10));
    }

    public static Class mTWLV() {
        try {
            return Class.forName("java.lang.BaseVirtualThread", false, jdF33N());
        } catch (Throwable th2) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = eszJ2B0a;
            if (lNd998w.isTraceEnabled()) {
                lNd998w.debug("java.lang.BaseVirtualThread is not available: ", th2);
                return null;
            }
            lNd998w.debug("java.lang.BaseVirtualThread is not available: ", th2.getMessage());
            return null;
        }
    }

    public static int myMyVU(byte b10) {
        return b10 & 31;
    }

    public static int n84TFkA9(Object obj, long j10) {
        return n84TFkA9.getInt(obj, j10);
    }

    public static short nyeBEo(long j10) {
        return n84TFkA9.getShort(j10);
    }

    public static void oFBLnx7(long j10, short s10) {
        n84TFkA9.putShort(j10, s10);
    }

    public static void oZ7qYn(Object obj, long j10, Object obj2, long j11, long j12) {
        if (gOqrBax() <= 8) {
            zPJpxWz(obj, j10, obj2, j11, j12);
        } else {
            n84TFkA9.copyMemory(obj, j10, obj2, j11, j12);
        }
    }

    public static void oqgjooY(long j10, byte b10) {
        n84TFkA9.putByte(j10, b10);
    }

    public static long osx7Pl0E() {
        return eLbhX59K;
    }

    public static int oyaOvpOs(long j10) {
        return n84TFkA9.getInt(j10);
    }

    public static void pXVfQS(byte[] bArr, int i10, int i11) {
        n84TFkA9.putInt(bArr, eLbhX59K + ((long) i10), i11);
    }

    public static boolean q1ORKN(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        boolean z10;
        int i13 = i12 & 7;
        long j10 = eLbhX59K + ((long) i10);
        long j11 = i11 - i10;
        if (i12 >= 8) {
            long j12 = ((long) i13) + j10;
            long j13 = 8;
            z10 = false;
            long j14 = (j10 - 8) + ((long) i12);
            while (j14 >= j12) {
                Unsafe unsafe = n84TFkA9;
                long j15 = j13;
                if (unsafe.getLong(bArr, j14) != unsafe.getLong(bArr2, j14 + j11)) {
                    return false;
                }
                j14 -= j15;
                j13 = j15;
            }
        } else {
            z10 = false;
        }
        if (i13 >= 4) {
            i13 -= 4;
            long j16 = ((long) i13) + j10;
            Unsafe unsafe2 = n84TFkA9;
            if (unsafe2.getInt(bArr, j16) != unsafe2.getInt(bArr2, j16 + j11)) {
                return z10;
            }
        }
        long j17 = j11 + j10;
        if (i13 < 2) {
            if (i13 != 0) {
                Unsafe unsafe3 = n84TFkA9;
                if (unsafe3.getByte(bArr, j10) != unsafe3.getByte(bArr2, j17)) {
                    return z10;
                }
            }
            return true;
        }
        Unsafe unsafe4 = n84TFkA9;
        if (unsafe4.getChar(bArr, j10) == unsafe4.getChar(bArr2, j17) && (i13 == 2 || unsafe4.getByte(bArr, j10 + 2) == unsafe4.getByte(bArr2, j17 + 2))) {
            return true;
        }
        return z10;
    }

    public static void qCP0O(Throwable th2) {
        n84TFkA9.throwException((Throwable) VVpVRy.eLbhX59K(th2, "cause"));
    }

    public static long qLLw0g(ByteBuffer byteBuffer) {
        return eImdmIyv(byteBuffer, aXYSYCVY);
    }

    public static byte rJCQt16(long j10) {
        return n84TFkA9.getByte(j10);
    }

    public static void rjljd6i(long j10, long j11, long j12) {
        long j13 = j10;
        long j14 = j11;
        while (j12 > 0) {
            long jMin = Math.min(j12, 1048576L);
            n84TFkA9.copyMemory(j13, j14, jMin);
            j12 -= jMin;
            j13 += jMin;
            j14 += jMin;
        }
    }

    public static boolean rrOpSI() {
        return bsO5Vo;
    }

    public static ClassLoader rtsRj(Class cls) {
        return System.getSecurityManager() == null ? cls.getClassLoader() : (ClassLoader) AccessController.doPrivileged(new MY3jR(cls));
    }

    public static Method sMxPLer() {
        try {
            Method method = Thread.class.getMethod("isVirtual", null);
            ((Boolean) method.invoke(Thread.currentThread(), null)).getClass();
            return method;
        } catch (Throwable th2) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = eszJ2B0a;
            if (lNd998w.isTraceEnabled()) {
                lNd998w.debug("Thread.isVirtual() is not available: ", th2);
            } else {
                lNd998w.debug("Thread.isVirtual() is not available: ", th2.getMessage());
            }
            return null;
        }
    }

    public static boolean sVizei() {
        return uTIfLNK0 != null;
    }

    public static int sgXstV(int i10) {
        return i10 & 522133279;
    }

    public static ByteBuffer supclA(ByteBuffer byteBuffer, int i10) {
        return wZvYQ(n84TFkA9.reallocateMemory(qLLw0g(byteBuffer), i10), i10);
    }

    public static Throwable uTIfLNK0() {
        String str = "io.netty.noUnsafe";
        boolean zZDWsfFRp = LksRT6.zDWsfFRp("io.netty.noUnsafe", false);
        p269io.netty.util.internal.logging.LNd998w lNd998w = eszJ2B0a;
        lNd998w.debug("-Dio.netty.noUnsafe: {}", Boolean.valueOf(zZDWsfFRp));
        String strELbhX59K = LksRT6.eLbhX59K("sun.misc.unsafe.memory.access", "<unspecified>");
        if (!"allow".equals(strELbhX59K) && !"<unspecified>".equals(strELbhX59K)) {
            str = "--sun-misc-unsafe-memory-access=" + strELbhX59K;
            zZDWsfFRp = true;
        }
        if (zZDWsfFRp) {
            String str2 = "sun.misc.Unsafe: unavailable (" + str + ')';
            lNd998w.debug(str2);
            return new UnsupportedOperationException(str2);
        }
        String str3 = LksRT6.eszJ2B0a("io.netty.tryUnsafe") ? "io.netty.tryUnsafe" : "org.jboss.netty.tryUnsafe";
        if (LksRT6.zDWsfFRp(str3, true)) {
            return null;
        }
        String str4 = "sun.misc.Unsafe: unavailable (" + str3 + ')';
        lNd998w.debug(str4);
        return new UnsupportedOperationException(str4);
    }

    public static boolean uYRSwDm() {
        return LksRT6.zDWsfFRp("io.netty.tryReflectionSetAccessible", gOqrBax() < 9 || rJCQt16);
    }

    public static ByteBuffer wZvYQ(long j10, int i10) {
        VVpVRy.oZ7qYn(i10, "capacity");
        try {
            return (ByteBuffer) oZ7qYn.newInstance(Long.valueOf(j10), Integer.valueOf(i10));
        } catch (Throwable th2) {
            if (th2 instanceof Error) {
                throw th2;
            }
            throw new Error(th2);
        }
    }

    public static short wtGiK9b(byte[] bArr, int i10) {
        return n84TFkA9.getShort(bArr, eLbhX59K + ((long) i10));
    }

    public static int ydGaB1bU(short s10) {
        return s10 & 7967;
    }

    public static boolean yiLiUsMh(byte[] bArr, int i10, int i11) {
        if (i11 <= 0) {
            return true;
        }
        long j10 = eLbhX59K + ((long) i10);
        int i12 = i11 & 7;
        long j11 = ((long) i12) + j10;
        for (long j12 = (j10 - 8) + ((long) i11); j12 >= j11; j12 -= 8) {
            if (n84TFkA9.getLong(bArr, j12) != 0) {
                return false;
            }
        }
        if (i12 >= 4) {
            i12 -= 4;
            if (n84TFkA9.getInt(bArr, ((long) i12) + j10) != 0) {
                return false;
            }
        }
        if (i12 >= 2) {
            return n84TFkA9.getChar(bArr, j10) == 0 && (i12 == 2 || bArr[i10 + 2] == 0);
        }
        return bArr[i10] == 0;
    }

    public static void yxejkub(long j10) {
        n84TFkA9.freeMemory(j10);
    }

    public static boolean z3luKc() {
        return rjljd6i != null;
    }

    public static byte[] zDWsfFRp(int i10) {
        try {
            return (byte[]) rjljd6i.invoke(mTWLV, Byte.TYPE, Integer.valueOf(i10));
        } catch (IllegalAccessException e10) {
            throw new Error(e10);
        } catch (InvocationTargetException e11) {
            throw new Error(e11);
        }
    }

    public static void zPJpxWz(Object obj, long j10, Object obj2, long j11, long j12) {
        long j13 = j10;
        long j14 = j11;
        long j15 = j12;
        while (j15 > 0) {
            long jMin = Math.min(j15, 1048576L);
            n84TFkA9.copyMemory(obj, j13, obj2, j14, jMin);
            j15 -= jMin;
            j13 += jMin;
            j14 += jMin;
        }
    }

    public static void zlPyDfl(Object obj, long j10, Object obj2) {
        n84TFkA9.putObject(obj, j10, obj2);
    }
}
