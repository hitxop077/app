package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy extends Gyx10a {
    public static final VVpVRy eLbhX59K = new VVpVRy();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements Comparable {
        public final int gmzPK;
        public final Runnable njNibPNp;
        public final long vo5p9AUA;
        public volatile boolean zYD7SXW6;

        public AAnYcst(Runnable runnable, Long l10, int i10) {
            this.njNibPNp = runnable;
            this.vo5p9AUA = l10.longValue();
            this.gmzPK = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(AAnYcst aAnYcst) {
            int iCompare = Long.compare(this.vo5p9AUA, aAnYcst.vo5p9AUA);
            return iCompare == 0 ? Integer.compare(this.gmzPK, aAnYcst.gmzPK) : iCompare;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements Runnable {
        public final long gmzPK;
        public final Runnable njNibPNp;
        public final RFQ3AA8 vo5p9AUA;

        public MY3jR(Runnable runnable, RFQ3AA8 rfq3aa8, long j10) {
            this.njNibPNp = runnable;
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.vo5p9AUA.zYD7SXW6) {
                return;
            }
            long jAXYSYCVY = this.vo5p9AUA.aXYSYCVY(TimeUnit.MILLISECONDS);
            long j10 = this.gmzPK;
            if (j10 > jAXYSYCVY) {
                try {
                    Thread.sleep(j10 - jAXYSYCVY);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    Za.MY3jR.mTWLV(e10);
                    return;
                }
            }
            if (this.vo5p9AUA.zYD7SXW6) {
                return;
            }
            this.njNibPNp.run();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends Gyx10a.AAnYcst {
        public volatile boolean zYD7SXW6;
        public final PriorityBlockingQueue njNibPNp = new PriorityBlockingQueue();
        public final AtomicInteger vo5p9AUA = new AtomicInteger();
        public final AtomicInteger gmzPK = new AtomicInteger();

        /* JADX INFO: compiled from: Obfuscated */
        public final class MY3jR implements Runnable {
            public final AAnYcst njNibPNp;

            public MY3jR(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.zYD7SXW6 = true;
                RFQ3AA8.this.njNibPNp.remove(this.njNibPNp);
            }
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.zYD7SXW6 = true;
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 eLbhX59K(Runnable runnable) {
            return ivfTYNl(runnable, aXYSYCVY(TimeUnit.MILLISECONDS));
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.zYD7SXW6;
        }

        public Ra.RFQ3AA8 ivfTYNl(Runnable runnable, long j10) {
            if (this.zYD7SXW6) {
                return Ua.RFQ3AA8.INSTANCE;
            }
            AAnYcst aAnYcst = new AAnYcst(runnable, Long.valueOf(j10), this.gmzPK.incrementAndGet());
            this.njNibPNp.add(aAnYcst);
            if (this.vo5p9AUA.getAndIncrement() != 0) {
                return Ra.RFQ3AA8.oZ7qYn(new MY3jR(aAnYcst));
            }
            int iAddAndGet = 1;
            while (!this.zYD7SXW6) {
                AAnYcst aAnYcst2 = (AAnYcst) this.njNibPNp.poll();
                if (aAnYcst2 == null) {
                    iAddAndGet = this.vo5p9AUA.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return Ua.RFQ3AA8.INSTANCE;
                    }
                } else if (!aAnYcst2.zYD7SXW6) {
                    aAnYcst2.njNibPNp.run();
                }
            }
            this.njNibPNp.clear();
            return Ua.RFQ3AA8.INSTANCE;
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
            long jAXYSYCVY = aXYSYCVY(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j10);
            return ivfTYNl(new MY3jR(runnable, this, jAXYSYCVY), jAXYSYCVY);
        }
    }

    public static VVpVRy osx7Pl0E() {
        return eLbhX59K;
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new RFQ3AA8();
    }

    @Override // Qa.Gyx10a
    public Ra.RFQ3AA8 ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            Za.MY3jR.jAM6dcNA(runnable).run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            Za.MY3jR.mTWLV(e10);
        }
        return Ua.RFQ3AA8.INSTANCE;
    }

    @Override // Qa.Gyx10a
    public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable) {
        Za.MY3jR.jAM6dcNA(runnable).run();
        return Ua.RFQ3AA8.INSTANCE;
    }
}
