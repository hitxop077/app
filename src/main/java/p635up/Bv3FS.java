package p635up;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import androidx.lifecycle.VaiTyLF;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.TopOfferViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Bv3FS implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final JQAVH eLbhX59K;

    public Bv3FS(XbU7b xbU7b, JQAVH jqavh) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
    }

    public static TopOfferViewModel eLbhX59K(XbU7b xbU7b, VaiTyLF vaiTyLF) {
        return (TopOfferViewModel) HicDZW.ivfTYNl(xbU7b.oZ7qYn(vaiTyLF));
    }

    public static Bv3FS eszJ2B0a(XbU7b xbU7b, JQAVH jqavh) {
        return new Bv3FS(xbU7b, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public TopOfferViewModel get() {
        return eLbhX59K(this.aXYSYCVY, (VaiTyLF) this.eLbhX59K.get());
    }
}
