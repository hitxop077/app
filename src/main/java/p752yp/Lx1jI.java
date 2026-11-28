package p752yp;

import X9.HicDZW;
import X9.N1vNRFSd;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI implements N1vNRFSd {
    public final JQAVH aXYSYCVY;

    public Lx1jI(JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static Lx1jI aXYSYCVY(JQAVH jqavh) {
        return new Lx1jI(jqavh);
    }

    public static Context eszJ2B0a(JQAVH jqavh) {
        return (Context) HicDZW.ivfTYNl(jqavh.eszJ2B0a());
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return eszJ2B0a(this.aXYSYCVY);
    }
}
