package net.one97.paytm.phoenix.bridgeHandlers.riskInfo;

import Ac.HicDZW;
import Fi.AAnYcst;
import Fi.RFQ3AA8;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Utils.RiskExtendedInfoHolder;
import net.one97.paytm.nativesdk.common.model.RiskExtendedInfo;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GetRiskInfoHandler {
    public final String eszJ2B0a = "GetRiskInfoHandler";
    public final String aXYSYCVY = ScanNPayPaymentsConstants.KEY_RISK_INFO;
    public final String eLbhX59K = "Risk Info Data retrieved is null";
    public final String zDWsfFRp = "Error in risk info data retrieval";

    public final void aXYSYCVY(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            String strEszJ2B0a = eszJ2B0a();
            if (strEszJ2B0a == null) {
                eLbhX59K(event, bridgeContext, this.eLbhX59K, AAnYcst.UNKNOWN_ERROR);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(this.aXYSYCVY, new JSONObject(strEszJ2B0a));
            jSONObject.toString();
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(event, jSONObject, bridgeContext);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            eLbhX59K(event, bridgeContext, this.zDWsfFRp, AAnYcst.UNKNOWN_ERROR);
        }
    }

    public final void eLbhX59K(H5Event h5Event, RFQ3AA8 rfq3aa8, String str, AAnYcst aAnYcst) throws JSONException {
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, aAnYcst, str, rfq3aa8);
    }

    public final String eszJ2B0a() {
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<RiskExtendedInfo>() { // from class: net.one97.paytm.phoenix.bridgeHandlers.riskInfo.GetRiskInfoHandler$getRiskInfoAsJsonString$type$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return gson.toJson(RiskExtendedInfoHolder.INSTANCE.getInfo(), type);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            return null;
        }
    }
}
