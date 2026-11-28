package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Locale;
import java.util.Objects;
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
/* JADX INFO: loaded from: classes8.dex */
public abstract class GAJbYy extends ZwLPSrZ implements Uax1Qkb {
    public static final S104V fdmP9GD;
    public static final Object vskcqLTQ;
    public static final PUGL0nwi xINpNt2d;
    public static final boolean zYD7SXW6;
    public volatile LV4CzgpJ gmzPK;
    public volatile Object njNibPNp;
    public volatile DuA2vx vo5p9AUA;

    static {
        boolean z10;
        Throwable th2;
        S104V ezDLb;
        Throwable th3;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", SDKConstants.FALSE));
        } catch (SecurityException unused) {
            z10 = false;
        }
        zYD7SXW6 = z10;
        xINpNt2d = new PUGL0nwi(GAJbYy.class);
        byte b10 = 0;
        try {
            ezDLb = new SiyNFU(null);
            th2 = null;
            th3 = null;
        } catch (Error | Exception e10) {
            try {
                th2 = null;
                th3 = e10;
                ezDLb = new ArqY6z(AtomicReferenceFieldUpdater.newUpdater(LV4CzgpJ.class, Thread.class, "eszJ2B0a"), AtomicReferenceFieldUpdater.newUpdater(LV4CzgpJ.class, LV4CzgpJ.class, "aXYSYCVY"), AtomicReferenceFieldUpdater.newUpdater(GAJbYy.class, LV4CzgpJ.class, "gmzPK"), AtomicReferenceFieldUpdater.newUpdater(GAJbYy.class, DuA2vx.class, "vo5p9AUA"), AtomicReferenceFieldUpdater.newUpdater(GAJbYy.class, Object.class, "njNibPNp"));
            } catch (Error | Exception e11) {
                th2 = e11;
                ezDLb = new EzDLb(b10 == true ? 1 : 0);
                th3 = e10;
            }
        }
        fdmP9GD = ezDLb;
        if (th2 != null) {
            PUGL0nwi pUGL0nwi = xINpNt2d;
            Logger loggerEszJ2B0a = pUGL0nwi.eszJ2B0a();
            Level level = Level.SEVERE;
            loggerEszJ2B0a.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            pUGL0nwi.eszJ2B0a().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        vskcqLTQ = new Object();
    }

    public static final Object aNB31q(Object obj) throws ExecutionException {
        if (obj instanceof Xad7syi) {
            Throwable th2 = ((Xad7syi) obj).aXYSYCVY;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof MHwrO) {
            throw new ExecutionException(((MHwrO) obj).eszJ2B0a);
        }
        if (obj == vskcqLTQ) {
            return null;
        }
        return obj;
    }

