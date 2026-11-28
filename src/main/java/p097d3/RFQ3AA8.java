package p097d3;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.android.chat.AAnYcst;
import com.paytm.android.chat.data.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH zDWsfFRp;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static AAnYcst eLbhX59K(AAnYcst aAnYcst, MY3jR mY3jR, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2, Context context) {
        return new AAnYcst(aAnYcst, mY3jR, mY3jR2, context);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((AAnYcst) this.aXYSYCVY.get(), (MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get(), (Context) this.ivfTYNl.get());
    }
}
