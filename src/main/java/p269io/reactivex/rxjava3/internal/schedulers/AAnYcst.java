package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import Ua.LNd998w;
import androidx.camera.view.H8UuVVi;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends Gyx10a {
    public static final int dUI84 = osx7Pl0E(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());
    public static final C1451AAnYcst ivfTYNl;
    public static final RFQ3AA8 oZ7qYn;
    public static final GU39Hcg osx7Pl0E;
    public final ThreadFactory eLbhX59K;
    public final AtomicReference zDWsfFRp;

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.schedulers.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1451AAnYcst {
        public final RFQ3AA8[] aXYSYCVY;
        public long eLbhX59K;
        public final int eszJ2B0a;

        public C1451AAnYcst(int i10, ThreadFactory threadFactory) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = new RFQ3AA8[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.aXYSYCVY[i11] = new RFQ3AA8(threadFactory);
            }
        }

        public void aXYSYCVY() {
            for (RFQ3AA8 rfq3aa8 : this.aXYSYCVY) {
                rfq3aa8.dispose();
            }
        }

        public RFQ3AA8 eszJ2B0a() {
            int i10 = this.eszJ2B0a;
            if (i10 == 0) {
                return AAnYcst.oZ7qYn;
            }
            RFQ3AA8[] rfq3aa8Arr = this.aXYSYCVY;
            long j10 = this.eLbhX59K;
            this.eLbhX59K = 1 + j10;
            return rfq3aa8Arr[(int) (j10 % ((long) i10))];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends Gyx10a.AAnYcst {
        public final LNd998w gmzPK;
        public final LNd998w njNibPNp;
        public final Ra.AAnYcst vo5p9AUA;
        public volatile boolean xINpNt2d;
        public final RFQ3AA8 zYD7SXW6;

        public MY3jR(RFQ3AA8 rfq3aa8) {
            this.zYD7SXW6 = rfq3aa8;
            LNd998w lNd998w = new LNd998w();
            this.njNibPNp = lNd998w;
            Ra.AAnYcst aAnYcst = new Ra.AAnYcst();
            this.vo5p9AUA = aAnYcst;
            LNd998w lNd998w2 = new LNd998w();
            this.gmzPK = lNd998w2;
            lNd998w2.zDWsfFRp(lNd998w);
            lNd998w2.zDWsfFRp(aAnYcst);
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.xINpNt2d) {
                return;
            }
            this.xINpNt2d = true;
            this.gmzPK.dispose();
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 eLbhX59K(Runnable runnable) {
            return this.xINpNt2d ? Ua.RFQ3AA8.INSTANCE : this.zYD7SXW6.ivfTYNl(runnable, 0L, TimeUnit.MILLISECONDS, this.njNibPNp);
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.xINpNt2d;
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.xINpNt2d ? Ua.RFQ3AA8.INSTANCE : this.zYD7SXW6.ivfTYNl(runnable, j10, timeUnit, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends W7Cnq5 {
        public RFQ3AA8(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(new GU39Hcg("RxComputationShutdown"));
        oZ7qYn = rfq3aa8;
        rfq3aa8.dispose();
        GU39Hcg gU39Hcg = new GU39Hcg("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        osx7Pl0E = gU39Hcg;
        C1451AAnYcst c1451AAnYcst = new C1451AAnYcst(0, gU39Hcg);
        ivfTYNl = c1451AAnYcst;
        c1451AAnYcst.aXYSYCVY();
    }

    public AAnYcst() {
        this(osx7Pl0E);
    }

    public static int osx7Pl0E(int i10, int i11) {
        return (i11 <= 0 || i11 > i10) ? i10 : i11;
    }

    public void dUI84() {
        C1451AAnYcst c1451AAnYcst = new C1451AAnYcst(dUI84, this.eLbhX59K);
        if (H8UuVVi.eszJ2B0a(this.zDWsfFRp, ivfTYNl, c1451AAnYcst)) {
            return;
        }
        c1451AAnYcst.aXYSYCVY();
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new MY3jR(((C1451AAnYcst) this.zDWsfFRp.get()).eszJ2B0a());
    }

    @Override // Qa.Gyx10a
    public Ra.RFQ3AA8 ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit) {
        return ((C1451AAnYcst) this.zDWsfFRp.get()).eszJ2B0a().rjljd6i(runnable, j10, timeUnit);
    }

    public AAnYcst(ThreadFactory threadFactory) {
        this.eLbhX59K = threadFactory;
        this.zDWsfFRp = new AtomicReference(ivfTYNl);
        dUI84();
    }
}
