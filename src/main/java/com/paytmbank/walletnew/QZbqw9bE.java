package com.paytmbank.walletnew;

import android.content.Context;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QZbqw9bE implements FtzTzIH2 {
    public static final QZbqw9bE eszJ2B0a = new QZbqw9bE();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ FtzTzIH2.AAnYcst njNibPNp;

        public AAnYcst(FtzTzIH2.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.a(pBNetworkCustomError != null ? pBNetworkCustomError.getAlertMessage() : null);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof REBykYG)) {
                return;
            }
            this.njNibPNp.eszJ2B0a((REBykYG) pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ FtzTzIH2.MY3jR njNibPNp;

        public MY3jR(FtzTzIH2.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.handleError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.CJRSubscribeAutoAdd");
            this.njNibPNp.eLbhX59K((SwmaT) pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ FtzTzIH2.LNd998w njNibPNp;

        public RFQ3AA8(FtzTzIH2.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            PBNetworkResponse pBNetworkResponse;
            int i11;
            if (pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null || !((i11 = pBNetworkResponse.statusCode) == 403 || i11 == 401 || i11 == 410)) {
                this.njNibPNp.handleError(pBNetworkCustomError);
            } else {
                this.njNibPNp.wtGiK9b(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof JnjO6rX)) {
                return;
            }
            this.njNibPNp.aXYSYCVY((JnjO6rX) pBNetworkDataModel);
        }
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void aXYSYCVY(String str, String str2, String str3, String requestType, FtzTzIH2.MY3jR callback) {
        String strRjljd6i;
        double d10;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        Context applicationContext = companion.getAddMoneyListener().getApplicationContext();
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.CREATE_SUBCRIPTION_URL_V2, "https://trust.paytmbank.com/wallet-web/subscription/v2/create");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            callback.a();
            return;
        }
        HashMap map = new HashMap();
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        map.put("Content-Type", "application/json");
        double d11 = 0.0d;
        if (str == null) {
            str = "0";
        }
        try {
            d10 = Double.parseDouble(str);
            if (str2 == null) {
                str2 = "0";
            }
            try {
                d11 = Double.parseDouble(str2);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            d10 = 0.0d;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("currencyCode", "INR");
            jSONObject2.put("minBalance", d10);
            jSONObject2.put("requestType", requestType);
            jSONObject2.put("topUpAmount", d11);
            if (str3 != null && str3.length() != 0) {
                jSONObject2.put("upFrontAmount", str3);
            }
            jSONObject.put("request", jSONObject2);
            jSONObject.put("operationType", "CREATE_EDIT_SUBSCRIPTION");
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("version", "1.0");
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new MY3jR(callback)).setContext(applicationContext).setModel(new SwmaT()).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setUrl(stringfromGTM).build();
        if (p497q7.Lx1jI.eGN7m5(applicationContext)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Intrinsics.checkNotNull(pBCommonNetworkCallBuild);
            callback.jdF33N(pBCommonNetworkCallBuild);
        }
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void eLbhX59K(String subsId, boolean z10, FtzTzIH2.AAnYcst disableSubscription) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(subsId, "subsId");
        Intrinsics.checkNotNullParameter(disableSubscription, "disableSubscription");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        Context applicationContext = companion.getAddMoneyListener().getApplicationContext();
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_REMOVE_SUBCRIPTION, "https://trust.paytmbank.com/wallet-web/subscription/remove");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            disableSubscription.a();
            return;
        }
        HashMap map = new HashMap();
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        map.put("Content-Type", "application/json");
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (z10 && subsId.length() != 0) {
                jSONObject2.put("tokenCancelled", z10);
                jSONObject2.put(SDKConstants.SUBS_ID, subsId);
            }
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("version", "1.0");
            jSONObject.put("operationType", "REMOVE_SUBSCRIPTION");
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new AAnYcst(disableSubscription)).setModel(new REBykYG()).setRequestHeaders(map).setUrl(stringfromGTM).setRequestBody(jSONObject.toString()).setRetryCount(z10 ? 2 : -1).setScreenName(AddMoneyConstants.BANK_WALLET + QZbqw9bE.class.getSimpleName()).build();
        if (p497q7.Lx1jI.eGN7m5(applicationContext)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Intrinsics.checkNotNull(pBCommonNetworkCallBuild);
            disableSubscription.jdF33N(pBCommonNetworkCallBuild);
        }
    }

    @Override // com.paytmbank.walletnew.FtzTzIH2
    public void eszJ2B0a(FtzTzIH2.LNd998w callback) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        Context applicationContext = companion.getAddMoneyListener().getApplicationContext();
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_SUBSCRIPTION_URL, AddMoneyGTMConstants.BANK_FETCH_SUBSCRIPTION_DETAIL);
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            callback.a();
            return;
        }
        String str = p497q7.Lx1jI.aXYSYCVY(applicationContext, stringfromGTM) + "&channel=paytmbank";
        HashMap map = new HashMap();
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        map.put("channel", "paytmbank");
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new RFQ3AA8(callback)).setUrl(str).setModel(new JnjO6rX()).setRequestHeaders(map).setRequestBody("").build();
        if (p497q7.Lx1jI.eGN7m5(applicationContext)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Intrinsics.checkNotNull(pBCommonNetworkCallBuild);
            callback.jdF33N(pBCommonNetworkCallBuild);
        }
    }
}
