package Cp;

import X9.HicDZW;
import X9.N1vNRFSd;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public AAnYcst(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static GameCampainViewModel eLbhX59K(MY3jR mY3jR) {
        return (GameCampainViewModel) HicDZW.ivfTYNl(mY3jR.eszJ2B0a());
    }

    public static AAnYcst eszJ2B0a(MY3jR mY3jR) {
        return new AAnYcst(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public GameCampainViewModel get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
