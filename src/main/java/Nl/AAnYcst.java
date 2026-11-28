package Nl;

import Ml.JQAVH;
import Pl.XbU7b;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends MY3jR {
    public CJRCommonNetworkCall ivfTYNl;
    public String osx7Pl0E;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Object obj) {
        this(tag, str, listener, model, map, null, CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.SILENT, "NONE", obj, 0, 0, 3072, null);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public final void dUI84(boolean z10) {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.setShouldSkipCache(!z10);
        }
    }

    public final String ivfTYNl() {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (!((cJRCommonNetworkCall != null ? cJRCommonNetworkCall.getTag() : null) instanceof String)) {
            return null;
        }
        CJRCommonNetworkCall cJRCommonNetworkCall2 = this.ivfTYNl;
        Object tag = cJRCommonNetworkCall2 != null ? cJRCommonNetworkCall2.getTag() : null;
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        return (String) tag;
    }

    public final void oZ7qYn(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.setTag(tag);
        }
    }

    public final void osx7Pl0E() {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.performNetworkRequest();
        }
    }

    public final void zDWsfFRp(String str, N1vNRFSd n1vNRFSd, IJRPaytmDataModel iJRPaytmDataModel, Map map, Map map2, String str2, String str3, List list, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, CJRCommonNetworkCall.MethodType methodType, int i10, int i11) {
        Context contextAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY();
        if (str == null || contextAXYSYCVY == null) {
            return;
        }
        this.osx7Pl0E = str;
        CJRCommonNetworkCallBuilder type = eszJ2B0a(contextAXYSYCVY, str, n1vNRFSd, iJRPaytmDataModel, map2, list).setType(methodType);
        type.setRequestQueryParamsMap(map);
        type.setRequestBody(str2);
        type.setVerticalId(verticalId);
        type.setScreenName(str3);
        type.setUserFacing(userFacing);
        type.setShouldSkipCache(true);
        type.setTimeOut(i10);
        type.setRetryCount(i11);
        this.ivfTYNl = type.build();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Object obj, int i10, int i11) {
        this(tag, str, listener, model, map, null, CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.SILENT, "NONE", obj, i10, i11);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public /* synthetic */ AAnYcst(String str, String str2, JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel, Map map, String str3, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, String str4, Object obj, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, jqavh, iJRPaytmDataModel, map, (i12 & 32) != 0 ? null : str3, (i12 & 64) != 0 ? CJRCommonNetworkCall.VerticalId.RECHARGES : verticalId, (i12 & 128) != 0 ? CJRCommonNetworkCall.UserFacing.SILENT : userFacing, (i12 & 256) != 0 ? "NONE" : str4, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : obj, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 60000 : i10, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 1 : i11);
    }

    public AAnYcst(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, String str2, CJRCommonNetworkCall.VerticalId vertical, CJRCommonNetworkCall.UserFacing userfacing, String screenName, Object obj, int i10, int i11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(userfacing, "userfacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (obj instanceof p451om.AAnYcst) {
            p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
            aAnYcst.c1pvtY(Lx1jI.sgsBv(str));
            p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.jAM6dcNA(Integer.valueOf(i10));
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.rJCQt16(Integer.valueOf(i11));
            }
        }
        zDWsfFRp(str, new N1vNRFSd(tag, listener, str, screenName, obj), model, null, map, str2, screenName, null, vertical, userfacing, CJRCommonNetworkCall.MethodType.GET, i10, i11);
    }
}
