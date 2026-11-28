package De;

import android.app.Application;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public Bv3FS(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static p332kp.Gyx10a eLbhX59K(Application application) {
        return (p332kp.Gyx10a) X9.HicDZW.ivfTYNl(XbU7b.eszJ2B0a.q1ORKN(application));
    }

    public static Bv3FS eszJ2B0a(X9.JQAVH jqavh) {
        return new Bv3FS(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public p332kp.Gyx10a get() {
        return eLbhX59K((Application) this.aXYSYCVY.get());
    }
}
