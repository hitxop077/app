package p635up;

import X9.HicDZW;
import X9.N1vNRFSd;
import androidx.lifecycle.VaiTyLF;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JQAVH implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public JQAVH(XbU7b xbU7b, X9.JQAVH jqavh) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
    }

    public static DealOfferViewModel eLbhX59K(XbU7b xbU7b, VaiTyLF vaiTyLF) {
        return (DealOfferViewModel) HicDZW.ivfTYNl(xbU7b.osx7Pl0E(vaiTyLF));
    }

    public static JQAVH eszJ2B0a(XbU7b xbU7b, X9.JQAVH jqavh) {
        return new JQAVH(xbU7b, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public DealOfferViewModel get() {
        return eLbhX59K(this.aXYSYCVY, (VaiTyLF) this.eLbhX59K.get());
    }
}
