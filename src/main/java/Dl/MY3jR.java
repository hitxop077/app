package Dl;

import Il.LNd998w;
import Ml.JQAVH;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.common.utils.BgOcqi;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR implements Hl.MY3jR, LNd998w {
    public static final C0031MY3jR gmzPK = new C0031MY3jR(null);
    public static volatile MY3jR zYD7SXW6;
    public final Hl.MY3jR njNibPNp;
    public final LNd998w vo5p9AUA;

    /* JADX INFO: renamed from: Dl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0031MY3jR {
        public /* synthetic */ C0031MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Hl.MY3jR rechargeLocalDataSource, LNd998w rechargeRemoteDataSource) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(rechargeLocalDataSource, "rechargeLocalDataSource");
            Intrinsics.checkNotNullParameter(rechargeRemoteDataSource, "rechargeRemoteDataSource");
            MY3jR mY3jR2 = MY3jR.zYD7SXW6;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = new MY3jR(rechargeLocalDataSource, rechargeRemoteDataSource);
                MY3jR.zYD7SXW6 = mY3jR;
            }
            return mY3jR;
        }

        public C0031MY3jR() {
        }
    }

    public MY3jR(Hl.MY3jR rechargeLocalDataSource, LNd998w rechargeRemoteDataSource) {
        Intrinsics.checkNotNullParameter(rechargeLocalDataSource, "rechargeLocalDataSource");
        Intrinsics.checkNotNullParameter(rechargeRemoteDataSource, "rechargeRemoteDataSource");
        this.njNibPNp = rechargeLocalDataSource;
        this.vo5p9AUA = rechargeRemoteDataSource;
    }

    @Override // Il.LNd998w
    public void dUI84(String tag, String walletToken, JQAVH onSuccess, String str, String str2, boolean z10, JSONObject jsonCart, boolean z11, String str3, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(walletToken, "walletToken");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        this.vo5p9AUA.dUI84(tag, walletToken, onSuccess, str, str2, z10, jsonCart, z11, str3, obj);
    }

    @Override // Il.LNd998w
    public void eLbhX59K(String tag, JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.vo5p9AUA.eLbhX59K(tag, onSuccess, obj);
    }

    @Override // Il.LNd998w
    public void eszJ2B0a(String tag, JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.vo5p9AUA.eszJ2B0a(tag, onSuccess, obj);
    }

    @Override // Il.LNd998w
    public void ivfTYNl(String tag, JQAVH onSuccess, String rechargeNumber, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        this.vo5p9AUA.ivfTYNl(tag, onSuccess, rechargeNumber, obj);
    }

    @Override // Hl.MY3jR
    public boolean osx7Pl0E() {
        BgOcqi.ivfTYNl(true);
        return this.njNibPNp.osx7Pl0E();
    }

    @Override // Il.LNd998w
    public void zDWsfFRp(String tag, JQAVH onSuccess, JSONObject jsonCart, String screenName, CJRCommonNetworkCall.UserFacing userFacing, Object obj, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        this.vo5p9AUA.zDWsfFRp(tag, onSuccess, jsonCart, screenName, userFacing, obj, i10, z10);
    }
}
