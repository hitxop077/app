package p313k6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.paicommon.provider.MY3jR;
import p282j6.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI implements N1vNRFSd {
    public final GU39Hcg aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public Lx1jI(GU39Hcg gU39Hcg, JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = jqavh2;
    }

    public static MY3jR eLbhX59K(GU39Hcg gU39Hcg, Context context, RFQ3AA8 rfq3aa8) {
        return (MY3jR) HicDZW.ivfTYNl(gU39Hcg.eLbhX59K(context, rfq3aa8));
    }

    public static Lx1jI eszJ2B0a(GU39Hcg gU39Hcg, JQAVH jqavh, JQAVH jqavh2) {
        return new Lx1jI(gU39Hcg, jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get(), (RFQ3AA8) this.zDWsfFRp.get());
    }
}
