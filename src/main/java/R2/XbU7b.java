package R2;

import X9.JQAVH;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;

    public XbU7b(JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static N1vNRFSd eLbhX59K(Context context, com.paytm.android.chat.AAnYcst aAnYcst) {
        return new N1vNRFSd(context, aAnYcst);
    }

    public static XbU7b eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        return new XbU7b(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (com.paytm.android.chat.AAnYcst) this.eLbhX59K.get());
    }
}
