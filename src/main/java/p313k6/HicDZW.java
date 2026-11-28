package p313k6;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.paicommon.data.SignalAppDataBase;
import p282j6.MY3jR;
import p282j6.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements N1vNRFSd {
    public final GU39Hcg aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH zDWsfFRp;

    public HicDZW(GU39Hcg gU39Hcg, JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = jqavh2;
        this.ivfTYNl = jqavh3;
    }

    public static MY3jR eLbhX59K(GU39Hcg gU39Hcg, Context context, SignalAppDataBase signalAppDataBase, RFQ3AA8 rfq3aa8) {
        return (MY3jR) X9.HicDZW.ivfTYNl(gU39Hcg.eszJ2B0a(context, signalAppDataBase, rfq3aa8));
    }

    public static HicDZW eszJ2B0a(GU39Hcg gU39Hcg, JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        return new HicDZW(gU39Hcg, jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get(), (SignalAppDataBase) this.zDWsfFRp.get(), (RFQ3AA8) this.ivfTYNl.get());
    }
}
