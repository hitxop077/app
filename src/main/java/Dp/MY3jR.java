package Dp;

import Tp.N1vNRFSd;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseMyOfferModalV4;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseNewOfferDetailV4;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseTNCModal;
import net.one97.paytm.common.entity.vipcashback.CashBackGameDetailV4;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements AAnYcst {
    public final Context eszJ2B0a;

    public MY3jR(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x008c  */
    @Override // Dp.AAnYcst
    public ZKBAd aXYSYCVY(String campaignId, String str, String action) throws JSONException {
        String strXtDvlagA;
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(action, "action");
        AfGFIA afGFIA = new AfGFIA();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", action);
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            strXtDvlagA = N1vNRFSd.eszJ2B0a.xtDvlagA();
            if (strXtDvlagA != null) {
            }
            if (!TextUtils.isEmpty(str2)) {
                return afGFIA;
            }
            CashBackBaseMyOfferModalV4 cashBackBaseMyOfferModalV4 = new CashBackBaseMyOfferModalV4();
            jSONObject.put("campaignId", campaignId.toString());
            jSONObject.put("campaign_id", campaignId);
            jSONObject.put("action", action);
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, str2, CommonMethods.eszJ2B0a.gOqrBax(), cashBackBaseMyOfferModalV4, jSONObject.toString(), afGFIA, "GameActivate", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
            return afGFIA;
        }
        String strZDWsfFRp = N1vNRFSd.eszJ2B0a.zDWsfFRp();
        strXtDvlagA = (strZDWsfFRp != null ? strZDWsfFRp : "") + "/" + str;
        str2 = strXtDvlagA;
        if (!TextUtils.isEmpty(str2)) {
            return afGFIA;
        }
        CashBackBaseMyOfferModalV4 cashBackBaseMyOfferModalV5 = new CashBackBaseMyOfferModalV4();
        jSONObject.put("campaignId", campaignId.toString());
        jSONObject.put("campaign_id", campaignId);
        jSONObject.put("action", action);
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, str2, CommonMethods.eszJ2B0a.gOqrBax(), cashBackBaseMyOfferModalV5, jSONObject.toString(), afGFIA, "GameActivate", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // Dp.AAnYcst
    public ZKBAd eLbhX59K(String campaignId) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        String strOsx7Pl0E = N1vNRFSd.eszJ2B0a.osx7Pl0E();
        AfGFIA afGFIA = new AfGFIA();
        if (TextUtils.isEmpty(strOsx7Pl0E)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, strOsx7Pl0E + campaignId, CommonMethods.eszJ2B0a.gOqrBax(), new CashBackBaseNewOfferDetailV4(), null, afGFIA, "GameDetailCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // Dp.AAnYcst
    public ZKBAd eszJ2B0a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        AfGFIA afGFIA = new AfGFIA();
        if (TextUtils.isEmpty(url)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, url, CommonMethods.eszJ2B0a.gOqrBax(), new CashBackBaseTNCModal(), null, afGFIA, "CashBackTnC", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // Dp.AAnYcst
    public ZKBAd zDWsfFRp(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        AfGFIA afGFIA = new AfGFIA();
        String strIQJlO = N1vNRFSd.eszJ2B0a.iQJlO();
        if (TextUtils.isEmpty(strIQJlO)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, strIQJlO + gameId, CommonMethods.eszJ2B0a.gOqrBax(), new CashBackGameDetailV4(), null, afGFIA, "GameDetailCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }
}
