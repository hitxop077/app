package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.HicDZW;
import Qa.U080F;
import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import Ua.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends HicDZW {
    public final U080F njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VI3TfJlk, RFQ3AA8 {
        public Object gmzPK;
        public final Qa.JQAVH njNibPNp;
        public RFQ3AA8 vo5p9AUA;
        public boolean zYD7SXW6;

        public MY3jR(Qa.JQAVH jqavh) {
            this.njNibPNp = jqavh;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.vo5p9AUA.dispose();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.vo5p9AUA.isDisposed();
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            if (this.zYD7SXW6) {
                return;
            }
            this.zYD7SXW6 = true;
            Object obj = this.gmzPK;
            this.gmzPK = null;
            if (obj == null) {
                this.njNibPNp.onComplete();
            } else {
                this.njNibPNp.onSuccess(obj);
            }
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            if (this.zYD7SXW6) {
                Za.MY3jR.mTWLV(th2);
            } else {
                this.zYD7SXW6 = true;
                this.njNibPNp.onError(th2);
            }
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.zYD7SXW6) {
                return;
            }
            if (this.gmzPK == null) {
                this.gmzPK = obj;
                return;
            }
            this.zYD7SXW6 = true;
            this.vo5p9AUA.dispose();
            this.njNibPNp.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (AAnYcst.validate(this.vo5p9AUA, rfq3aa8)) {
                this.vo5p9AUA = rfq3aa8;
                this.njNibPNp.onSubscribe(this);
            }
        }
    }

    public JQAVH(U080F u080f) {
        this.njNibPNp = u080f;
    }

    @Override // Qa.HicDZW
    public void eLbhX59K(Qa.JQAVH jqavh) {
        this.njNibPNp.eszJ2B0a(new MY3jR(jqavh));
    }
}
