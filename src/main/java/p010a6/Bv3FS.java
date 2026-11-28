package p010a6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import p190g6.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public Bv3FS(XbU7b xbU7b, JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = jqavh2;
    }

    public static MY3jR eLbhX59K(XbU7b xbU7b, Context context, com.paytm.paicommon.schedulers.MY3jR mY3jR) {
        return (MY3jR) HicDZW.ivfTYNl(xbU7b.osx7Pl0E(context, mY3jR));
    }

    public static Bv3FS eszJ2B0a(XbU7b xbU7b, JQAVH jqavh, JQAVH jqavh2) {
        return new Bv3FS(xbU7b, jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get(), (com.paytm.paicommon.schedulers.MY3jR) this.zDWsfFRp.get());
    }
}
