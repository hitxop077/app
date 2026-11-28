package p752yp;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import net.one97.paytm.v2.repo.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class NUIvmoc implements N1vNRFSd {
    public final VI3TfJlk aXYSYCVY;
    public final JQAVH eLbhX59K;

    public NUIvmoc(VI3TfJlk vI3TfJlk, JQAVH jqavh) {
        this.aXYSYCVY = vI3TfJlk;
        this.eLbhX59K = jqavh;
    }

    public static LNd998w eLbhX59K(VI3TfJlk vI3TfJlk, Context context) {
        return (LNd998w) HicDZW.ivfTYNl(vI3TfJlk.aXYSYCVY(context));
    }

    public static NUIvmoc eszJ2B0a(VI3TfJlk vI3TfJlk, JQAVH jqavh) {
        return new NUIvmoc(vI3TfJlk, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
