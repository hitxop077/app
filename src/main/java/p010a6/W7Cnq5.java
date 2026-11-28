package p010a6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import p070c6.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final JQAVH eLbhX59K;

    public W7Cnq5(XbU7b xbU7b, JQAVH jqavh) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
    }

    public static MY3jR eLbhX59K(XbU7b xbU7b, Context context) {
        return (MY3jR) HicDZW.ivfTYNl(xbU7b.eszJ2B0a(context));
    }

    public static W7Cnq5 eszJ2B0a(XbU7b xbU7b, JQAVH jqavh) {
        return new W7Cnq5(xbU7b, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
