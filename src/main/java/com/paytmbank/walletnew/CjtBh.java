package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CjtBh {
    public static final CjtBh eszJ2B0a = new CjtBh();

    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:4:0x0018, B:14:0x004a, B:9:0x0022, B:11:0x0033, B:13:0x003f), top: B:18:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x003f A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:4:0x0018, B:14:0x004a, B:9:0x0022, B:11:0x0033, B:13:0x003f), top: B:18:0x0018 }] */
    public final PBCommonNetworkCall aXYSYCVY(PBNetworkCommonApiListener callback, String associationId, String str, String str2, String str3, Context context) {
        String checkUserBalanceAssociationURLProd;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(associationId, "associationId");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_USER_ID_ASSOCIATION_ID);
        if (stringfromGTM != null) {
            try {
                if (!URLUtil.isValidUrl(stringfromGTM)) {
                    if (StringsKt.equals(companion.getAddMoneyListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true)) {
                        checkUserBalanceAssociationURLProd = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getCheckUserBalanceAssociationURLStaging();
                    } else {
                        checkUserBalanceAssociationURLProd = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getCheckUserBalanceAssociationURLProd();
                    }
                    stringfromGTM = checkUserBalanceAssociationURLProd;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                new PBNetworkCustomError().setUrl(stringfromGTM);
                return null;
            }
        } else {
            if (StringsKt.equals(companion.getAddMoneyListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true)) {
                checkUserBalanceAssociationURLProd = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getCheckUserBalanceAssociationURLStaging();
            } else {
                checkUserBalanceAssociationURLProd = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getCheckUserBalanceAssociationURLProd();
            }
            stringfromGTM = checkUserBalanceAssociationURLProd;
        }
        stringfromGTM = p497q7.Bv3FS.osx7Pl0E(stringfromGTM, context);
        HashMap map = new HashMap();
        Intrinsics.checkNotNull(str2);
        map.put("reqMsgId", str2);
        map.put("associationId", associationId);
        Intrinsics.checkNotNull(str);
        map.put("clientName", str);
        map.put("Content-Type", "application/json");
        map.put("authorization", p497q7.Lx1jI.m7KrVcu());
        map.put("session_token", p497q7.VVpVRy.zDWsfFRp(context));
        return XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(callback).setRequestHeaders(map).setUrl(stringfromGTM).setModel(new PI2oT3rO()).setScreenName(AddMoneyConstants.BANK_WALLET + CjtBh.class.getSimpleName()).build();
    }

    public final void eLbhX59K(Context context, Qx6rZux1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cJRWalletUtility.forceUpdateBalance(applicationContext, listener);
    }

    public final PBCommonNetworkCall eszJ2B0a(Context context, String str, PBNetworkCommonApiListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(listener).setModel(new PBOrderSummary()).setUrl(p497q7.Lx1jI.ivfTYNl(context, str)).setContext(context).setRequestHeaders(null).build();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final PBCommonNetworkCall ivfTYNl(Context context, String str, PBNetworkCommonApiListener listener) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                    String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_SUBSCRIPTION_STATUS, AddMoneyGTMConstants.BANK_FETCH_SUBSCRIPTION_STATUS_URL);
                    HashMap map = new HashMap();
                    p497q7.VVpVRy.zDWsfFRp(context);
                    String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
                    if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                        strRjljd6i = "";
                    }
                    map.put("ssotoken", strRjljd6i);
                    map.put("Content-Type", "application/json");
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(p497q7.SFMiYa.SUBSCRIPTION_ID, str);
                    jSONObject.put("request", jSONObject2);
                    jSONObject.put("ipAddress", p497q7.Lx1jI.r5PETn(context));
                    jSONObject.put("platformName", "PayTM");
                    jSONObject.put("operationType", "SUBSCRIPTION_STATUS");
                    return XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(listener).setModel(new SubscriptionStatusModel(null, null, null, 7, null)).setUrl(stringfromGTM).setRequestBody(jSONObject.toString()).setContext(context).setRequestHeaders(map).build();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final PBCommonNetworkCall zDWsfFRp(Context context, String str, PBNetworkCommonApiListener listener) {
        String stringfromGTM;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || (stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("orderdetail")) == null) {
                    return null;
                }
                return XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(listener).setModel(new PBOrderSummary()).setUrl(p497q7.Lx1jI.ivfTYNl(context, stringfromGTM + str) + "&actions=1&post_payment=1").setContext(context).setRequestHeaders(null).build();
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
