package p752yp;

import X9.HicDZW;
import X9.N1vNRFSd;
import net.one97.paytm.vipcashback.helper.PostTxnCashbackViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LksRT6 implements N1vNRFSd {
    public final H8UuVVi aXYSYCVY;

    public LksRT6(H8UuVVi h8UuVVi) {
        this.aXYSYCVY = h8UuVVi;
    }

    public static PostTxnCashbackViewModel eLbhX59K(H8UuVVi h8UuVVi) {
        return (PostTxnCashbackViewModel) HicDZW.ivfTYNl(h8UuVVi.eszJ2B0a());
    }

    public static LksRT6 eszJ2B0a(H8UuVVi h8UuVVi) {
        return new LksRT6(h8UuVVi);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PostTxnCashbackViewModel get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
