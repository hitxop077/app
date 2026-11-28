package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.U080F;
import Qa.VI3TfJlk;
import ju.AAnYcst;
import ju.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends Qa.N1vNRFSd {
    public final U080F vo5p9AUA;

    public N1vNRFSd(U080F u080f) {
        this.vo5p9AUA = u080f;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        this.vo5p9AUA.eszJ2B0a(new MY3jR(aAnYcst));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VI3TfJlk, RFQ3AA8 {
        public final AAnYcst njNibPNp;
        public Ra.RFQ3AA8 vo5p9AUA;

        public MY3jR(AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // ju.RFQ3AA8
        public void cancel() {
            this.vo5p9AUA.dispose();
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            this.njNibPNp.onComplete();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            this.njNibPNp.onError(th2);
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            this.njNibPNp.onNext(obj);
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp.onSubscribe(this);
        }

        @Override // ju.RFQ3AA8
        public void request(long j10) {
        }
    }
}
