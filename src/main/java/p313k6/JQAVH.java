package p313k6;

import X9.HicDZW;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.paicommon.data.SignalAppDataBase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements N1vNRFSd {
    public final GU39Hcg aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public JQAVH(GU39Hcg gU39Hcg, X9.JQAVH jqavh) {
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = jqavh;
    }

    public static SignalAppDataBase eLbhX59K(GU39Hcg gU39Hcg, Context context) {
        return (SignalAppDataBase) HicDZW.ivfTYNl(gU39Hcg.aXYSYCVY(context));
    }

    public static JQAVH eszJ2B0a(GU39Hcg gU39Hcg, X9.JQAVH jqavh) {
        return new JQAVH(gU39Hcg, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public SignalAppDataBase get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
