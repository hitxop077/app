package net.one97.paytm.v2.repo;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.BlankData;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w implements N1vNRFSd {
    public final Context eszJ2B0a;

    public LNd998w(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd aXYSYCVY(String str, String str2, String str3, String screenName) throws JSONException {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AfGFIA afGFIA = new AfGFIA();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put(SDKConstants.KEY_REFERENCE_ID, str2);
        jSONObject.put("redemptionType", str3);
        String strSMxPLer = Tp.N1vNRFSd.eszJ2B0a.sMxPLer();
        if (strSMxPLer == null) {
            strSMxPLer = "";
        }
        String str4 = strSMxPLer;
        if (!TextUtils.isEmpty(str4)) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            HashMap mapGOqrBax = CommonMethods.eszJ2B0a.gOqrBax();
            mapGOqrBax.put("X-USER-ID", Lx1jI.mdZSo(this.eszJ2B0a));
            Unit unit = Unit.INSTANCE;
            commonUtility.yxejkub(methodType, str4, mapGOqrBax, new ScratchCardModel(), jSONObject.toString(), afGFIA, screenName, CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd eLbhX59K(ScratchCardData scratchCardData) throws JSONException {
        Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
        AfGFIA afGFIA = new AfGFIA();
        String strQCP0O = Tp.N1vNRFSd.eszJ2B0a.qCP0O();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventType", "SCRATCHED");
        String str = scratchCardData.scratchCardId;
        if (str == null) {
            str = "";
        }
        jSONObject.put("eventValue", str);
        if (TextUtils.isEmpty(strQCP0O)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, strQCP0O, CommonMethods.eszJ2B0a.bzHsCEa(), new CashBackTxnOrderStatus(), jSONObject.toString(), afGFIA, "v7PostTxnCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 0, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd eszJ2B0a(String txnId, String txnSoruce, String str, String str2, String str3) throws JSONException {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(txnSoruce, "txnSoruce");
        AfGFIA afGFIA = new AfGFIA();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put(SDKConstants.KEY_REFERENCE_ID, str2);
        jSONObject.put("redemptionType", str3);
        jSONObject.put("transactionSource", txnSoruce);
        jSONObject.put("transactionId", txnId);
        String strAsrpyB = Tp.N1vNRFSd.eszJ2B0a.asrpyB();
        if (strAsrpyB == null) {
            strAsrpyB = "";
        }
        String str4 = strAsrpyB;
        if (!TextUtils.isEmpty(str4)) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            HashMap mapGOqrBax = CommonMethods.eszJ2B0a.gOqrBax();
            mapGOqrBax.put("X-USER-ID", Lx1jI.mdZSo(this.eszJ2B0a));
            Unit unit = Unit.INSTANCE;
            commonUtility.yxejkub(methodType, str4, mapGOqrBax, new CashbackAllCards(), jSONObject.toString(), afGFIA, "V2ScratchCardCarouselActivity", CJRCommonNetworkCall.UserFacing.USER_FACING, 0, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        Objects.toString(afGFIA.getValue());
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd ivfTYNl(String scratchCardId, String screenName) {
        Intrinsics.checkNotNullParameter(scratchCardId, "scratchCardId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String strWzitIAJ8 = Tp.N1vNRFSd.eszJ2B0a.wzitIAJ8();
        AfGFIA afGFIA = new AfGFIA();
        if (TextUtils.isEmpty(strWzitIAJ8)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.PUT, strWzitIAJ8 + scratchCardId + "/status", CommonMethods.eszJ2B0a.gOqrBax(), new ScratchCardModel(), "{\"scratchCardAction\": \"SCRATCHED\"}", afGFIA, screenName, CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd osx7Pl0E(String str, String str2, String referenceId) throws JSONException {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        String strAB0u11 = Tp.N1vNRFSd.eszJ2B0a.aB0u11();
        if (strAB0u11 == null) {
            strAB0u11 = "";
        }
        String str3 = strAB0u11;
        AfGFIA afGFIA = new AfGFIA();
        if (!TextUtils.isEmpty(str3)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            jSONObject.put("redemptionType", str2);
            jSONObject.put(SDKConstants.KEY_REFERENCE_ID, referenceId);
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            HashMap mapGOqrBax = CommonMethods.eszJ2B0a.gOqrBax();
            mapGOqrBax.put("X-USER-ID", Lx1jI.mdZSo(this.eszJ2B0a));
            Unit unit = Unit.INSTANCE;
            commonUtility.yxejkub(methodType, str3, mapGOqrBax, new BlankData(), jSONObject.toString(), afGFIA, "V2ScratchCardCarouselActivity", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd zDWsfFRp(String str, String str2, String referenceId) throws JSONException {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        String strAx4dV = Tp.N1vNRFSd.eszJ2B0a.ax4dV();
        if (strAx4dV == null) {
            strAx4dV = "";
        }
        String str3 = strAx4dV;
        AfGFIA afGFIA = new AfGFIA();
        if (!TextUtils.isEmpty(str3)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            jSONObject.put("redemptionType", str2);
            jSONObject.put(SDKConstants.KEY_REFERENCE_ID, referenceId);
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            HashMap mapGOqrBax = CommonMethods.eszJ2B0a.gOqrBax();
            mapGOqrBax.put("X-USER-ID", Lx1jI.mdZSo(this.eszJ2B0a));
            Unit unit = Unit.INSTANCE;
            commonUtility.yxejkub(methodType, str3, mapGOqrBax, new CashbackAllCards(), jSONObject.toString(), afGFIA, "V2ScratchCardCarouselActivity", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }
}
