package T3;

import android.content.Context;
import com.paytm.android.pd.db.DiscoveryDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements X9.N1vNRFSd {
    public final N1vNRFSd aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public GU39Hcg(N1vNRFSd n1vNRFSd, X9.JQAVH jqavh) {
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = jqavh;
    }

    public static DiscoveryDB eLbhX59K(N1vNRFSd n1vNRFSd, Context context) {
        return (DiscoveryDB) X9.HicDZW.ivfTYNl(n1vNRFSd.eszJ2B0a(context));
    }

    public static GU39Hcg eszJ2B0a(N1vNRFSd n1vNRFSd, X9.JQAVH jqavh) {
        return new GU39Hcg(n1vNRFSd, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public DiscoveryDB get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
