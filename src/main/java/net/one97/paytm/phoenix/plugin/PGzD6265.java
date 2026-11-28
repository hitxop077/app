package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.aa.perfiossdk.PerfiosSDK;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils;
import net.one97.paytm.phoenix.bridgeHandlers.riskInfo.GetRiskInfoHandler;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PGzD6265 extends net.one97.paytm.phoenix.core.AAnYcst implements net.one97.paytm.phoenix.bridgeHandlers.MY3jR {
    public H5Event njNibPNp;
    public Fi.RFQ3AA8 vo5p9AUA;

    public PGzD6265() {
        super("invokeNativeFunc");
    }

    @Override // net.one97.paytm.phoenix.bridgeHandlers.MY3jR
    public void eLbhX59K(JSONObject result, String str, PerfiosSDK.RequestType requestType) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        PaytmPhoenixCommonUtil.eszJ2B0a.wtGiK9b(this.njNibPNp, result, this.vo5p9AUA, str, requestType);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x0167  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String strFk0tr;
        H5Event h5Event;
        Oi.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        this.njNibPNp = event;
        this.vo5p9AUA = bridgeContext;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        Context contextCa3iT = (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null) ? null : mY3jRQ1ORKN.ca3iT();
        Yi.O5Z56VT6.MY3jR containerData = getContainerData();
        if (containerData == null || (strFk0tr = containerData.fk0tr()) == null) {
            strFk0tr = "";
        }
        BridgeHandlerUtils bridgeHandlerUtils = BridgeHandlerUtils.eszJ2B0a;
        String strOsx7Pl0E = bridgeHandlerUtils.osx7Pl0E(event);
        String strZDWsfFRp = bridgeHandlerUtils.zDWsfFRp(event);
        if (Intrinsics.areEqual(strOsx7Pl0E, "perfIOS")) {
            if (!yxejkub(strFk0tr, "whitelisted_aids_perfios")) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.FORBIDDEN, null, 4, null);
                return true;
            }
            new net.one97.paytm.phoenix.bridgeHandlers.RFQ3AA8(event, bridgeContext).eszJ2B0a(contextCa3iT, this);
        } else if (Intrinsics.areEqual(strOsx7Pl0E, "chatH5SDK")) {
            Activity activity = event.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity == null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
                return true;
            }
            if (!yxejkub(strFk0tr, "whitelisted_aids_chat")) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.FORBIDDEN, null, 4, null);
                return true;
            }
            AppCompatActivity appCompatActivity2 = appCompatActivity;
            net.one97.paytm.phoenix.bridgeHandlers.chatSDK.MY3jR.osx7Pl0E(net.one97.paytm.phoenix.bridgeHandlers.chatSDK.MY3jR.eszJ2B0a, appCompatActivity2, event, bridgeContext, androidx.lifecycle.IMpOqqn.eszJ2B0a(appCompatActivity2), null, 16, null);
        } else if (strZDWsfFRp != null) {
            switch (strZDWsfFRp) {
                case "passReminders":
                    new net.one97.paytm.phoenix.bridgeHandlers.AAnYcst(event, bridgeContext).eLbhX59K();
                    break;
                case "getSFVerticalData":
                    new net.one97.paytm.storefront.PGzD6265(event, bridgeContext).zDWsfFRp();
                    break;
                case "PaytmFbEvent":
                    new Gi.MY3jR().eszJ2B0a(event, bridgeContext);
                    break;
                case "removeSFVerticalData":
                    new net.one97.paytm.storefront.PGzD6265(event, bridgeContext).dUI84();
                    break;
                case "getJWTToken":
                    new Ii.MY3jR().aXYSYCVY(event, bridgeContext);
                    break;
                case "updateProgressItems":
                    new net.one97.paytm.storefront.PGzD6265(event, bridgeContext).zPJpxWz();
                    break;
                case "getRiskExtendedInfo":
                    new GetRiskInfoHandler().aXYSYCVY(event, bridgeContext);
                    break;
                case "completeInAppUpdate":
                    new Hi.MY3jR().eszJ2B0a(event, bridgeContext);
                    break;
                case "updateSFVerticalData":
                    new net.one97.paytm.storefront.PGzD6265(event, bridgeContext).qLLw0g();
                    break;
                default:
                    h5Event = this.njNibPNp;
                    if (h5Event != null) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                    }
                    break;
            }
        } else {
            h5Event = this.njNibPNp;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            }
        }
        return true;
    }

    @Override // net.one97.paytm.phoenix.bridgeHandlers.MY3jR
    public void onError(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str2);
        jSONObject.put("transactionId", str);
        jSONObject.put("exception", str3);
        jSONObject.put("success", false);
        H5Event h5Event = this.njNibPNp;
        if (h5Event != null) {
            sendError(h5Event, jSONObject);
        }
    }

    public final boolean yxejkub(String str, String str2) {
        return PaytmPhoenixCommonUtil.eszJ2B0a.aXYSYCVY(str, str2);
    }
}
