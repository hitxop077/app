package net.one97.paytm.deeplink;

import android.content.Context;
import android.net.Uri;
import com.aa.perfiossdk.PerfiosSDK;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONObject;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VaiTyLF {
    public static net.one97.paytm.phoenix.bridgeHandlers.MY3jR aXYSYCVY;
    public static Ui.RFQ3AA8 eLbhX59K;
    public static final VaiTyLF eszJ2B0a = new VaiTyLF();
    public static final int zDWsfFRp = 8;

    public static /* synthetic */ void oZ7qYn(VaiTyLF vaiTyLF, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        vaiTyLF.dUI84(str, str2, str3, str4, str5);
    }

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals(deepLinkData.getUrlType(), "anumati", true);
    }

    public final void dUI84(String str, String str2, String str3, String str4, String str5) {
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("AA_Service", "Phoenix_Anumati", null);
        w7Cnq5.yxejkub(str2);
        w7Cnq5.aXYSYCVY("Event logged");
        if (str != null) {
            w7Cnq5.zDWsfFRp(str);
        }
        if (str5 == null) {
            str5 = String.valueOf(System.currentTimeMillis());
        }
        w7Cnq5.osx7Pl0E(str5);
        if (str4 != null) {
            w7Cnq5.dUI84(str4);
        }
        if (str3 != null) {
            w7Cnq5.oZ7qYn(str3);
        }
        net.one97.paytm.phoenix.analytics.JQAVH.eszJ2B0a.dUI84(w7Cnq5);
    }

    public final String eLbhX59K(String str) {
        return URLDecoder.decode(str, "UTF-8");
    }

    public final void eszJ2B0a(String str, Context context) {
        if (eLbhX59K == null) {
            eLbhX59K = new Ui.RFQ3AA8();
        }
        PerfiosSDK.getInstance(context, eLbhX59K, PerfiosSDK.Environment.QA).analyzeData(PaytmPhoenixCommonUtil.eszJ2B0a.dUI84(str));
    }

    public final void osx7Pl0E(String str, Context context, net.one97.paytm.phoenix.bridgeHandlers.MY3jR bridgeCallBack) {
        Intrinsics.checkNotNullParameter(bridgeCallBack, "bridgeCallBack");
        aXYSYCVY = bridgeCallBack;
        HashMap<String, Object> mapDUI84 = PaytmPhoenixCommonUtil.eszJ2B0a.dUI84(str);
        if (eLbhX59K == null) {
            eLbhX59K = new Ui.RFQ3AA8();
        }
        PerfiosSDK.getInstance(context, eLbhX59K, PerfiosSDK.Environment.QA).registerConsent(mapDUI84);
    }

    public final void rjljd6i(String str, String str2, String str3) {
        net.one97.paytm.phoenix.bridgeHandlers.MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.onError(str, str2, str3);
        }
    }

    public final PerfiosSDK.Environment zDWsfFRp(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 2576) {
                if (iHashCode != 83784) {
                    if (iHashCode == 2464599 && str.equals("PROD")) {
                        return PerfiosSDK.Environment.PROD;
                    }
                } else if (str.equals("UAT")) {
                    return PerfiosSDK.Environment.UAT;
                }
            } else if (str.equals("QA")) {
                return PerfiosSDK.Environment.QA;
            }
        }
        return PerfiosSDK.Environment.QA;
    }

    public final void zPJpxWz(String str, PerfiosSDK.RequestType requestType, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put("status", str2);
            net.one97.paytm.phoenix.bridgeHandlers.MY3jR mY3jR = aXYSYCVY;
            if (mY3jR != null) {
                mY3jR.eLbhX59K(jSONObject, str, requestType);
            }
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.phoenix.bridgeHandlers.MY3jR mY3jR2 = aXYSYCVY;
            if (mY3jR2 != null) {
                mY3jR2.onError(str, "error parsing status", e10.getMessage());
            }
        }
    }

    public final JmXmcSi ivfTYNl(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        try {
            Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
            String queryParameter = uri.getQueryParameter("txnId");
            Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.String");
            String queryParameter2 = uri.getQueryParameter("env");
            Intrinsics.checkNotNull(queryParameter2, "null cannot be cast to non-null type kotlin.String");
            String queryParameter3 = uri.getQueryParameter("callbackUrl");
            Intrinsics.checkNotNull(queryParameter3, "null cannot be cast to non-null type kotlin.String");
            String strELbhX59K = eLbhX59K(queryParameter3);
            String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(context);
            HashMap<String, Object> map = new HashMap<>();
            map.put("client_txn_id", queryParameter);
            map.put(pJAFbdR.VJHsyogjnqxeKbp, strJQ1un5PA);
            Intrinsics.checkNotNull(strELbhX59K, "null cannot be cast to non-null type kotlin.String");
            map.put("deep_link_url", strELbhX59K);
            map.toString();
            Ui.RFQ3AA8 rfq3aa8 = new Ui.RFQ3AA8();
            eLbhX59K = rfq3aa8;
            PerfiosSDK.getInstance(context, rfq3aa8, zDWsfFRp(queryParameter2)).initiateAA(map);
            oZ7qYn(this, queryParameter, "AA_Journey_Initiated", null, null, null, 28, null);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        } catch (Throwable th2) {
            th2.getMessage();
            return new JmXmcSi.MY3jR("PerfIos handleDeepLink exception: " + th2.getMessage());
        }
    }
}
