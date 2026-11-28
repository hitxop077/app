package p313k6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.paicommon.provider.AAnYcst;
import com.paytm.paicommon.provider.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements N1vNRFSd {
    public final GU39Hcg aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final JQAVH zDWsfFRp;

    public VVpVRy(GU39Hcg gU39Hcg, JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = jqavh2;
        this.ivfTYNl = jqavh3;
        this.osx7Pl0E = jqavh4;
    }

    public static AAnYcst eLbhX59K(GU39Hcg gU39Hcg, Context context, MY3jR mY3jR, com.paytm.paicommon.schedulers.MY3jR mY3jR2, p282j6.MY3jR mY3jR3) {
        return (AAnYcst) HicDZW.ivfTYNl(gU39Hcg.ivfTYNl(context, mY3jR, mY3jR2, mY3jR3));
    }

    public static VVpVRy eszJ2B0a(GU39Hcg gU39Hcg, JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        return new VVpVRy(gU39Hcg, jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get(), (MY3jR) this.zDWsfFRp.get(), (com.paytm.paicommon.schedulers.MY3jR) this.ivfTYNl.get(), (p282j6.MY3jR) this.osx7Pl0E.get());
    }
}
