package p752yp;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import androidx.fragment.app.Fragment;
import p781zp.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class IMpOqqn implements N1vNRFSd {
    public final RkdvoZ aXYSYCVY;
    public final JQAVH eLbhX59K;

    public IMpOqqn(RkdvoZ rkdvoZ, JQAVH jqavh) {
        this.aXYSYCVY = rkdvoZ;
        this.eLbhX59K = jqavh;
    }

    public static MY3jR eLbhX59K(RkdvoZ rkdvoZ, Fragment fragment) {
        return (MY3jR) HicDZW.ivfTYNl(rkdvoZ.eszJ2B0a(fragment));
    }

    public static IMpOqqn eszJ2B0a(RkdvoZ rkdvoZ, JQAVH jqavh) {
        return new IMpOqqn(rkdvoZ, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (Fragment) this.eLbhX59K.get());
    }
}
