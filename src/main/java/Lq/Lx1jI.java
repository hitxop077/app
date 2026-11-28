package Lq;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI implements HicDZW {
    public final Kq.LNd998w aXYSYCVY;
    public final long eLbhX59K;
    public final JmXmcSi eszJ2B0a;
    public final CopyOnWriteArrayList ivfTYNl;
    public final BlockingQueue osx7Pl0E;
    public long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Kq.MY3jR {
        public final /* synthetic */ JmXmcSi.AAnYcst ivfTYNl;
        public final /* synthetic */ Lx1jI osx7Pl0E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, JmXmcSi.AAnYcst aAnYcst, Lx1jI lx1jI) {
            super(str, false, 2, null);
            this.ivfTYNl = aAnYcst;
            this.osx7Pl0E = lx1jI;
        }

        @Override // Kq.MY3jR
        public long osx7Pl0E() throws InterruptedException {
            JmXmcSi.MY3jR mY3jR;
            try {
                mY3jR = this.ivfTYNl.dUI84();
            } catch (Throwable th2) {
                mY3jR = new JmXmcSi.MY3jR(this.ivfTYNl, null, th2, 2, null);
            }
            if (!this.osx7Pl0E.ivfTYNl.contains(this.ivfTYNl)) {
                return -1L;
            }
            this.osx7Pl0E.osx7Pl0E.put(mY3jR);
            return -1L;
        }
    }

    public Lx1jI(JmXmcSi routePlanner, Kq.LNd998w taskRunner) {
        Intrinsics.checkNotNullParameter(routePlanner, "routePlanner");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.eszJ2B0a = routePlanner;
        this.aXYSYCVY = taskRunner;
        this.eLbhX59K = TimeUnit.MILLISECONDS.toNanos(250L);
        this.zDWsfFRp = Long.MIN_VALUE;
        this.ivfTYNl = new CopyOnWriteArrayList();
        this.osx7Pl0E = taskRunner.oZ7qYn().osx7Pl0E(new LinkedBlockingDeque());
    }

    @Override // Lq.HicDZW
    public JmXmcSi aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final JmXmcSi.MY3jR dUI84() {
        JmXmcSi.AAnYcst jqavh;
        if (JmXmcSi.ivfTYNl(aXYSYCVY(), null, 1, null)) {
            try {
                jqavh = aXYSYCVY().osx7Pl0E();
            } catch (Throwable th2) {
                jqavh = new JQAVH(th2);
            }
            if (jqavh.eszJ2B0a()) {
                return new JmXmcSi.MY3jR(jqavh, null, null, 6, null);
            }
            if (jqavh instanceof JQAVH) {
                return ((JQAVH) jqavh).zDWsfFRp();
            }
            this.ivfTYNl.add(jqavh);
            Kq.RFQ3AA8.uTIfLNK0(this.aXYSYCVY.qLLw0g(), new MY3jR(Hq.Lx1jI.eLbhX59K + " connect " + aXYSYCVY().zDWsfFRp().url().redact(), jqavh, this), 0L, 2, null);
        }
        return null;
    }

    @Override // Lq.HicDZW
    public U080F eszJ2B0a() throws IOException {
        JmXmcSi.MY3jR mY3jRDUI84;
        long j10;
        IOException iOException = null;
        while (true) {
            try {
                if (this.ivfTYNl.isEmpty() && !JmXmcSi.ivfTYNl(aXYSYCVY(), null, 1, null)) {
                    osx7Pl0E();
                    Intrinsics.checkNotNull(iOException);
                    throw iOException;
                }
                if (aXYSYCVY().isCanceled()) {
                    throw new IOException("Canceled");
                }
                long jAXYSYCVY = this.aXYSYCVY.oZ7qYn().aXYSYCVY();
                long j11 = this.zDWsfFRp - jAXYSYCVY;
                if (this.ivfTYNl.isEmpty() || j11 <= 0) {
                    mY3jRDUI84 = dUI84();
                    j10 = this.eLbhX59K;
                    this.zDWsfFRp = jAXYSYCVY + j10;
                } else {
                    j10 = j11;
                    mY3jRDUI84 = null;
                }
                if (mY3jRDUI84 != null || (mY3jRDUI84 = ivfTYNl(j10, TimeUnit.NANOSECONDS)) != null) {
                    if (mY3jRDUI84.osx7Pl0E()) {
                        osx7Pl0E();
                        if (!mY3jRDUI84.zDWsfFRp().eszJ2B0a()) {
                            mY3jRDUI84 = mY3jRDUI84.zDWsfFRp().ivfTYNl();
                        }
                        if (mY3jRDUI84.osx7Pl0E()) {
                            U080F u080fAXYSYCVY = mY3jRDUI84.zDWsfFRp().aXYSYCVY();
                            osx7Pl0E();
                            return u080fAXYSYCVY;
                        }
                    }
                    Throwable thIvfTYNl = mY3jRDUI84.ivfTYNl();
                    if (thIvfTYNl != null) {
                        if (!(thIvfTYNl instanceof IOException)) {
                            throw thIvfTYNl;
                        }
                        if (iOException == null) {
                            iOException = (IOException) thIvfTYNl;
                        } else {
                            ExceptionsKt.addSuppressed(iOException, thIvfTYNl);
                        }
                    }
                    JmXmcSi.AAnYcst aAnYcstELbhX59K = mY3jRDUI84.eLbhX59K();
                    if (aAnYcstELbhX59K != null) {
                        aXYSYCVY().aXYSYCVY().addFirst(aAnYcstELbhX59K);
                    }
                }
            } catch (Throwable th2) {
                osx7Pl0E();
                throw th2;
            }
        }
    }

    public final JmXmcSi.MY3jR ivfTYNl(long j10, TimeUnit timeUnit) {
        JmXmcSi.MY3jR mY3jR;
        if (this.ivfTYNl.isEmpty() || (mY3jR = (JmXmcSi.MY3jR) this.osx7Pl0E.poll(j10, timeUnit)) == null) {
            return null;
        }
        this.ivfTYNl.remove(mY3jR.zDWsfFRp());
        return mY3jR;
    }

    public final void osx7Pl0E() {
        Iterator it2 = this.ivfTYNl.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            JmXmcSi.AAnYcst aAnYcst = (JmXmcSi.AAnYcst) it2.next();
            aAnYcst.cancel();
            JmXmcSi.AAnYcst aAnYcstRetry = aAnYcst.retry();
            if (aAnYcstRetry != null) {
                aXYSYCVY().aXYSYCVY().addLast(aAnYcstRetry);
            }
        }
        this.ivfTYNl.clear();
    }
}
