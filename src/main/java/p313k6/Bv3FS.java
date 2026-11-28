package p313k6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.paicommon.schedulers.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements N1vNRFSd {
    public final GU39Hcg aXYSYCVY;
    public final JQAVH eLbhX59K;

    public Bv3FS(GU39Hcg gU39Hcg, JQAVH jqavh) {
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = jqavh;
    }

    public static MY3jR eLbhX59K(GU39Hcg gU39Hcg, Context context) {
        return (MY3jR) HicDZW.ivfTYNl(gU39Hcg.zDWsfFRp(context));
    }

    public static Bv3FS eszJ2B0a(GU39Hcg gU39Hcg, JQAVH jqavh) {
        return new Bv3FS(gU39Hcg, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
