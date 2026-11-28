package Ia;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Lx1jI extends Ia.RFQ3AA8 implements PGzD6265 {
    public static final RFQ3AA8 bBHqyf;
    public static final StackTraceElement[] xnFvJEz;
    public boolean fdmP9GD;
    public JmXmcSi gmzPK;
    public volatile Object njNibPNp;
    public final VVpVRy vo5p9AUA;
    public short xINpNt2d;
    public HicDZW zYD7SXW6;
    public static final p269io.netty.util.internal.logging.LNd998w vskcqLTQ = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(Lx1jI.class);
    public static final p269io.netty.util.internal.logging.LNd998w pz7TsV = p269io.netty.util.internal.logging.N1vNRFSd.eLbhX59K(Lx1jI.class.getName() + ".rejectedExecution");
    public static final int dNE3s = Math.min(8, p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.defaultPromise.maxListenerStackDepth", 8));
    public static final AtomicReferenceFieldUpdater i2VlO = AtomicReferenceFieldUpdater.newUpdater(Lx1jI.class, Object.class, "njNibPNp");
    public static final Object zigsCJW = new Object();
    public static final Object ca3iT = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        public final /* synthetic */ AXWzg4r njNibPNp;
        public final /* synthetic */ JmXmcSi vo5p9AUA;

        public AAnYcst(AXWzg4r aXWzg4r, JmXmcSi jmXmcSi) {
            this.njNibPNp = aXWzg4r;
            this.vo5p9AUA = jmXmcSi;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lx1jI.aNB31q(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends CancellationException {
        private static final long serialVersionUID = 2794674970981187807L;

        private LNd998w() {
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            setStackTrace(Lx1jI.xnFvJEz);
            return this;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return CancellationException.class.getName();
        }

        public /* synthetic */ LNd998w(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Lx1jI.this.hOK23P5();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final Throwable eszJ2B0a;

        public RFQ3AA8(Throwable th2) {
            this.eszJ2B0a = th2;
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(N1vNRFSd.newInstance(Lx1jI.class, "cancel(...)"));
        bBHqyf = rfq3aa8;
        xnFvJEz = rfq3aa8.eszJ2B0a.getStackTrace();
    }

    public Lx1jI(VVpVRy vVpVRy) {
        this.vo5p9AUA = (VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "executor");
    }

    public static void aNB31q(AXWzg4r aXWzg4r, JmXmcSi jmXmcSi) {
        try {
            jmXmcSi.eszJ2B0a(aXWzg4r);
        } catch (Throwable th2) {
            if (vskcqLTQ.isWarnEnabled()) {
                vskcqLTQ.warn("An exception was thrown by " + jmXmcSi.getClass().getName() + ".operationComplete()", th2);
            }
        }
    }

    public static void bzHsCEa(VVpVRy vVpVRy, Runnable runnable) {
        try {
            vVpVRy.execute(runnable);
        } catch (Throwable th2) {
            pz7TsV.error("Failed to submit a listener notification task. Event loop shut down?", th2);
        }
    }

    public static void fIz14cTt(VVpVRy vVpVRy, AXWzg4r aXWzg4r, JmXmcSi jmXmcSi) {
        p269io.netty.util.internal.W7Cnq5 w7Cnq5IvfTYNl;
        int iZDWsfFRp;
        if (!vVpVRy.jNLC3lHE() || (iZDWsfFRp = (w7Cnq5IvfTYNl = p269io.netty.util.internal.W7Cnq5.ivfTYNl()).zDWsfFRp()) >= dNE3s) {
            bzHsCEa(vVpVRy, new AAnYcst(aXWzg4r, jmXmcSi));
            return;
        }
        w7Cnq5IvfTYNl.yxejkub(iZDWsfFRp + 1);
        try {
            aNB31q(aXWzg4r, jmXmcSi);
        } finally {
            w7Cnq5IvfTYNl.yxejkub(iZDWsfFRp);
        }
    }

    public static boolean myMyVU(Object obj) {
        return (obj instanceof RFQ3AA8) && (((RFQ3AA8) obj).eszJ2B0a instanceof CancellationException);
    }

    public static boolean sgXstV(Object obj) {
        return (obj == null || obj == ca3iT) ? false : true;
    }

    public static void ydGaB1bU(VVpVRy vVpVRy, AXWzg4r aXWzg4r, JmXmcSi jmXmcSi) {
        fIz14cTt((VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "eventExecutor"), (AXWzg4r) p269io.netty.util.internal.VVpVRy.eLbhX59K(aXWzg4r, "future"), (JmXmcSi) p269io.netty.util.internal.VVpVRy.eLbhX59K(jmXmcSi, "listener"));
    }

    public StringBuilder akPTh9t() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(this));
        sb2.append('@');
        sb2.append(Integer.toHexString(hashCode()));
        Object obj = this.njNibPNp;
        if (obj == zigsCJW) {
            sb2.append("(success)");
            return sb2;
        }
        if (obj == ca3iT) {
            sb2.append("(uncancellable)");
            return sb2;
        }
        if (obj instanceof RFQ3AA8) {
            sb2.append("(failure: ");
            sb2.append(((RFQ3AA8) obj).eszJ2B0a);
            sb2.append(')');
            return sb2;
        }
        if (obj == null) {
            sb2.append("(incomplete)");
            return sb2;
        }
        sb2.append("(success: ");
        sb2.append(obj);
        sb2.append(')');
        return sb2;
    }

    @Override // Ia.AXWzg4r
    public Object bsO5Vo() {
        Object obj = this.njNibPNp;
        if ((obj instanceof RFQ3AA8) || obj == zigsCJW || obj == ca3iT) {
            return null;
        }
        return obj;
    }

    @Override // Ia.AXWzg4r, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(i2VlO, this, null, bBHqyf)) {
            return false;
        }
        if (!egsKh()) {
            return true;
        }
        m7KrVcu();
        return true;
    }

    public final void ceTXybVl() {
        this.xINpNt2d = (short) (this.xINpNt2d - 1);
    }

    public VVpVRy d3penA() {
        return this.vo5p9AUA;
    }

    public PGzD6265 eImdmIyv(Object obj) {
        if (kOOHmYh(obj)) {
            return this;
        }
        throw new IllegalStateException("complete already: " + this);
    }

    public final synchronized boolean egsKh() {
        try {
            if (this.xINpNt2d > 0) {
                notifyAll();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (this.gmzPK == null && this.zYD7SXW6 == null) ? false : true;
    }

    public final void f4bPf() {
        short s10 = this.xINpNt2d;
        if (s10 != Short.MAX_VALUE) {
            this.xINpNt2d = (short) (s10 + 1);
            return;
        }
        throw new IllegalStateException("too many waiters: " + this);
    }

    public final Throwable fk0tr(Object obj) {
        MY3jR mY3jR = null;
        if (!(obj instanceof RFQ3AA8)) {
            return null;
        }
        RFQ3AA8 rfq3aa8 = bBHqyf;
        if (obj == rfq3aa8) {
            LNd998w lNd998w = new LNd998w(mY3jR);
            if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(i2VlO, this, rfq3aa8, new RFQ3AA8(lNd998w))) {
                return lNd998w;
            }
            obj = this.njNibPNp;
        }
        return ((RFQ3AA8) obj).eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x008b A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:38:0x005f, B:41:0x0069, B:56:0x008b, B:57:0x0092, B:52:0x0080, B:53:0x0087), top: B:64:0x0030 }] */
    public final boolean gA0EO(long j10, boolean z10) throws InterruptedException {
        boolean z11 = true;
        if (isDone()) {
            return true;
        }
        if (j10 <= 0) {
            return isDone();
        }
        if (z10 && Thread.interrupted()) {
            throw new InterruptedException(toString());
        }
        z3luKc();
        long jNanoTime = System.nanoTime();
        synchronized (this) {
            boolean z12 = false;
            long jNanoTime2 = j10;
            while (!isDone() && jNanoTime2 > 0) {
                try {
                    try {
                        f4bPf();
                        try {
                            try {
                                wait(jNanoTime2 / 1000000, (int) (jNanoTime2 % 1000000));
                                ceTXybVl();
                            } catch (Throwable th2) {
                                ceTXybVl();
                                throw th2;
                            }
                        } catch (InterruptedException e10) {
                            if (z10) {
                                throw e10;
                            }
                            try {
                                ceTXybVl();
                                z12 = true;
                            } catch (Throwable th3) {
                                th = th3;
                                if (z11) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (isDone()) {
                            if (z12) {
                                Thread.currentThread().interrupt();
                            }
                            return true;
                        }
                        jNanoTime2 = j10 - (System.nanoTime() - jNanoTime);
                    } catch (Throwable th4) {
                        th = th4;
                        z11 = z12;
                        if (z11) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            boolean zIsDone = isDone();
            if (z12) {
                Thread.currentThread().interrupt();
            }
            return zIsDone;
        }
    }

    public final void gOqrBax(JmXmcSi jmXmcSi) {
        if (this.gmzPK == jmXmcSi) {
            this.gmzPK = null;
            return;
        }
        HicDZW hicDZW = this.zYD7SXW6;
        if (hicDZW != null) {
            hicDZW.eLbhX59K(jmXmcSi);
            if (this.zYD7SXW6.zDWsfFRp() == 0) {
                this.zYD7SXW6 = null;
            }
        }
    }

    @Override // Ia.RFQ3AA8, java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        Object obj = this.njNibPNp;
        if (!sgXstV(obj)) {
            c1pvtY();
            obj = this.njNibPNp;
        }
        if (obj == zigsCJW || obj == ca3iT) {
            return null;
        }
        Throwable thFk0tr = fk0tr(obj);
        if (thFk0tr == null) {
            return obj;
        }
        if (thFk0tr instanceof CancellationException) {
            throw ((CancellationException) thFk0tr);
        }
        throw new ExecutionException(thFk0tr);
    }

    public final void hOK23P5() {
        synchronized (this) {
            try {
                JmXmcSi jmXmcSi = this.gmzPK;
                HicDZW hicDZW = this.zYD7SXW6;
                if (!this.fdmP9GD && (jmXmcSi != null || hicDZW != null)) {
                    this.fdmP9GD = true;
                    if (jmXmcSi != null) {
                        this.gmzPK = null;
                    } else {
                        this.zYD7SXW6 = null;
                    }
                    while (true) {
                        if (jmXmcSi != null) {
                            aNB31q(this, jmXmcSi);
                        } else {
                            rrOpSI(hicDZW);
                        }
                        synchronized (this) {
                            try {
                                jmXmcSi = this.gmzPK;
                                if (jmXmcSi == null && this.zYD7SXW6 == null) {
                                    this.fdmP9GD = false;
                                    return;
                                }
                                hicDZW = this.zYD7SXW6;
                                if (jmXmcSi != null) {
                                    this.gmzPK = null;
                                } else {
                                    this.zYD7SXW6 = null;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return myMyVU(this.njNibPNp);
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return sgXstV(this.njNibPNp);
    }

    @Override // Ia.AXWzg4r
    public boolean jAM6dcNA() {
        Object obj = this.njNibPNp;
        return (obj == null || obj == ca3iT || (obj instanceof RFQ3AA8)) ? false : true;
    }

    public final boolean jNLC3lHE(Throwable th2) {
        return wZvYQ(new RFQ3AA8((Throwable) p269io.netty.util.internal.VVpVRy.eLbhX59K(th2, "cause")));
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
    public PGzD6265 c1pvtY() throws InterruptedException {
        if (isDone()) {
            return this;
        }
        if (Thread.interrupted()) {
            throw new InterruptedException(toString());
        }
        z3luKc();
        synchronized (this) {
            while (!isDone()) {
                try {
                    f4bPf();
                    try {
                        wait();
                        ceTXybVl();
                    } catch (Throwable th2) {
                        ceTXybVl();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return this;
    }

    public final boolean kOOHmYh(Object obj) {
        if (obj == null) {
            obj = zigsCJW;
        }
        return wZvYQ(obj);
    }

    public final void m7KrVcu() {
        p269io.netty.util.internal.W7Cnq5 w7Cnq5IvfTYNl;
        int iZDWsfFRp;
        VVpVRy vVpVRyD3penA = d3penA();
        if (!vVpVRyD3penA.jNLC3lHE() || (iZDWsfFRp = (w7Cnq5IvfTYNl = p269io.netty.util.internal.W7Cnq5.ivfTYNl()).zDWsfFRp()) >= dNE3s) {
            bzHsCEa(vVpVRyD3penA, new MY3jR());
            return;
        }
        w7Cnq5IvfTYNl.yxejkub(iZDWsfFRp + 1);
        try {
            hOK23P5();
        } finally {
            w7Cnq5IvfTYNl.yxejkub(iZDWsfFRp);
        }
    }

    public PGzD6265 oZ7qYn(Throwable th2) {
        if (jNLC3lHE(th2)) {
            return this;
        }
        throw new IllegalStateException("complete already: " + this, th2);
    }

    @Override // Ia.AXWzg4r
    public Throwable osx7Pl0E() {
        return fk0tr(this.njNibPNp);
    }

    public boolean oyaOvpOs(Throwable th2) {
        return jNLC3lHE(th2);
    }

    public boolean q1ORKN(Object obj) {
        return kOOHmYh(obj);
    }

    @Override // Ia.AXWzg4r
    public boolean rjljd6i(long j10, TimeUnit timeUnit) {
        return gA0EO(timeUnit.toNanos(j10), true);
    }

    public final void rrOpSI(HicDZW hicDZW) {
        JmXmcSi[] jmXmcSiArrAXYSYCVY = hicDZW.aXYSYCVY();
        int iZDWsfFRp = hicDZW.zDWsfFRp();
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            aNB31q(this, jmXmcSiArrAXYSYCVY[i10]);
        }
    }

    @Override // Ia.PGzD6265
    public boolean rtsRj() {
        if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(i2VlO, this, null, ca3iT)) {
            return true;
        }
        Object obj = this.njNibPNp;
        return (sgXstV(obj) && myMyVU(obj)) ? false : true;
    }

    public String toString() {
        return akPTh9t().toString();
    }

    public final boolean wZvYQ(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i2VlO;
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, null, obj) && !androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, ca3iT, obj)) {
            return false;
        }
        if (!egsKh()) {
            return true;
        }
        m7KrVcu();
        return true;
    }

    public final void wtGiK9b(JmXmcSi jmXmcSi) {
        JmXmcSi jmXmcSi2 = this.gmzPK;
        if (jmXmcSi2 != null) {
            this.zYD7SXW6 = new HicDZW(jmXmcSi2, jmXmcSi);
            this.gmzPK = null;
            return;
        }
        HicDZW hicDZW = this.zYD7SXW6;
        if (hicDZW == null) {
            this.gmzPK = jmXmcSi;
        } else {
            hicDZW.eszJ2B0a(jmXmcSi);
        }
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: yiLiUsMh, reason: merged with bridge method [inline-methods] */
    public PGzD6265 uTIfLNK0(JmXmcSi jmXmcSi) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(jmXmcSi, "listener");
        synchronized (this) {
            gOqrBax(jmXmcSi);
        }
        return this;
    }

    public void z3luKc() {
        VVpVRy vVpVRyD3penA = d3penA();
        if (vVpVRyD3penA != null && vVpVRyD3penA.jNLC3lHE()) {
            throw new Ia.N1vNRFSd(toString());
        }
    }

    @Override // Ia.AXWzg4r
    public PGzD6265 eszJ2B0a(JmXmcSi jmXmcSi) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(jmXmcSi, "listener");
        synchronized (this) {
            wtGiK9b(jmXmcSi);
        }
        if (isDone()) {
            m7KrVcu();
        }
        return this;
    }

    public Lx1jI() {
        this.vo5p9AUA = null;
    }

    @Override // Ia.RFQ3AA8, java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        Object obj = this.njNibPNp;
        if (!sgXstV(obj)) {
            if (rjljd6i(j10, timeUnit)) {
                obj = this.njNibPNp;
            } else {
                throw new TimeoutException("timeout after " + j10 + " " + timeUnit.name().toLowerCase(Locale.ENGLISH));
            }
        }
        if (obj == zigsCJW || obj == ca3iT) {
            return null;
        }
        Throwable thFk0tr = fk0tr(obj);
        if (thFk0tr == null) {
            return obj;
        }
        if (thFk0tr instanceof CancellationException) {
            throw ((CancellationException) thFk0tr);
        }
        throw new ExecutionException(thFk0tr);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends CancellationException {
        private static final long serialVersionUID = -2974906711413716191L;

        private N1vNRFSd() {
        }

        public static N1vNRFSd newInstance(Class<?> cls, String str) {
            return (N1vNRFSd) p269io.netty.util.internal.PGzD6265.zDWsfFRp(new N1vNRFSd(), cls, str);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
