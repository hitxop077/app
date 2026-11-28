package p089cq;

import X9.HicDZW;
import net.one97.paytm.vipcashback.pps.viewModel.V4PostTxnCashbackViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final LNd998w aXYSYCVY;

    public N1vNRFSd(LNd998w lNd998w) {
        this.aXYSYCVY = lNd998w;
    }

    public static V4PostTxnCashbackViewModel eLbhX59K(LNd998w lNd998w) {
        return (V4PostTxnCashbackViewModel) HicDZW.ivfTYNl(lNd998w.eszJ2B0a());
    }

    public static N1vNRFSd eszJ2B0a(LNd998w lNd998w) {
        return new N1vNRFSd(lNd998w);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public V4PostTxnCashbackViewModel get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
