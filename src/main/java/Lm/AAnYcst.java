package Lm;

import Tm.Ulw.WLAGPlVMjw;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import net.one97.paytm.common.utils.LNd998w;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.scanner.models.networkmodels.NetworkRequestBuilder;
import net.one97.paytm.scanner.models.networkmodels.NetworkResource;
import net.one97.paytm.scanner.models.networkmodels.Status;
import net.one97.paytm.scanner.models.networkmodels.WalletNetworkRequest;
import net.one97.paytm.scanner.models.singleapi.SingleAPIResponseV2;
import net.one97.paytm.scanner.utils.HicDZW;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst {
    public static /* synthetic */ void eszJ2B0a(PaytmCommonApiListener paytmCommonApiListener, NetworkResource networkResource) {
        if (networkResource.getStatus() == Status.SUCCESS) {
            System.currentTimeMillis();
            paytmCommonApiListener.onApiSuccess(networkResource.getData());
        } else if (networkResource.getStatus() == Status.ERROR) {
            paytmCommonApiListener.handleErrorCode(networkResource.getError().getStatusCode(), networkResource.getError().getIjrPaytmDataModel(), networkResource.getError().getNetworkCustomError());
        }
    }

    public void aXYSYCVY(Context context, String str, String str2, String str3, int i10, final PaytmCommonApiListener paytmCommonApiListener) {
        WalletNetworkRequest walletNetworkRequestBuild;
        String recentPayMode;
        LNd998w lNd998w;
        JSONObject recentPayModeObject;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        HashMap map = new HashMap();
        try {
            map.put("token", VVpVRy.zDWsfFRp(context));
            map.put("tokenType", Lx1jI.hdY4U1I().toUpperCase(Locale.ROOT));
            map.put("Content-Type", "application/json");
            String str4 = Lx1jI.d3penA(context) + System.currentTimeMillis();
            jSONObject2.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject2.put("version", Ec.MY3jR.eszJ2B0a().getVersionName());
            jSONObject2.put("channelId", SDKConstants.APP);
            if (TextUtils.isEmpty(str2)) {
                jSONObject3.put("merchantVpa", str3);
            } else {
                jSONObject3.put("qrCodeId", str2);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject3.put("orderId", str);
            }
            jSONObject3.put("tpap", true);
            if (i10 == 2) {
                jSONObject3.put(SDKConstants.IS_LITE_ELIGIBLE, false);
            } else {
                jSONObject3.put(SDKConstants.IS_LITE_ELIGIBLE, Ec.MY3jR.eszJ2B0a().getBooleanFromGTM("p2m_isLiteEligible", true));
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(SDKConstants.TWOFA_REQUIRED, true);
            jSONObject4.put("txnType", SDKConstants.P2M);
            jSONObject3.put(SDKConstants.TWOFA_DETAILS, jSONObject4);
            String str5 = "last_paid_instrument_false";
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            boolean zEszJ2B0a = hicDZW.eszJ2B0a(context, Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.SCAN_PAY_ENABLE_BACKEND_INSTRUMENT_PRIORITY_ANDROID, -1));
            boolean zEszJ2B0a2 = hicDZW.eszJ2B0a(context, Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.SCAN_PAY_ENABLE_LAST_PAID_INSTRUMENT_ANDROID, -1));
            if (!zEszJ2B0a || !zEszJ2B0a2 || (recentPayMode = (lNd998w = LNd998w.INSTANCE).getRecentPayMode(context)) == null || (!(recentPayMode.equals("PAYTM_DIGITAL_CREDIT") || recentPayMode.equals("BALANCE") || recentPayMode.equals("UPI_LITE") || recentPayMode.equals("UPI_CC") || recentPayMode.equals("PPBL") || recentPayMode.equals("UPI")) || (recentPayModeObject = lNd998w.getRecentPayModeObject(context)) == null)) {
                recentPayMode = "";
            } else {
                jSONObject3.put(ScanNPayPaymentsConstants.RECENT_PAY_MODE, recentPayModeObject);
                str5 = "last_paid_instrument_true";
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            arrayList.add("");
            arrayList.add("");
            arrayList.add("");
            arrayList.add(str5);
            arrayList.add(recentPayMode);
            Ec.MY3jR.eszJ2B0a().sendNewCustomGTMEventsWithMultipleLabel(context, "offline_payments_1", "last_paid_instrument_sent_BE", arrayList, null, ScanPayDeeplinkConstants.FT_CASHIER_SHEET, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS.name());
            jSONObject3.put("isPayInstrumentPriorityRequired", zEszJ2B0a);
            jSONObject2.put("requestId", str4);
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, jSONObject2);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            e10.getLocalizedMessage();
        }
        HashMap map2 = new HashMap();
        String stringFromGTM = Ec.MY3jR.eszJ2B0a().getStringFromGTM("fetchQRPaymentDetailsSingleApi_v3", WLAGPlVMjw.bDRYymugCfElVAT);
        map2.put("device-id", ZTkvew3.c1pvtY(context));
        map2.put("appVersion", Ec.MY3jR.eszJ2B0a().getVersionName());
        map2.put("client", "androidapp");
        if (!TextUtils.isEmpty(str)) {
            map2.put("orderId", str);
        }
        if (!Lx1jI.eGN7m5(context) || (walletNetworkRequestBuild = new NetworkRequestBuilder(CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS).setURL(stringFromGTM).setResultModel(new SingleAPIResponseV2()).setHeaders(map).setQueryParam(map2).setRequestBody(jSONObject.toString()).build()) == null) {
            return;
        }
        walletNetworkRequestBuild.perform().observeForever(new RNKsLmd() { // from class: Lm.MY3jR
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.eszJ2B0a(paytmCommonApiListener, (NetworkResource) obj);
            }
        });
        System.currentTimeMillis();
    }
}
