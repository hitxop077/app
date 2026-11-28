package p269io.netty.util;

import Ia.Gyx10a;
import Ia.O5Z56VT6;
import Ja.VVpVRy;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p269io.netty.util.internal.Bv3FS;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AXWzg4r {
    public static final int dUI84;
    public static final p269io.netty.util.internal.logging.LNd998w ivfTYNl;
    public static final int oZ7qYn;
    public static final N1vNRFSd osx7Pl0E;
    public static final boolean qLLw0g;
    public static final int rjljd6i;
    public static final boolean zPJpxWz;
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final Gyx10a zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Gyx10a {
        public AAnYcst() {
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public W7Cnq5 ivfTYNl() {
            return new W7Cnq5(AXWzg4r.this.eszJ2B0a, AXWzg4r.this.aXYSYCVY, AXWzg4r.this.eLbhX59K);
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public void dUI84(W7Cnq5 w7Cnq5) {
            super.dUI84(w7Cnq5);
            VVpVRy vVpVRy = w7Cnq5.ivfTYNl;
            w7Cnq5.ivfTYNl = null;
            w7Cnq5.zDWsfFRp = null;
            vVpVRy.clear();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends N1vNRFSd {
        public static final AtomicIntegerFieldUpdater zDWsfFRp = AtomicIntegerFieldUpdater.newUpdater(LNd998w.class, "eszJ2B0a");
        public final W7Cnq5 aXYSYCVY;
        public Object eLbhX59K;
        public volatile int eszJ2B0a;

        public LNd998w(W7Cnq5 w7Cnq5) {
            super(null);
            this.aXYSYCVY = w7Cnq5;
        }

        public Object aXYSYCVY() {
            return this.eLbhX59K;
        }

        public void eLbhX59K(Object obj) {
            this.eLbhX59K = obj;
        }

        @Override // io.netty.util.AXWzg4r.N1vNRFSd
        public void eszJ2B0a(Object obj) {
            if (obj != this.eLbhX59K) {
                throw new IllegalArgumentException("object does not belong to handle");
            }
            this.aXYSYCVY.oZ7qYn(this, false);
        }

        public void ivfTYNl() {
            zDWsfFRp.lazySet(this, 0);
        }

        @Override // io.netty.util.internal.Bv3FS.MY3jR
        public void nyeBEo(Object obj) {
            if (obj != this.eLbhX59K) {
                throw new IllegalArgumentException("object does not belong to handle");
            }
            this.aXYSYCVY.oZ7qYn(this, true);
        }

        public void osx7Pl0E() {
            if (this.eszJ2B0a == 1) {
                throw new IllegalStateException("Object has been recycled already.");
            }
            zDWsfFRp.lazySet(this, 1);
        }

        public void zDWsfFRp() {
            if (zDWsfFRp.getAndSet(this, 1) == 1) {
                throw new IllegalStateException("Object has been recycled already.");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd implements XbU7b {
        public /* synthetic */ N1vNRFSd(MY3jR mY3jR) {
            this();
        }

        public abstract void eszJ2B0a(Object obj);

        public N1vNRFSd() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements VVpVRy {
        public final Queue njNibPNp = new ArrayDeque();
        public final int vo5p9AUA;

        public RFQ3AA8(int i10) {
            this.vo5p9AUA = i10;
        }

        @Override // Ja.VVpVRy
        public Object aXYSYCVY() {
            return poll();
        }

        @Override // Ja.VVpVRy, java.util.AbstractCollection, java.util.Collection
        public synchronized void clear() {
            this.njNibPNp.clear();
        }

        public synchronized boolean eszJ2B0a(Object obj) {
            if (this.njNibPNp.size() == this.vo5p9AUA) {
                return false;
            }
            return this.njNibPNp.offer(obj);
        }

        @Override // Ja.VVpVRy
        public boolean ivfTYNl(Object obj) {
            return eszJ2B0a(obj);
        }

        @Override // Ja.VVpVRy
        public synchronized Object poll() {
            return this.njNibPNp.poll();
        }

        @Override // Ja.VVpVRy
        public int qLLw0g(VVpVRy.MY3jR mY3jR, int i10) {
            int i11 = 0;
            while (i11 < i10) {
                Object objPoll = poll();
                if (objPoll == null) {
                    break;
                }
                mY3jR.accept(objPoll);
                i11++;
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements VVpVRy.MY3jR {
        public final int aXYSYCVY;
        public final ArrayDeque eLbhX59K;
        public final int eszJ2B0a;
        public volatile VVpVRy ivfTYNl;
        public int osx7Pl0E;
        public volatile Thread zDWsfFRp;

        public W7Cnq5(int i10, int i11, int i12) {
            this.eszJ2B0a = i11;
            this.aXYSYCVY = i12;
            this.eLbhX59K = new ArrayDeque(i12);
            Thread threadCurrentThread = Thread.currentThread();
            if (AXWzg4r.qLLw0g && !(threadCurrentThread instanceof O5Z56VT6)) {
                threadCurrentThread = null;
            }
            this.zDWsfFRp = threadCurrentThread;
            if (AXWzg4r.zPJpxWz) {
                this.ivfTYNl = new RFQ3AA8(i10);
            } else {
                this.ivfTYNl = (VVpVRy) U080F.zgyCN88q(i12, i10);
            }
            this.osx7Pl0E = i11;
        }

        public static boolean osx7Pl0E(Thread thread) {
            if (U080F.kOOHmYh()) {
                return !thread.isAlive();
            }
            return thread.getState() == Thread.State.TERMINATED;
        }

        public LNd998w dUI84() {
            int i10 = this.osx7Pl0E + 1;
            this.osx7Pl0E = i10;
            if (i10 < this.eszJ2B0a) {
                return null;
            }
            this.osx7Pl0E = 0;
            return new LNd998w(this);
        }

        @Override // Ja.VVpVRy.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void accept(LNd998w lNd998w) {
            this.eLbhX59K.addLast(lNd998w);
        }

        public LNd998w ivfTYNl() {
            VVpVRy vVpVRy = this.ivfTYNl;
            if (vVpVRy == null) {
                return null;
            }
            if (this.eLbhX59K.isEmpty()) {
                vVpVRy.qLLw0g(this, this.aXYSYCVY);
            }
            LNd998w lNd998w = (LNd998w) this.eLbhX59K.pollLast();
            if (lNd998w != null) {
                lNd998w.ivfTYNl();
            }
            return lNd998w;
        }

        public void oZ7qYn(LNd998w lNd998w, boolean z10) {
            if (z10) {
                lNd998w.zDWsfFRp();
            } else {
                lNd998w.osx7Pl0E();
            }
            Thread thread = this.zDWsfFRp;
            if (thread != null && Thread.currentThread() == thread && this.eLbhX59K.size() < this.aXYSYCVY) {
                accept(lNd998w);
                return;
            }
            if (thread != null && osx7Pl0E(thread)) {
                this.zDWsfFRp = null;
                this.ivfTYNl = null;
            } else {
                VVpVRy vVpVRy = this.ivfTYNl;
                if (vVpVRy != null) {
                    vVpVRy.ivfTYNl(lNd998w);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b extends Bv3FS.MY3jR {
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(AXWzg4r.class);
        ivfTYNl = lNd998wAXYSYCVY;
        osx7Pl0E = new MY3jR();
        int iIvfTYNl = LksRT6.ivfTYNl("io.netty.recycler.maxCapacityPerThread", LksRT6.ivfTYNl("io.netty.recycler.maxCapacity", 4096));
        int i10 = iIvfTYNl >= 0 ? iIvfTYNl : 4096;
        dUI84 = i10;
        int iIvfTYNl2 = LksRT6.ivfTYNl("io.netty.recycler.chunkSize", 32);
        rjljd6i = iIvfTYNl2;
        int iMax = Math.max(0, LksRT6.ivfTYNl("io.netty.recycler.ratio", 8));
        oZ7qYn = iMax;
        boolean zZDWsfFRp = LksRT6.zDWsfFRp("io.netty.recycler.blocking", false);
        zPJpxWz = zZDWsfFRp;
        boolean zZDWsfFRp2 = LksRT6.zDWsfFRp("io.netty.recycler.batchFastThreadLocalOnly", true);
        qLLw0g = zZDWsfFRp2;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            if (i10 == 0) {
                lNd998wAXYSYCVY.debug("-Dio.netty.recycler.maxCapacityPerThread: disabled");
                lNd998wAXYSYCVY.debug("-Dio.netty.recycler.ratio: disabled");
                lNd998wAXYSYCVY.debug("-Dio.netty.recycler.chunkSize: disabled");
                lNd998wAXYSYCVY.debug("-Dio.netty.recycler.blocking: disabled");
                lNd998wAXYSYCVY.debug("-Dio.netty.recycler.batchFastThreadLocalOnly: disabled");
                return;
            }
            lNd998wAXYSYCVY.debug("-Dio.netty.recycler.maxCapacityPerThread: {}", Integer.valueOf(i10));
            lNd998wAXYSYCVY.debug("-Dio.netty.recycler.ratio: {}", Integer.valueOf(iMax));
            lNd998wAXYSYCVY.debug("-Dio.netty.recycler.chunkSize: {}", Integer.valueOf(iIvfTYNl2));
            lNd998wAXYSYCVY.debug("-Dio.netty.recycler.blocking: {}", Boolean.valueOf(zZDWsfFRp));
            lNd998wAXYSYCVY.debug("-Dio.netty.recycler.batchFastThreadLocalOnly: {}", Boolean.valueOf(zZDWsfFRp2));
        }
    }

    public AXWzg4r() {
        this(dUI84);
    }

    public abstract Object dUI84(XbU7b xbU7b);

    public final Object osx7Pl0E() {
        if (this.eszJ2B0a == 0 || U080F.dhljW(Thread.currentThread())) {
            return dUI84(osx7Pl0E);
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) this.zDWsfFRp.aXYSYCVY();
        LNd998w lNd998wIvfTYNl = w7Cnq5.ivfTYNl();
        if (lNd998wIvfTYNl != null) {
            return lNd998wIvfTYNl.aXYSYCVY();
        }
        LNd998w lNd998wDUI84 = w7Cnq5.dUI84();
        if (lNd998wDUI84 == null) {
            return dUI84(osx7Pl0E);
        }
        Object objDUI84 = dUI84(lNd998wDUI84);
        lNd998wDUI84.eLbhX59K(objDUI84);
        return objDUI84;
    }

    public AXWzg4r(int i10) {
        this(i10, oZ7qYn, rjljd6i);
    }

    public AXWzg4r(int i10, int i11, int i12) {
        this.zDWsfFRp = new AAnYcst();
        this.aXYSYCVY = Math.max(0, i11);
        if (i10 <= 0) {
            this.eszJ2B0a = 0;
            this.eLbhX59K = 0;
        } else {
            int iMax = Math.max(4, i10);
            this.eszJ2B0a = iMax;
            this.eLbhX59K = Math.max(2, Math.min(i12, iMax >> 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends N1vNRFSd {
        public MY3jR() {
            super(null);
        }

        public String toString() {
            return "NOOP_HANDLE";
        }

        @Override // io.netty.util.AXWzg4r.N1vNRFSd
        public void eszJ2B0a(Object obj) {
        }

        @Override // io.netty.util.internal.Bv3FS.MY3jR
        public void nyeBEo(Object obj) {
        }
    }
}
