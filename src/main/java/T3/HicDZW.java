package T3;

import com.paytm.android.pd.db.DiscoveryDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements X9.N1vNRFSd {
    public final N1vNRFSd aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public HicDZW(N1vNRFSd n1vNRFSd, X9.JQAVH jqavh) {
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = jqavh;
    }

    public static Q3.MY3jR eLbhX59K(N1vNRFSd n1vNRFSd, DiscoveryDB discoveryDB) {
        return (Q3.MY3jR) X9.HicDZW.ivfTYNl(n1vNRFSd.aXYSYCVY(discoveryDB));
    }

    public static HicDZW eszJ2B0a(N1vNRFSd n1vNRFSd, X9.JQAVH jqavh) {
        return new HicDZW(n1vNRFSd, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Q3.MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (DiscoveryDB) this.eLbhX59K.get());
    }
}