    public static Object egsKh(Future future) {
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

    public static void myMyVU(GAJbYy gAJbYy, boolean z10) {
        DuA2vx duA2vx = null;
        while (true) {
            for (LV4CzgpJ lV4CzgpJAXYSYCVY = fdmP9GD.aXYSYCVY(gAJbYy, LV4CzgpJ.eLbhX59K); lV4CzgpJAXYSYCVY != null; lV4CzgpJAXYSYCVY = lV4CzgpJAXYSYCVY.aXYSYCVY) {
                Thread thread = lV4CzgpJAXYSYCVY.eszJ2B0a;
                if (thread != null) {
                    lV4CzgpJAXYSYCVY.eszJ2B0a = null;
                    LockSupport.unpark(thread);
                }
            }
            gAJbYy.wtGiK9b();
            DuA2vx duA2vx2 = duA2vx;
            DuA2vx duA2vxEszJ2B0a = fdmP9GD.eszJ2B0a(gAJbYy, DuA2vx.zDWsfFRp);
            DuA2vx duA2vx3 = duA2vx2;
            while (duA2vxEszJ2B0a != null) {
                DuA2vx duA2vx4 = duA2vxEszJ2B0a.eLbhX59K;
                duA2vxEszJ2B0a.eLbhX59K = duA2vx3;
                duA2vx3 = duA2vxEszJ2B0a;
                duA2vxEszJ2B0a = duA2vx4;
            }
            while (duA2vx3 != null) {
                Runnable runnable = duA2vx3.eszJ2B0a;
                DuA2vx duA2vx5 = duA2vx3.eLbhX59K;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof ANdw3bYe) {
                    ANdw3bYe aNdw3bYe = (ANdw3bYe) runnable2;
                    gAJbYy = aNdw3bYe.njNibPNp;
                    if (gAJbYy.njNibPNp == aNdw3bYe) {
                        if (fdmP9GD.osx7Pl0E(gAJbYy, aNdw3bYe, z3luKc(aNdw3bYe.vo5p9AUA))) {
                            duA2vx = duA2vx5;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = duA2vx3.aXYSYCVY;
                    Objects.requireNonNull(executor);
                    sgXstV(runnable2, executor);
                }
                duA2vx3 = duA2vx5;
            }
            return;
        }
    }

    public static void sgXstV(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            xINpNt2d.eszJ2B0a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object z3luKc(Uax1Qkb uax1Qkb) {
        Throwable thAXYSYCVY;
        if (uax1Qkb instanceof I8loLBkM) {
            Object xad7syi = ((GAJbYy) uax1Qkb).njNibPNp;
            if (xad7syi instanceof Xad7syi) {
                Xad7syi xad7syi2 = (Xad7syi) xad7syi;
                if (xad7syi2.eszJ2B0a) {
                    Throwable th2 = xad7syi2.aXYSYCVY;
                    xad7syi = th2 != null ? new Xad7syi(false, th2) : Xad7syi.zDWsfFRp;
                }
            }
            Objects.requireNonNull(xad7syi);
            return xad7syi;
        }
        if ((uax1Qkb instanceof ZwLPSrZ) && (thAXYSYCVY = ((ZwLPSrZ) uax1Qkb).aXYSYCVY()) != null) {
            return new MHwrO(thAXYSYCVY);
        }
        boolean zIsCancelled = uax1Qkb.isCancelled();
        if ((!zYD7SXW6) && zIsCancelled) {
            Xad7syi xad7syi3 = Xad7syi.zDWsfFRp;
            Objects.requireNonNull(xad7syi3);
            return xad7syi3;
        }
        try {
            Object objEgsKh = egsKh(uax1Qkb);
            if (!zIsCancelled) {
                return objEgsKh == null ? vskcqLTQ : objEgsKh;
            }
            return new Xad7syi(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(uax1Qkb)));
        } catch (Error | Exception e10) {
            return new MHwrO(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new MHwrO(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(uax1Qkb)), e11)) : new Xad7syi(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new Xad7syi(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(uax1Qkb)), e12)) : new MHwrO(e12.getCause());
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.ZwLPSrZ
    public final Throwable aXYSYCVY() {
        if (!(this instanceof I8loLBkM)) {
            return null;
        }
        Object obj = this.njNibPNp;
        if (obj instanceof MHwrO) {
            return ((MHwrO) obj).eszJ2B0a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        Xad7syi xad7syi;
        Object obj = this.njNibPNp;
        if (!(obj instanceof ANdw3bYe) && !(obj == null)) {
            return false;
        }
        if (zYD7SXW6) {
            xad7syi = new Xad7syi(z10, new CancellationException("Future.cancel() was called."));
        } else {
            xad7syi = z10 ? Xad7syi.eLbhX59K : Xad7syi.zDWsfFRp;
            Objects.requireNonNull(xad7syi);
        }
        GAJbYy gAJbYy = this;
        boolean z11 = false;
        while (true) {
            if (fdmP9GD.osx7Pl0E(gAJbYy, obj, xad7syi)) {
                myMyVU(gAJbYy, z10);
                if (obj instanceof ANdw3bYe) {
                    Uax1Qkb uax1Qkb = ((ANdw3bYe) obj).vo5p9AUA;
                    if (uax1Qkb instanceof I8loLBkM) {
                        gAJbYy = (GAJbYy) uax1Qkb;
                        obj = gAJbYy.njNibPNp;
                        if (!(obj == null) && !(obj instanceof ANdw3bYe)) {
                            return true;
                        }
                        z11 = true;
                    } else {
                        uax1Qkb.cancel(z10);
                    }
                }
                return true;
            }
            obj = gAJbYy.njNibPNp;
            if (!(obj instanceof ANdw3bYe)) {
                return z11;
            }
        }
    }

    public final void ceTXybVl(StringBuilder sb2) {
        try {
            Object objEgsKh = egsKh(this);
            sb2.append("SUCCESS, result=[");
            if (objEgsKh == null) {
                sb2.append(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            } else if (objEgsKh == this) {
                sb2.append("this future");
            } else {
                sb2.append(objEgsKh.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objEgsKh)));
            }
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    public final void d3penA(StringBuilder sb2) {
        String strConcat;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.njNibPNp;
        if (obj instanceof ANdw3bYe) {
            sb2.append(", setFuture=[");
            f4bPf(sb2, ((ANdw3bYe) obj).vo5p9AUA);
            sb2.append("]");
        } else {
            try {
                strConcat = IMpOqqn.eszJ2B0a(n84TFkA9());
            } catch (Exception | StackOverflowError e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null) {
                sb2.append(", info=[");
                sb2.append(strConcat);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            ceTXybVl(sb2);
        }
    }

    public final void f4bPf(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (Exception e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    public final boolean fk0tr() {
        Object obj = this.njNibPNp;
        return (obj instanceof Xad7syi) && ((Xad7syi) obj).eszJ2B0a;
    }

    public final boolean gA0EO(Uax1Qkb uax1Qkb) {
        MHwrO mHwrO;
        uax1Qkb.getClass();
        Object obj = this.njNibPNp;
        if (obj == null) {
            if (uax1Qkb.isDone()) {
                if (!fdmP9GD.osx7Pl0E(this, null, z3luKc(uax1Qkb))) {
                    return false;
                }
                myMyVU(this, false);
                return true;
            }
            ANdw3bYe aNdw3bYe = new ANdw3bYe(this, uax1Qkb);
            if (fdmP9GD.osx7Pl0E(this, null, aNdw3bYe)) {
                try {
                    uax1Qkb.qLLw0g(aNdw3bYe, DfHk7.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        mHwrO = new MHwrO(th2);
                    } catch (Error | Exception unused) {
                        mHwrO = MHwrO.aXYSYCVY;
                    }
                    fdmP9GD.osx7Pl0E(this, aNdw3bYe, mHwrO);
                }
                return true;
            }
            obj = this.njNibPNp;
        }
        if (obj instanceof Xad7syi) {
            uax1Qkb.cancel(((Xad7syi) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.njNibPNp;
        if ((obj2 != null) && (!(obj2 instanceof ANdw3bYe))) {
            return aNB31q(obj2);
        }
        LV4CzgpJ lV4CzgpJ = this.gmzPK;
        if (lV4CzgpJ != LV4CzgpJ.eLbhX59K) {
            LV4CzgpJ lV4CzgpJ2 = new LV4CzgpJ();
            do {
                S104V s104v = fdmP9GD;
                s104v.eLbhX59K(lV4CzgpJ2, lV4CzgpJ);
                if (s104v.dUI84(this, lV4CzgpJ, lV4CzgpJ2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            ydGaB1bU(lV4CzgpJ2);
                            throw new InterruptedException();
                        }
                        obj = this.njNibPNp;
                    } while (!((obj != null) & (!(obj instanceof ANdw3bYe))));
                    return aNB31q(obj);
                }
                lV4CzgpJ = this.gmzPK;
            } while (lV4CzgpJ != LV4CzgpJ.eLbhX59K);
        }
        Object obj3 = this.njNibPNp;
        Objects.requireNonNull(obj3);
        return aNB31q(obj3);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.njNibPNp instanceof Xad7syi;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.njNibPNp;
        return (obj != null) & (!(obj instanceof ANdw3bYe));
    }

    public final boolean jdF33N(Throwable th2) {
        if (!fdmP9GD.osx7Pl0E(this, null, new MHwrO(th2))) {
            return false;
        }
        myMyVU(this, false);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String n84TFkA9() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Uax1Qkb
    public final void qLLw0g(Runnable runnable, Executor executor) {
        DuA2vx duA2vx;
        LksRT6.eLbhX59K(executor, "Executor was null.");
        if (!isDone() && (duA2vx = this.vo5p9AUA) != DuA2vx.zDWsfFRp) {
            DuA2vx duA2vx2 = new DuA2vx(runnable, executor);
            do {
                duA2vx2.eLbhX59K = duA2vx;
                if (fdmP9GD.ivfTYNl(this, duA2vx, duA2vx2)) {
                    return;
                } else {
                    duA2vx = this.vo5p9AUA;
                }
            } while (duA2vx != DuA2vx.zDWsfFRp);
        }
        sgXstV(runnable, executor);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.njNibPNp instanceof Xad7syi) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            ceTXybVl(sb2);
        } else {
            d3penA(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final void ydGaB1bU(LV4CzgpJ lV4CzgpJ) {
        lV4CzgpJ.eszJ2B0a = null;
        while (true) {
            LV4CzgpJ lV4CzgpJ2 = this.gmzPK;
            if (lV4CzgpJ2 != LV4CzgpJ.eLbhX59K) {
                LV4CzgpJ lV4CzgpJ3 = null;
                while (lV4CzgpJ2 != null) {
                    LV4CzgpJ lV4CzgpJ4 = lV4CzgpJ2.aXYSYCVY;
                    if (lV4CzgpJ2.eszJ2B0a != null) {
                        lV4CzgpJ3 = lV4CzgpJ2;
                    } else if (lV4CzgpJ3 != null) {
                        lV4CzgpJ3.aXYSYCVY = lV4CzgpJ4;
                        if (lV4CzgpJ3.eszJ2B0a == null) {
                        }
                    } else if (!fdmP9GD.dUI84(this, lV4CzgpJ2, lV4CzgpJ4)) {
                    }
                    lV4CzgpJ2 = lV4CzgpJ4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.njNibPNp;
            boolean z10 = true;
            if ((obj != null) & (!(obj instanceof ANdw3bYe))) {
                return aNB31q(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                LV4CzgpJ lV4CzgpJ = this.gmzPK;
                if (lV4CzgpJ != LV4CzgpJ.eLbhX59K) {
                    LV4CzgpJ lV4CzgpJ2 = new LV4CzgpJ();
                    while (true) {
                        S104V s104v = fdmP9GD;
                        s104v.eLbhX59K(lV4CzgpJ2, lV4CzgpJ);
                        if (s104v.dUI84(this, lV4CzgpJ, lV4CzgpJ2)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.njNibPNp;
                                    if ((obj2 != null) & (!(obj2 instanceof ANdw3bYe))) {
                                        return aNB31q(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    ydGaB1bU(lV4CzgpJ2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            ydGaB1bU(lV4CzgpJ2);
                            break;
                        }
                        lV4CzgpJ = this.gmzPK;
                        if (lV4CzgpJ == LV4CzgpJ.eLbhX59K) {
                        }
                    }
                }
                Object obj3 = this.njNibPNp;
                Objects.requireNonNull(obj3);
                return aNB31q(obj3);
            }
            while (nanos > 0) {
                Object obj4 = this.njNibPNp;
                if ((obj4 != null) & (!(obj4 instanceof ANdw3bYe))) {
                    return aNB31q(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j11 = -nanos;
                long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
                long nanos2 = j11 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z10 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z10) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z10) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }

    public void wtGiK9b() {
    }
}
