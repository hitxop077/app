package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.GU39Hcg;
import Qa.Gyx10a;
import Qa.N1vNRFSd;
import java.util.concurrent.atomic.AtomicBoolean;
import ju.AAnYcst;
import ju.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy extends AAnYcst {
    public final Gyx10a gmzPK;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicBoolean implements GU39Hcg, RFQ3AA8 {
        private static final long serialVersionUID = 1015244841293359600L;
        final AAnYcst downstream;
        final Gyx10a scheduler;
        RFQ3AA8 upstream;

        /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class RunnableC1448MY3jR implements Runnable {
            public RunnableC1448MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.upstream.cancel();
            }
        }

        public MY3jR(AAnYcst aAnYcst, Gyx10a gyx10a) {
            this.downstream = aAnYcst;
            this.scheduler = gyx10a;
        }

        @Override // ju.RFQ3AA8
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.zDWsfFRp(new RunnableC1448MY3jR());
            }
        }

        @Override // ju.AAnYcst
        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // ju.AAnYcst
        public void onError(Throwable th2) {
            if (get()) {
                Za.MY3jR.mTWLV(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // ju.AAnYcst
        public void onNext(Object obj) {
            if (get()) {
                return;
            }
            this.downstream.onNext(obj);
        }

        @Override // ju.AAnYcst
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ya.AAnYcst.validate(this.upstream, rfq3aa8)) {
                this.upstream = rfq3aa8;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ju.RFQ3AA8
        public void request(long j10) {
            this.upstream.request(j10);
        }
    }

    public VVpVRy(N1vNRFSd n1vNRFSd, Gyx10a gyx10a) {
        super(n1vNRFSd);
        this.gmzPK = gyx10a;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        this.vo5p9AUA.uYRSwDm(new MY3jR(aAnYcst, this.gmzPK));
    }
}
