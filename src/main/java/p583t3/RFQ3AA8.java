package p583t3;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.android.pd.common.network.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static AAnYcst eLbhX59K(Context context, O3.RFQ3AA8 rfq3aa8, MY3jR mY3jR) {
        return new AAnYcst(context, rfq3aa8, mY3jR);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get(), (MY3jR) this.zDWsfFRp.get());
    }
}
