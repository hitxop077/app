package p752yp;

import X9.HicDZW;
import X9.N1vNRFSd;
import net.one97.paytm.vipcashback.helper.PostTxnCashbackViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class U080F implements N1vNRFSd {
    public final SFMiYa aXYSYCVY;

    public U080F(SFMiYa sFMiYa) {
        this.aXYSYCVY = sFMiYa;
    }

    public static PostTxnCashbackViewModel eLbhX59K(SFMiYa sFMiYa) {
        return (PostTxnCashbackViewModel) HicDZW.ivfTYNl(sFMiYa.eszJ2B0a());
    }

    public static U080F eszJ2B0a(SFMiYa sFMiYa) {
        return new U080F(sFMiYa);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PostTxnCashbackViewModel get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
