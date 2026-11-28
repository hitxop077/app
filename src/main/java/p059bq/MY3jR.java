package p059bq;

import X9.HicDZW;
import net.one97.paytm.vipcashback.pps.viewModel.V4PostTxnCashbackViewModel;
import p089cq.LNd998w;
import p089cq.N1vNRFSd;
import p089cq.RFQ3AA8;
import p752yp.JQAVH;
import p752yp.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final JQAVH aXYSYCVY;
        public final AAnYcst eLbhX59K = this;
        public final p089cq.MY3jR eszJ2B0a;
        public X9.JQAVH zDWsfFRp;

        public AAnYcst(LNd998w lNd998w, p089cq.MY3jR mY3jR, JQAVH jqavh) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = jqavh;
            eLbhX59K(lNd998w, mY3jR, jqavh);
        }

        @Override // p059bq.RFQ3AA8
        public void aXYSYCVY(V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel) {
            zDWsfFRp(v4PostTxnCashbackViewModel);
        }

        public final void eLbhX59K(LNd998w lNd998w, p089cq.MY3jR mY3jR, JQAVH jqavh) {
            this.zDWsfFRp = X9.LNd998w.aXYSYCVY(N1vNRFSd.eszJ2B0a(lNd998w));
        }

        @Override // p059bq.RFQ3AA8
        public V4PostTxnCashbackViewModel eszJ2B0a() {
            return (V4PostTxnCashbackViewModel) this.zDWsfFRp.get();
        }

        public net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst ivfTYNl() {
            return p089cq.AAnYcst.eszJ2B0a(this.eszJ2B0a, Lx1jI.eszJ2B0a(this.aXYSYCVY));
        }

        public net.one97.paytm.vipcashback.pps.injection.repo.LNd998w osx7Pl0E() {
            return RFQ3AA8.eszJ2B0a(this.eszJ2B0a, ivfTYNl());
        }

        public final V4PostTxnCashbackViewModel zDWsfFRp(V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel) {
            p118dq.RFQ3AA8.eszJ2B0a(v4PostTxnCashbackViewModel, osx7Pl0E());
            return v4PostTxnCashbackViewModel;
        }
    }

    /* JADX INFO: renamed from: bq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0771MY3jR {
        public p089cq.MY3jR aXYSYCVY;
        public JQAVH eLbhX59K;
        public LNd998w eszJ2B0a;

        public C0771MY3jR aXYSYCVY(JQAVH jqavh) {
            this.eLbhX59K = (JQAVH) HicDZW.aXYSYCVY(jqavh);
            return this;
        }

        public C0771MY3jR eLbhX59K(LNd998w lNd998w) {
            this.eszJ2B0a = (LNd998w) HicDZW.aXYSYCVY(lNd998w);
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            HicDZW.eszJ2B0a(this.eszJ2B0a, LNd998w.class);
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new p089cq.MY3jR();
            }
            HicDZW.eszJ2B0a(this.eLbhX59K, JQAVH.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public C0771MY3jR() {
        }
    }

    public static C0771MY3jR eszJ2B0a() {
        return new C0771MY3jR();
    }
}
