package androidx.concurrent.futures;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements kh5243.N1vNRFSd {
    public static final AAnYcst fdmP9GD;
    public static final Object vskcqLTQ;
    public volatile GU39Hcg gmzPK;
    public volatile Object njNibPNp;
    public volatile N1vNRFSd vo5p9AUA;
    public static final boolean zYD7SXW6 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", SDKConstants.FALSE));
    public static final Logger xINpNt2d = Logger.getLogger(MY3jR.class.getName());

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public AAnYcst() {
        }

        public abstract boolean aXYSYCVY(MY3jR mY3jR, Object obj, Object obj2);

        public abstract boolean eLbhX59K(MY3jR mY3jR, GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2);

        public abstract boolean eszJ2B0a(MY3jR mY3jR, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2);

        public abstract void ivfTYNl(GU39Hcg gU39Hcg, Thread thread);

        public abstract void zDWsfFRp(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public static final GU39Hcg eLbhX59K = new GU39Hcg(false);
        public volatile GU39Hcg aXYSYCVY;
        public volatile Thread eszJ2B0a;

        public GU39Hcg(boolean z10) {
        }

        public void aXYSYCVY() {
            Thread thread = this.eszJ2B0a;
            if (thread != null) {
                this.eszJ2B0a = null;
                LockSupport.unpark(thread);
            }
        }

        public void eszJ2B0a(GU39Hcg gU39Hcg) {
            MY3jR.fdmP9GD.zDWsfFRp(this, gU39Hcg);
        }

        public GU39Hcg() {
            MY3jR.fdmP9GD.ivfTYNl(this, Thread.currentThread());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final LNd998w aXYSYCVY = new LNd998w(new C0562MY3jR("Failure occurred while trying to finish a future."));
        public final Throwable eszJ2B0a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public class C0562MY3jR extends Throwable {
            public C0562MY3jR(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public LNd998w(Throwable th2) {
            this.eszJ2B0a = (Throwable) MY3jR.eTQUrp(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static final N1vNRFSd zDWsfFRp = new N1vNRFSd(null, null);
        public final Executor aXYSYCVY;
        public N1vNRFSd eLbhX59K;
        public final Runnable eszJ2B0a;

        public N1vNRFSd(Runnable runnable, Executor executor) {
            this.eszJ2B0a = runnable;
            this.aXYSYCVY = executor;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final RFQ3AA8 eLbhX59K;
        public static final RFQ3AA8 zDWsfFRp;
        public final Throwable aXYSYCVY;
        public final boolean eszJ2B0a;

        static {
            if (MY3jR.zYD7SXW6) {
                zDWsfFRp = null;
                eLbhX59K = null;
            } else {
                zDWsfFRp = new RFQ3AA8(false, null);
                eLbhX59K = new RFQ3AA8(true, null);
            }
        }

        public RFQ3AA8(boolean z10, Throwable th2) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = th2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class W7Cnq5 extends AAnYcst {
        public W7Cnq5() {
            super();
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public boolean aXYSYCVY(MY3jR mY3jR, Object obj, Object obj2) {
            synchronized (mY3jR) {
                try {
                    if (mY3jR.njNibPNp != obj) {
                        return false;
                    }
                    mY3jR.njNibPNp = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public boolean eLbhX59K(MY3jR mY3jR, GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            synchronized (mY3jR) {
                try {
                    if (mY3jR.gmzPK != gU39Hcg) {
                        return false;
                    }
                    mY3jR.gmzPK = gU39Hcg2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public boolean eszJ2B0a(MY3jR mY3jR, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
            synchronized (mY3jR) {
                try {
                    if (mY3jR.vo5p9AUA != n1vNRFSd) {
                        return false;
                    }
                    mY3jR.vo5p9AUA = n1vNRFSd2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public void ivfTYNl(GU39Hcg gU39Hcg, Thread thread) {
            gU39Hcg.eszJ2B0a = thread;
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public void zDWsfFRp(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            gU39Hcg.aXYSYCVY = gU39Hcg2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AAnYcst {
        public final AtomicReferenceFieldUpdater aXYSYCVY;
        public final AtomicReferenceFieldUpdater eLbhX59K;
        public final AtomicReferenceFieldUpdater eszJ2B0a;
        public final AtomicReferenceFieldUpdater ivfTYNl;
        public final AtomicReferenceFieldUpdater zDWsfFRp;

        public XbU7b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.eszJ2B0a = atomicReferenceFieldUpdater;
            this.aXYSYCVY = atomicReferenceFieldUpdater2;
            this.eLbhX59K = atomicReferenceFieldUpdater3;
            this.zDWsfFRp = atomicReferenceFieldUpdater4;
            this.ivfTYNl = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public boolean aXYSYCVY(MY3jR mY3jR, Object obj, Object obj2) {
            return androidx.concurrent.futures.AAnYcst.eszJ2B0a(this.ivfTYNl, mY3jR, obj, obj2);
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public boolean eLbhX59K(MY3jR mY3jR, GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            return androidx.concurrent.futures.AAnYcst.eszJ2B0a(this.eLbhX59K, mY3jR, gU39Hcg, gU39Hcg2);
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public boolean eszJ2B0a(MY3jR mY3jR, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
            return androidx.concurrent.futures.AAnYcst.eszJ2B0a(this.zDWsfFRp, mY3jR, n1vNRFSd, n1vNRFSd2);
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public void ivfTYNl(GU39Hcg gU39Hcg, Thread thread) {
            this.eszJ2B0a.lazySet(gU39Hcg, thread);
        }

        @Override // androidx.concurrent.futures.MY3jR.AAnYcst
        public void zDWsfFRp(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            this.aXYSYCVY.lazySet(gU39Hcg, gU39Hcg2);
        }
    }

    static {
        AAnYcst w7Cnq5;
        try {
            w7Cnq5 = new XbU7b(AtomicReferenceFieldUpdater.newUpdater(GU39Hcg.class, Thread.class, "eszJ2B0a"), AtomicReferenceFieldUpdater.newUpdater(GU39Hcg.class, GU39Hcg.class, "aXYSYCVY"), AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, GU39Hcg.class, "gmzPK"), AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, N1vNRFSd.class, "vo5p9AUA"), AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, Object.class, "njNibPNp"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            w7Cnq5 = new W7Cnq5();
        }
        fdmP9GD = w7Cnq5;
        if (th != null) {
            xINpNt2d.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        vskcqLTQ = new Object();
    }

    public static Object eTQUrp(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object fk0tr(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void jdF33N(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            xINpNt2d.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static CancellationException mK94T(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    public static void wtGiK9b(MY3jR mY3jR) {
        mY3jR.ceTXybVl();
        mY3jR.n84TFkA9();
        N1vNRFSd n1vNRFSdNyeBEo = mY3jR.nyeBEo(null);
        while (n1vNRFSdNyeBEo != null) {
            N1vNRFSd n1vNRFSd = n1vNRFSdNyeBEo.eLbhX59K;
            jdF33N(n1vNRFSdNyeBEo.eszJ2B0a, n1vNRFSdNyeBEo.aXYSYCVY);
            n1vNRFSdNyeBEo = n1vNRFSd;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        RFQ3AA8 rfq3aa8;
        Object obj = this.njNibPNp;
        if (obj == null) {
            if (zYD7SXW6) {
                rfq3aa8 = new RFQ3AA8(z10, new CancellationException("Future.cancel() was called."));
            } else {
                rfq3aa8 = z10 ? RFQ3AA8.eLbhX59K : RFQ3AA8.zDWsfFRp;
            }
            if (fdmP9GD.aXYSYCVY(this, obj, rfq3aa8)) {
                if (z10) {
                    z3luKc();
                }
                wtGiK9b(this);
                return true;
            }
        }
        return false;
    }

    public final void ceTXybVl() {
        GU39Hcg gU39Hcg;
        do {
            gU39Hcg = this.gmzPK;
        } while (!fdmP9GD.eLbhX59K(this, gU39Hcg, GU39Hcg.eLbhX59K));
        while (gU39Hcg != null) {
            gU39Hcg.aXYSYCVY();
            gU39Hcg = gU39Hcg.aXYSYCVY;
        }
    }

    public final void d3penA(GU39Hcg gU39Hcg) {
        gU39Hcg.eszJ2B0a = null;
        while (true) {
            GU39Hcg gU39Hcg2 = this.gmzPK;
            if (gU39Hcg2 == GU39Hcg.eLbhX59K) {
                return;
            }
            GU39Hcg gU39Hcg3 = null;
            while (gU39Hcg2 != null) {
                GU39Hcg gU39Hcg4 = gU39Hcg2.aXYSYCVY;
                if (gU39Hcg2.eszJ2B0a != null) {
                    gU39Hcg3 = gU39Hcg2;
                } else if (gU39Hcg3 != null) {
                    gU39Hcg3.aXYSYCVY = gU39Hcg4;
                    if (gU39Hcg3.eszJ2B0a == null) {
                    }
                } else if (!fdmP9GD.eLbhX59K(this, gU39Hcg2, gU39Hcg4)) {
                }
                gU39Hcg2 = gU39Hcg4;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String egsKh() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean f4bPf(Object obj) {
        if (obj == null) {
            obj = vskcqLTQ;
        }
        if (!fdmP9GD.aXYSYCVY(this, null, obj)) {
            return false;
        }
        wtGiK9b(this);
        return true;
    }

    public final Object gA0EO(Object obj) throws ExecutionException {
        if (obj instanceof RFQ3AA8) {
            throw mK94T("Task was cancelled.", ((RFQ3AA8) obj).aXYSYCVY);
        }
        if (obj instanceof LNd998w) {
            throw new ExecutionException(((LNd998w) obj).eszJ2B0a);
        }
        if (obj == vskcqLTQ) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.njNibPNp;
        if (obj != null) {
            return gA0EO(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            GU39Hcg gU39Hcg = this.gmzPK;
            if (gU39Hcg != GU39Hcg.eLbhX59K) {
                GU39Hcg gU39Hcg2 = new GU39Hcg();
                while (true) {
                    gU39Hcg2.eszJ2B0a(gU39Hcg);
                    if (fdmP9GD.eLbhX59K(this, gU39Hcg, gU39Hcg2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                d3penA(gU39Hcg2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.njNibPNp;
                            if (obj2 != null) {
                                return gA0EO(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        d3penA(gU39Hcg2);
                        break;
                    }
                    gU39Hcg = this.gmzPK;
                    if (gU39Hcg == GU39Hcg.eLbhX59K) {
                    }
                }
            }
            return gA0EO(this.njNibPNp);
        }
        while (nanos > 0) {
            Object obj3 = this.njNibPNp;
            if (obj3 != null) {
                return gA0EO(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.njNibPNp instanceof RFQ3AA8;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.njNibPNp != null;
    }

    public boolean myMyVU(Throwable th2) {
        if (!fdmP9GD.aXYSYCVY(this, null, new LNd998w((Throwable) eTQUrp(th2)))) {
            return false;
        }
        wtGiK9b(this);
        return true;
    }

    public final N1vNRFSd nyeBEo(N1vNRFSd n1vNRFSd) {
        N1vNRFSd n1vNRFSd2;
        do {
            n1vNRFSd2 = this.vo5p9AUA;
        } while (!fdmP9GD.eszJ2B0a(this, n1vNRFSd2, N1vNRFSd.zDWsfFRp));
        N1vNRFSd n1vNRFSd3 = n1vNRFSd;
        N1vNRFSd n1vNRFSd4 = n1vNRFSd2;
        while (n1vNRFSd4 != null) {
            N1vNRFSd n1vNRFSd5 = n1vNRFSd4.eLbhX59K;
            n1vNRFSd4.eLbhX59K = n1vNRFSd3;
            n1vNRFSd3 = n1vNRFSd4;
            n1vNRFSd4 = n1vNRFSd5;
        }
        return n1vNRFSd3;
    }

    public final void rJCQt16(StringBuilder sb2) {
        try {
            Object objFk0tr = fk0tr(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(sgXstV(objFk0tr));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    public final String sgXstV(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public String toString() {
        String strEgsKh;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            rJCQt16(sb2);
        } else {
            try {
                strEgsKh = egsKh();
            } catch (RuntimeException e10) {
                strEgsKh = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strEgsKh != null && !strEgsKh.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strEgsKh);
                sb2.append("]");
            } else if (isDone()) {
                rJCQt16(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean ydGaB1bU() {
        Object obj = this.njNibPNp;
        return (obj instanceof RFQ3AA8) && ((RFQ3AA8) obj).eszJ2B0a;
    }

    @Override // kh5243.N1vNRFSd
    public final void yxejkub(Runnable runnable, Executor executor) {
        eTQUrp(runnable);
        eTQUrp(executor);
        N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd != N1vNRFSd.zDWsfFRp) {
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd(runnable, executor);
            do {
                n1vNRFSd2.eLbhX59K = n1vNRFSd;
                if (fdmP9GD.eszJ2B0a(this, n1vNRFSd, n1vNRFSd2)) {
                    return;
                } else {
                    n1vNRFSd = this.vo5p9AUA;
                }
            } while (n1vNRFSd != N1vNRFSd.zDWsfFRp);
        }
        jdF33N(runnable, executor);
    }

    public void n84TFkA9() {
    }

    public void z3luKc() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.njNibPNp;
            if (obj2 != null) {
                return gA0EO(obj2);
            }
            GU39Hcg gU39Hcg = this.gmzPK;
            if (gU39Hcg != GU39Hcg.eLbhX59K) {
                GU39Hcg gU39Hcg2 = new GU39Hcg();
                do {
                    gU39Hcg2.eszJ2B0a(gU39Hcg);
                    if (fdmP9GD.eLbhX59K(this, gU39Hcg, gU39Hcg2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.njNibPNp;
                            } else {
                                d3penA(gU39Hcg2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return gA0EO(obj);
                    }
                    gU39Hcg = this.gmzPK;
                } while (gU39Hcg != GU39Hcg.eLbhX59K);
            }
            return gA0EO(this.njNibPNp);
        }
        throw new InterruptedException();
    }
}
