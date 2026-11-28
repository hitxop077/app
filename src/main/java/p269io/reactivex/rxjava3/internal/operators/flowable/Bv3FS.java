package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.GU39Hcg;
import Qa.Gyx10a;
import Qa.N1vNRFSd;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ju.AAnYcst;
import ju.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS extends AAnYcst {
    public final Gyx10a gmzPK;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements GU39Hcg, RFQ3AA8, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final AAnYcst downstream;
        final boolean nonScheduledRequests;
        ju.MY3jR source;
        final Gyx10a.AAnYcst worker;
        final AtomicReference<RFQ3AA8> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RunnableC1445MY3jR implements Runnable {
            public final RFQ3AA8 njNibPNp;
            public final long vo5p9AUA;

            public RunnableC1445MY3jR(RFQ3AA8 rfq3aa8, long j10) {
                this.njNibPNp = rfq3aa8;
                this.vo5p9AUA = j10;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.request(this.vo5p9AUA);
            }
        }

        public MY3jR(AAnYcst aAnYcst, Gyx10a.AAnYcst aAnYcst2, ju.MY3jR mY3jR, boolean z10) {
            this.downstream = aAnYcst;
            this.worker = aAnYcst2;
            this.source = mY3jR;
            this.nonScheduledRequests = !z10;
        }

        @Override // ju.RFQ3AA8
        public void cancel() {
            Ya.AAnYcst.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // ju.AAnYcst
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // ju.AAnYcst
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        @Override // ju.AAnYcst
        public void onNext(Object obj) {
            this.downstream.onNext(obj);
        }

        @Override // ju.AAnYcst
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ya.AAnYcst.setOnce(this.upstream, rfq3aa8)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, rfq3aa8);
                }
            }
        }

        @Override // ju.RFQ3AA8
        public void request(long j10) {
            if (Ya.AAnYcst.validate(j10)) {
                RFQ3AA8 rfq3aa8 = this.upstream.get();
                if (rfq3aa8 != null) {
                    requestUpstream(j10, rfq3aa8);
                    return;
                }
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(this.requested, j10);
                RFQ3AA8 rfq3aa9 = this.upstream.get();
                if (rfq3aa9 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, rfq3aa9);
                    }
                }
            }
        }

        public void requestUpstream(long j10, RFQ3AA8 rfq3aa8) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                rfq3aa8.request(j10);
            } else {
                this.worker.eLbhX59K(new RunnableC1445MY3jR(rfq3aa8, j10));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            ju.MY3jR mY3jR = this.source;
            this.source = null;
            mY3jR.eszJ2B0a(this);
        }
    }

    public Bv3FS(N1vNRFSd n1vNRFSd, Gyx10a gyx10a, boolean z10) {
        super(n1vNRFSd);
        this.gmzPK = gyx10a;
        this.zYD7SXW6 = z10;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        Gyx10a.AAnYcst aAnYcstELbhX59K = this.gmzPK.eLbhX59K();
        MY3jR mY3jR = new MY3jR(aAnYcst, aAnYcstELbhX59K, this.vo5p9AUA, this.zYD7SXW6);
        aAnYcst.onSubscribe(mY3jR);
        aAnYcstELbhX59K.eLbhX59K(mY3jR);
    }
}
