package p010a6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import Z5.AAnYcst;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final JQAVH eLbhX59K;

    public GU39Hcg(XbU7b xbU7b, JQAVH jqavh) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
    }

    public static AAnYcst eLbhX59K(XbU7b xbU7b, Context context) {
        return (AAnYcst) HicDZW.ivfTYNl(xbU7b.aXYSYCVY(context));
    }

    public static GU39Hcg eszJ2B0a(XbU7b xbU7b, JQAVH jqavh) {
        return new GU39Hcg(xbU7b, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
