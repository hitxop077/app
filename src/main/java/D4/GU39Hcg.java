package D4;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements IJRDataModel {
    public static final int $stable = 0;
    private final String deepLink;
    private final String title;
    private final CWlPQz9u txnUid;

    public GU39Hcg(String title, String deepLink, CWlPQz9u txnUid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(txnUid, "txnUid");
        this.title = title;
        this.deepLink = deepLink;
        this.txnUid = txnUid;
    }

    public static /* synthetic */ GU39Hcg copy$default(GU39Hcg gU39Hcg, String str, String str2, CWlPQz9u cWlPQz9u, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gU39Hcg.title;
        }
        if ((i10 & 2) != 0) {
            str2 = gU39Hcg.deepLink;
        }
        if ((i10 & 4) != 0) {
            cWlPQz9u = gU39Hcg.txnUid;
        }
        return gU39Hcg.copy(str, str2, cWlPQz9u);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final CWlPQz9u component3() {
        return this.txnUid;
    }

    public final GU39Hcg copy(String title, String deepLink, CWlPQz9u txnUid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(txnUid, "txnUid");
        return new GU39Hcg(title, deepLink, txnUid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.title, gU39Hcg.title) && Intrinsics.areEqual(this.deepLink, gU39Hcg.deepLink) && Intrinsics.areEqual(this.txnUid, gU39Hcg.txnUid);
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getTitle() {
        return this.title;
    }

    public final CWlPQz9u getTxnUid() {
        return this.txnUid;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.deepLink.hashCode()) * 31) + this.txnUid.hashCode();
    }

    public String toString() {
        return "RecentTransactionData(title=" + this.title + ", deepLink=" + this.deepLink + ", txnUid=" + this.txnUid + ")";
    }
}
