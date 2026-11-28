package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.GU39Hcg;
import Qa.N1vNRFSd;
import java.util.concurrent.atomic.AtomicLong;
import ju.AAnYcst;
import ju.RFQ3AA8;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicLong implements GU39Hcg, RFQ3AA8 {
        private static final long serialVersionUID = -3176480756392482682L;
        boolean done;
        final AAnYcst downstream;
        RFQ3AA8 upstream;

        public MY3jR(AAnYcst aAnYcst) {
            this.downstream = aAnYcst;
        }

        @Override // ju.RFQ3AA8
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // ju.AAnYcst
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // ju.AAnYcst
        public void onError(Throwable th2) {
            if (this.done) {
                Za.MY3jR.mTWLV(th2);
            } else {
                this.done = true;
                this.downstream.onError(th2);
            }
        }

        @Override // ju.AAnYcst
        public void onNext(Object obj) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(obj);
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(this, 1L);
            } else {
                this.upstream.cancel();
                onError(Sa.RFQ3AA8.createDefault());
            }
        }

        @Override // ju.AAnYcst
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (Ya.AAnYcst.validate(this.upstream, rfq3aa8)) {
                this.upstream = rfq3aa8;
                this.downstream.onSubscribe(this);
                rfq3aa8.request(LongCompanionObject.MAX_VALUE);
            }
        }

        @Override // ju.RFQ3AA8
        public void request(long j10) {
            if (Ya.AAnYcst.validate(j10)) {
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(this, j10);
            }
        }
    }

    public JQAVH(N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        this.vo5p9AUA.uYRSwDm(new MY3jR(aAnYcst));
    }
}
