package G3;

import X9.JQAVH;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;

    public AAnYcst(JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static MY3jR eLbhX59K(Context context, O3.RFQ3AA8 rfq3aa8) {
        return new MY3jR(context, rfq3aa8);
    }

    public static AAnYcst eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        return new AAnYcst(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get());
    }
}
