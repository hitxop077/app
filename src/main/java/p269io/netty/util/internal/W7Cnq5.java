package p269io.netty.util.internal;

import Ia.O5Z56VT6;
import com.paytm.network.utils.RedirectTrail;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends ItX6BnZf {
    public static final int q1ORKN;
    public static final int qLLw0g;
    public static final LNd998w uTIfLNK0;
    public int aXYSYCVY;
    public Map dUI84;
    public Map eLbhX59K;
    public Object[] eszJ2B0a = zPJpxWz();
    public Map ivfTYNl;
    public Map osx7Pl0E;
    public IMpOqqn zDWsfFRp;
    public static final ThreadLocal oZ7qYn = new ThreadLocal();
    public static final AtomicInteger rjljd6i = new AtomicInteger();
    public static final int zPJpxWz = qLLw0g();
    public static final Object uYRSwDm = new Object();

    static {
        int iIvfTYNl = LksRT6.ivfTYNl("io.netty.threadLocalMap.stringBuilder.initialSize", RedirectTrail.MAX_SERIALIZED_LEN);
        qLLw0g = iIvfTYNl;
        int iIvfTYNl2 = LksRT6.ivfTYNl("io.netty.threadLocalMap.stringBuilder.maxSize", 4096);
        q1ORKN = iIvfTYNl2;
        LNd998w lNd998wAXYSYCVY = N1vNRFSd.aXYSYCVY(W7Cnq5.class);
        uTIfLNK0 = lNd998wAXYSYCVY;
        lNd998wAXYSYCVY.debug("-Dio.netty.threadLocalMap.stringBuilder.initialSize: {}", Integer.valueOf(iIvfTYNl));
        lNd998wAXYSYCVY.debug("-Dio.netty.threadLocalMap.stringBuilder.maxSize: {}", Integer.valueOf(iIvfTYNl2));
    }

    public static W7Cnq5 dUI84() {
        Thread threadCurrentThread = Thread.currentThread();
        return threadCurrentThread instanceof O5Z56VT6 ? ((O5Z56VT6) threadCurrentThread).aXYSYCVY() : (W7Cnq5) oZ7qYn.get();
    }

    public static W7Cnq5 eLbhX59K(O5Z56VT6 o5z56vt6) {
        W7Cnq5 w7Cnq5AXYSYCVY = o5z56vt6.aXYSYCVY();
        if (w7Cnq5AXYSYCVY != null) {
            return w7Cnq5AXYSYCVY;
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        o5z56vt6.eszJ2B0a(w7Cnq5);
        return w7Cnq5;
    }

    public static W7Cnq5 ivfTYNl() {
        Thread threadCurrentThread = Thread.currentThread();
        return threadCurrentThread instanceof O5Z56VT6 ? eLbhX59K((O5Z56VT6) threadCurrentThread) : rJCQt16();
    }

    public static int qLLw0g() {
        AtomicInteger atomicInteger = rjljd6i;
        int andIncrement = atomicInteger.getAndIncrement();
        if (andIncrement < 2147483639 && andIncrement >= 0) {
            return andIncrement;
        }
        atomicInteger.set(2147483639);
        throw new IllegalStateException("too many thread-local indexed variables");
    }

    public static W7Cnq5 rJCQt16() {
        ThreadLocal threadLocal = oZ7qYn;
        W7Cnq5 w7Cnq5 = (W7Cnq5) threadLocal.get();
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        W7Cnq5 w7Cnq6 = new W7Cnq5();
        threadLocal.set(w7Cnq6);
        return w7Cnq6;
    }

    public static void uTIfLNK0() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof O5Z56VT6) {
            ((O5Z56VT6) threadCurrentThread).eszJ2B0a(null);
        } else {
            oZ7qYn.remove();
        }
    }

    public static Object[] zPJpxWz() {
        Object[] objArr = new Object[32];
        Arrays.fill(objArr, uYRSwDm);
        return objArr;
    }

    public final void aXYSYCVY(int i10, Object obj) {
        int i11;
        Object[] objArr = this.eszJ2B0a;
        int length = objArr.length;
        if (i10 < 1073741824) {
            int i12 = (i10 >>> 1) | i10;
            int i13 = i12 | (i12 >>> 2);
            int i14 = i13 | (i13 >>> 4);
            int i15 = i14 | (i14 >>> 8);
            i11 = (i15 | (i15 >>> 16)) + 1;
        } else {
            i11 = 2147483639;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
        Arrays.fill(objArrCopyOf, length, objArrCopyOf.length, uYRSwDm);
        objArrCopyOf[i10] = obj;
        this.eszJ2B0a = objArrCopyOf;
    }

    public Map eszJ2B0a() {
        Map map = this.dUI84;
        if (map != null) {
            return map;
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.dUI84 = identityHashMap;
        return identityHashMap;
    }

    public Map jAM6dcNA() {
        Map map = this.osx7Pl0E;
        if (map != null) {
            return map;
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.osx7Pl0E = identityHashMap;
        return identityHashMap;
    }

    public boolean mTWLV(int i10, Object obj) {
        return osx7Pl0E(i10, obj) == uYRSwDm;
    }

    public Map oZ7qYn() {
        Map map = this.eLbhX59K;
        if (map != null) {
            return map;
        }
        WeakHashMap weakHashMap = new WeakHashMap(4);
        this.eLbhX59K = weakHashMap;
        return weakHashMap;
    }

    public Object osx7Pl0E(int i10, Object obj) {
        Object[] objArr = this.eszJ2B0a;
        if (i10 >= objArr.length) {
            aXYSYCVY(i10, obj);
            return uYRSwDm;
        }
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public IMpOqqn q1ORKN() {
        IMpOqqn iMpOqqn = this.zDWsfFRp;
        if (iMpOqqn != null) {
            return iMpOqqn;
        }
        IMpOqqn iMpOqqn2 = new IMpOqqn();
        this.zDWsfFRp = iMpOqqn2;
        return iMpOqqn2;
    }

    public Object rjljd6i(int i10) {
        Object[] objArr = this.eszJ2B0a;
        return i10 < objArr.length ? objArr[i10] : uYRSwDm;
    }

    public Map rtsRj() {
        Map map = this.ivfTYNl;
        if (map != null) {
            return map;
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.ivfTYNl = identityHashMap;
        return identityHashMap;
    }

    public Object uYRSwDm(int i10) {
        Object[] objArr = this.eszJ2B0a;
        if (i10 >= objArr.length) {
            return uYRSwDm;
        }
        Object obj = objArr[i10];
        objArr[i10] = uYRSwDm;
        return obj;
    }

    public void yxejkub(int i10) {
        this.aXYSYCVY = i10;
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
