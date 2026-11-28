package p752yp;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import androidx.lifecycle.VaiTyLF;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AXWzg4r implements N1vNRFSd {
    public final VI3TfJlk aXYSYCVY;
    public final JQAVH eLbhX59K;

    public AXWzg4r(VI3TfJlk vI3TfJlk, JQAVH jqavh) {
        this.aXYSYCVY = vI3TfJlk;
        this.eLbhX59K = jqavh;
    }

    public static ScratchCardViewModel eLbhX59K(VI3TfJlk vI3TfJlk, VaiTyLF vaiTyLF) {
        return (ScratchCardViewModel) HicDZW.ivfTYNl(vI3TfJlk.zDWsfFRp(vaiTyLF));
    }

    public static AXWzg4r eszJ2B0a(VI3TfJlk vI3TfJlk, JQAVH jqavh) {
        return new AXWzg4r(vI3TfJlk, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ScratchCardViewModel get() {
        return eLbhX59K(this.aXYSYCVY, (VaiTyLF) this.eLbhX59K.get());
    }
}
