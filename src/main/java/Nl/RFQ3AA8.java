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
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 extends MY3jR {
    public String dUI84;
    public CJRCommonNetworkCall ivfTYNl;
    public CJRCommonNetworkCallBuilder osx7Pl0E;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Map map2, String str2, Object obj) {
        this(tag, str, listener, model, map, map2, str2, CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.SILENT, "NONE", null, obj, 0, 0, 24576, null);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public final void dUI84(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (cJRCommonNetworkCall == null || cJRCommonNetworkCall == null) {
            return;
        }
        cJRCommonNetworkCall.setTag(tag);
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

    public final void oZ7qYn(boolean z10) {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.setShouldSkipCache(!z10);
        }
    }

    public final void osx7Pl0E() {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.ivfTYNl;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.performNetworkRequest();
        }
    }

    public final void zDWsfFRp(String str, N1vNRFSd n1vNRFSd, IJRPaytmDataModel iJRPaytmDataModel, Map map, Map map2, String str2, String str3, List list, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, CJRCommonNetworkCall.MethodType methodType, String str4, int i10, int i11) {
        Context contextAXYSYCVY = XbU7b.eszJ2B0a.aXYSYCVY();
        if (str == null || contextAXYSYCVY == null) {
            return;
        }
        this.dUI84 = str;
        CJRCommonNetworkCallBuilder type = eszJ2B0a(contextAXYSYCVY, str, n1vNRFSd, iJRPaytmDataModel, map2, list).setType(methodType);
        type.setRequestQueryParamsMap(map);
        type.setRequestBody(str2);
        type.setVerticalId(verticalId);
        type.setScreenName(str3);
        type.setUserFacing(userFacing);
        type.setTimeOut(i10);
        type.setRetryCount(i11);
        type.setShouldSkipCache(true);
        type.setVolleyCacheKey(str4);
        this.osx7Pl0E = type;
        this.ivfTYNl = type.build();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Map map2, String str2, String str3, Object obj) {
        this(tag, str, listener, model, map, map2, str2, CJRCommonNetworkCall.MethodType.POST, str3, obj);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Map map2, String str2, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userfacing, String screenName, Object obj) {
        this(tag, str, listener, model, map, map2, str2, CJRCommonNetworkCall.MethodType.POST, verticalId, userfacing, screenName, null, obj, 0, 0, 24576, null);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(userfacing, "userfacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Map map2, String str2, CJRCommonNetworkCall.MethodType httpRequestMethod, Object obj) {
        this(tag, str, listener, model, map, map2, str2, httpRequestMethod, CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.SILENT, "None", null, obj, 0, 0, 24576, null);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(httpRequestMethod, "httpRequestMethod");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Map map2, String str2, CJRCommonNetworkCall.MethodType httpRequestMethod, String str3, Object obj) {
        this(tag, str, listener, model, map, map2, str2, httpRequestMethod, CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.SILENT, "None", str3, obj, 0, 0, 24576, null);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(httpRequestMethod, "httpRequestMethod");
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel, Map map, Map map2, String str3, CJRCommonNetworkCall.MethodType methodType, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, String str4, String str5, Object obj, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, jqavh, iJRPaytmDataModel, (i12 & 16) != 0 ? null : map, (i12 & 32) != 0 ? null : map2, (i12 & 64) != 0 ? null : str3, (i12 & 128) != 0 ? CJRCommonNetworkCall.MethodType.POST : methodType, (i12 & 256) != 0 ? CJRCommonNetworkCall.VerticalId.RECHARGES : verticalId, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? CJRCommonNetworkCall.UserFacing.SILENT : userFacing, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "None" : str4, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str5, (i12 & 4096) != 0 ? null : obj, (i12 & 8192) != 0 ? 60000 : i10, (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? 1 : i11);
    }

    public RFQ3AA8(String tag, String str, JQAVH listener, IJRPaytmDataModel model, Map map, Map map2, String str2, CJRCommonNetworkCall.MethodType methodType, CJRCommonNetworkCall.VerticalId vertical, CJRCommonNetworkCall.UserFacing userfacing, String screenName, String str3, Object obj, int i10, int i11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(methodType, "methodType");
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
        zDWsfFRp(str, new N1vNRFSd(tag, listener, str, screenName, obj), model, map, map2, str2, screenName, null, vertical, userfacing, methodType, str3, i10, i11);
    }
}
