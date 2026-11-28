package Qa;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Gyx10a {
    public static boolean eszJ2B0a = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    public static final long aXYSYCVY = eszJ2B0a(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst implements Ra.RFQ3AA8 {
        public long aXYSYCVY(TimeUnit timeUnit) {
            return Gyx10a.aXYSYCVY(timeUnit);
        }

        public Ra.RFQ3AA8 eLbhX59K(Runnable runnable) {
            return zDWsfFRp(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract Ra.RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ra.RFQ3AA8, Runnable {
        public Thread gmzPK;
        public final Runnable njNibPNp;
        public final AAnYcst vo5p9AUA;

        public MY3jR(Runnable runnable, AAnYcst aAnYcst) {
            this.njNibPNp = runnable;
            this.vo5p9AUA = aAnYcst;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.gmzPK == Thread.currentThread()) {
                AAnYcst aAnYcst = this.vo5p9AUA;
                if (aAnYcst instanceof p269io.reactivex.rxjava3.internal.schedulers.W7Cnq5) {
                    ((p269io.reactivex.rxjava3.internal.schedulers.W7Cnq5) aAnYcst).zPJpxWz();
                    return;
                }
            }
            this.vo5p9AUA.dispose();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.vo5p9AUA.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.gmzPK = Thread.currentThread();
            try {
                this.njNibPNp.run();
                dispose();
                this.gmzPK = null;
            } catch (Throwable th2) {
                try {
                    Za.MY3jR.mTWLV(th2);
                    throw th2;
                } catch (Throwable th3) {
                    dispose();
                    this.gmzPK = null;
                    throw th3;
                }
            }
        }
    }

    public static long aXYSYCVY(TimeUnit timeUnit) {
        return !eszJ2B0a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public static long eszJ2B0a(long j10, String str) {
        if ("seconds".equalsIgnoreCase(str)) {
            return TimeUnit.SECONDS.toNanos(j10);
        }
        return "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j10) : TimeUnit.MINUTES.toNanos(j10);
    }

    public abstract AAnYcst eLbhX59K();

    public Ra.RFQ3AA8 ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit) {
        AAnYcst aAnYcstELbhX59K = eLbhX59K();
        MY3jR mY3jR = new MY3jR(Za.MY3jR.jAM6dcNA(runnable), aAnYcstELbhX59K);
        aAnYcstELbhX59K.zDWsfFRp(mY3jR, j10, timeUnit);
        return mY3jR;
    }

    public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable) {
        return ivfTYNl(runnable, 0L, TimeUnit.NANOSECONDS);
    }
}
