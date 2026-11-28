package p175fm;

import Il.LNd998w;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import org.json.JSONObject;
import p298jm.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements JQAVH, LNd998w {
    public static volatile AAnYcst xINpNt2d;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public final LNd998w gmzPK;
    public final Hl.MY3jR njNibPNp;
    public final JQAVH vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Hl.MY3jR rechargeLocalDataSource, JQAVH rechargeRemoteDataSource, LNd998w commonRemoteDataSource) {
            AAnYcst aAnYcst;
            Intrinsics.checkNotNullParameter(rechargeLocalDataSource, "rechargeLocalDataSource");
            Intrinsics.checkNotNullParameter(rechargeRemoteDataSource, "rechargeRemoteDataSource");
            Intrinsics.checkNotNullParameter(commonRemoteDataSource, "commonRemoteDataSource");
            AAnYcst aAnYcst2 = AAnYcst.xINpNt2d;
            if (aAnYcst2 != null) {
                return aAnYcst2;
            }
            synchronized (this) {
                aAnYcst = new AAnYcst(rechargeLocalDataSource, rechargeRemoteDataSource, commonRemoteDataSource, null);
                AAnYcst.xINpNt2d = aAnYcst;
            }
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AAnYcst(Hl.MY3jR mY3jR, JQAVH jqavh, LNd998w lNd998w, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, jqavh, lNd998w);
    }

    @Override // p298jm.JQAVH
    public void cn2fu(String tag, String orderId, String extraQueryParams, Ml.JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(extraQueryParams, "extraQueryParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.vo5p9AUA.cn2fu(tag, orderId, extraQueryParams, onSuccess, obj);
    }

    @Override // Il.LNd998w
    public void dUI84(String tag, String walletToken, Ml.JQAVH onSuccess, String str, String str2, boolean z10, JSONObject jsonCart, boolean z11, String str3, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(walletToken, "walletToken");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        this.gmzPK.dUI84(tag, walletToken, onSuccess, str, str2, z10, jsonCart, z11, str3, obj);
    }

    @Override // Il.LNd998w
    public void eLbhX59K(String tag, Ml.JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.gmzPK.eLbhX59K(tag, onSuccess, obj);
    }

    @Override // Il.LNd998w
    public void eszJ2B0a(String tag, Ml.JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.gmzPK.eszJ2B0a(tag, onSuccess, obj);
    }

    @Override // Il.LNd998w
    public void ivfTYNl(String tag, Ml.JQAVH onSuccess, String rechargeNumber, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        this.gmzPK.ivfTYNl(tag, onSuccess, rechargeNumber, obj);
    }

    @Override // p298jm.JQAVH
    public void jAM6dcNA(String tag, String categoryId, Ml.JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.vo5p9AUA.jAM6dcNA(tag, categoryId, onSuccess, obj);
    }

    @Override // p298jm.JQAVH
    public void oG3PNj(String tag, Ml.JQAVH onSuccess, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.vo5p9AUA.oG3PNj(tag, onSuccess, obj);
    }

    @Override // p298jm.JQAVH
    public void rCZ0V(String tag, Ml.JQAVH onSuccess, String url, String productMasterNumber, String productMasterId, String rechargeMasterPrice, CJROrderedCart masterProduct, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(productMasterNumber, "productMasterNumber");
        Intrinsics.checkNotNullParameter(productMasterId, "productMasterId");
        Intrinsics.checkNotNullParameter(rechargeMasterPrice, "rechargeMasterPrice");
        Intrinsics.checkNotNullParameter(masterProduct, "masterProduct");
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh != null) {
            jqavh.rCZ0V(tag, onSuccess, url, productMasterNumber, productMasterId, rechargeMasterPrice, masterProduct, obj);
        }
    }

    @Override // Il.LNd998w
    public void zDWsfFRp(String tag, Ml.JQAVH onSuccess, JSONObject jsonCart, String screenName, CJRCommonNetworkCall.UserFacing userFacing, Object obj, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        this.gmzPK.zDWsfFRp(tag, onSuccess, jsonCart, screenName, userFacing, obj, i10, z10);
    }

    public AAnYcst(Hl.MY3jR mY3jR, JQAVH jqavh, LNd998w lNd998w) {
        this.njNibPNp = mY3jR;
        this.vo5p9AUA = jqavh;
        this.gmzPK = lNd998w;
    }
}
