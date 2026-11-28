package p635up;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import androidx.lifecycle.VaiTyLF;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final JQAVH eLbhX59K;

    public VVpVRy(XbU7b xbU7b, JQAVH jqavh) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
    }

    public static CashbackOfferViewModel eLbhX59K(XbU7b xbU7b, VaiTyLF vaiTyLF) {
        return (CashbackOfferViewModel) HicDZW.ivfTYNl(xbU7b.rjljd6i(vaiTyLF));
    }

    public static VVpVRy eszJ2B0a(XbU7b xbU7b, JQAVH jqavh) {
        return new VVpVRy(xbU7b, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public CashbackOfferViewModel get() {
        return eLbhX59K(this.aXYSYCVY, (VaiTyLF) this.eLbhX59K.get());
    }
}
