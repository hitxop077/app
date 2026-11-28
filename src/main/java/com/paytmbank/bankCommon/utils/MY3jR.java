package com.paytmbank.bankCommon.utils;

import G8.AAnYcst;
import G8.AXWzg4r;
import G8.Ctz0A;
import G8.EzDLb;
import G8.IGWlX;
import G8.Jg4Z0Io9;
import G8.PNhZ1c;
import G8.ZIAa4n;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.K0;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static /* synthetic */ String zDWsfFRp(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = ZIAa4n.uTIfLNK0().oZ7qYn();
        }
        return mY3jR.ivfTYNl(str, str2);
    }

    public final IGWlX aXYSYCVY(Context context, String passCode, String confirmPassCode, String requestId, AAnYcst listener, EzDLb errorListener, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(passCode, "passCode");
        Intrinsics.checkNotNullParameter(confirmPassCode, "confirmPassCode");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        HashMap map = new HashMap();
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        map.put(PaymentBankConstants.VALIDATE_PASSCODE_HEADER_KEY, PasscodeEncryption.INSTANCE.getBankPasscodeRsakeyVersionUpdated());
        map.put("Authorization", strZDWsfFRp);
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put(PaymentBankConstants.REMOTE_ADDRESS, CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
        map.put("User-Agent", "ANDROID");
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("x-device-identifier", Lx1jI.baBvqf(context, (TelephonyManager) systemService));
        map.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("passcodeSetURL");
        if (!URLUtil.isValidUrl(stringFromGTM)) {
            stringFromGTM = StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://oauth-ite.paytmbank.com/bank-oauth/ext/v2/set-passcode" : "https://oauth.paytmbank.com/bank-oauth/ext/v2/set-passcode";
        }
        String str = stringFromGTM;
        Map mapZDWsfFRp = Bv3FS.zDWsfFRp(context, false);
        Intrinsics.checkNotNull(mapZDWsfFRp);
        osx7Pl0E(mapZDWsfFRp, context);
        JSONObject jSONObject = new JSONObject(mapZDWsfFRp);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("passcode", passCode);
            jSONObject2.put(PaymentBankConstants.EXTRA_CONFIRM_PASSCODE, confirmPassCode);
            jSONObject2.put("request_id", requestId);
            jSONObject2.put("device_info", jSONObject);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        HashMap map2 = new HashMap();
        map2.put("screen_name", screenName);
        return new Jg4Z0Io9(str, listener, errorListener, new K0(), null, map, jSONObject2.toString(), PBCommonNetworkCall.MethodType.POST, verticalId, userFacing, map2);
    }

    public final IGWlX eszJ2B0a(Context context, AAnYcst listener, EzDLb errorListener, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String screenName, String flowType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        HashMap map = new HashMap();
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        String strDUI84 = ZIAa4n.uTIfLNK0().dUI84();
        Intrinsics.checkNotNullExpressionValue(strDUI84, "getBankscopeClientId(...)");
        String strZDWsfFRp2 = zDWsfFRp(this, strDUI84, null, 2, null);
        map.put("Client-Id", strDUI84);
        map.put("Authorization", strZDWsfFRp2);
        if (strZDWsfFRp.length() != 0) {
            map.put("User-Token", strZDWsfFRp);
        }
        map.put("Content-Type", "application/json");
        map.put("client", "ANDROID");
        map.put("User-Agent", "B2C_ANDROID");
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("x-device-identifier", Lx1jI.baBvqf(context, (TelephonyManager) systemService));
        map.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("passcodeExistsURLV3");
        if (!URLUtil.isValidUrl(stringFromGTM)) {
            stringFromGTM = StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://oauth-ite.paytmbank.com/bank-oauth/ext/v3/passcode-exists" : "https://oauth.paytmbank.com/bank-oauth/ext/v3/passcode-exists";
        }
        String str = (((((stringFromGTM + Bv3FS.eLbhX59K(context, false)) + "&app_version=" + Lx1jI.aNB31q(context)) + "&os=" + Lx1jI.wzitIAJ8()) + "&registered_mobile_number=" + Lx1jI.jQ1un5PA(context)) + "&flowType=" + flowType) + "&requestId=" + (Lx1jI.d3penA(context) + System.currentTimeMillis());
        HashMap map2 = new HashMap();
        map2.put("screen_name", screenName);
        return new AXWzg4r(context, str, listener, errorListener, new K0(), null, map, verticalId, userFacing, map2);
    }

    public final String ivfTYNl(String str, String str2) {
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        HashMap map2 = new HashMap();
        map2.put("client-id", str);
        map2.put("iss", "bos");
        String strEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(map, map2, "", str2);
        return strEszJ2B0a != null ? strEszJ2B0a : "";
    }

    public final void osx7Pl0E(Map defaultParams, Context context) {
        Intrinsics.checkNotNullParameter(defaultParams, "defaultParams");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strANB31q = Lx1jI.aNB31q(context);
            Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
            defaultParams.put(SFMiYa.COUNTLY_KEY_APP_VERSION, strANB31q);
            int iWzitIAJ8 = Lx1jI.wzitIAJ8();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iWzitIAJ8);
            defaultParams.put("os", sb2.toString());
            String strJQ1un5PA = Lx1jI.jQ1un5PA(context);
            if (strJQ1un5PA == null) {
                strJQ1un5PA = "";
            }
            defaultParams.put("registered_mobile_number", strJQ1un5PA);
        } catch (JSONException e10) {
            e10.getMessage();
        }
    }
}
