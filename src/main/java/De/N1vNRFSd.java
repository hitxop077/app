package De;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final LNd998w aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public N1vNRFSd(LNd998w lNd998w, X9.JQAVH jqavh) {
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = jqavh;
    }

    public static p539rk.W7Cnq5 eLbhX59K(LNd998w lNd998w, Context context) {
        return (p539rk.W7Cnq5) X9.HicDZW.ivfTYNl(lNd998w.eszJ2B0a(context));
    }

    public static N1vNRFSd eszJ2B0a(LNd998w lNd998w, X9.JQAVH jqavh) {
        return new N1vNRFSd(lNd998w, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public p539rk.W7Cnq5 get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
