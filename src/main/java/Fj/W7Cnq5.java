package Fj;

import Ej.CheckBalanceResponse;
import Ej.CheckBalanceResponseDetails;
import Ej.PollConfig;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.RNKsLmd;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public Handler aXYSYCVY;
    public long dUI84;
    public int eLbhX59K;
    public final Context eszJ2B0a;
    public long ivfTYNl;
    public long osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ UpiSinglePspBankAccount eLbhX59K;
        public final /* synthetic */ JQAVH ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public AAnYcst(String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, JQAVH jqavh) {
            this.aXYSYCVY = str;
            this.eLbhX59K = upiSinglePspBankAccount;
            this.zDWsfFRp = str2;
            this.ivfTYNl = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void aXYSYCVY(SFMiYa sFMiYa, RNKsLmd.MY3jR mY3jR) {
            Integer numEszJ2B0a;
            if (sFMiYa instanceof CheckBalanceResponse) {
                W7Cnq5.this.eLbhX59K = (mY3jR == null || (numEszJ2B0a = mY3jR.eszJ2B0a()) == null) ? 0 : numEszJ2B0a.intValue();
                CheckBalanceResponse checkBalanceResponse = (CheckBalanceResponse) sFMiYa;
                W7Cnq5.this.mK94T(Bj.MY3jR.eszJ2B0a.aXYSYCVY(), this.aXYSYCVY, this.eLbhX59K, checkBalanceResponse.getRespCode(), checkBalanceResponse.getRespMessage(), "Success", this.zDWsfFRp);
                this.ivfTYNl.eszJ2B0a(checkBalanceResponse.getRespDetails());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, RNKsLmd.MY3jR mY3jR) {
            Integer numEszJ2B0a;
            W7Cnq5.this.eLbhX59K = (mY3jR == null || (numEszJ2B0a = mY3jR.eszJ2B0a()) == null) ? 0 : numEszJ2B0a.intValue();
            W7Cnq5.this.oyaOvpOs(n1vNRFSd, mY3jR, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new W7Cnq5(context, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void eImdmIyv(W7Cnq5 w7Cnq5, JQAVH jqavh, CheckBalanceResponse checkBalanceResponse, String str, String str2, UpiSinglePspBankAccount upiSinglePspBankAccount, String str3) {
        int i10 = w7Cnq5.eLbhX59K;
        w7Cnq5.eLbhX59K = i10 - 1;
        if (i10 > 0) {
            w7Cnq5.eTQUrp(jqavh, checkBalanceResponse.getRequestId(), str, str2, upiSinglePspBankAccount, str3);
        } else {
            w7Cnq5.mK94T(Bj.MY3jR.eszJ2B0a.eszJ2B0a(), str2, upiSinglePspBankAccount, "NA", "Polling Exceeded Retry Count initially", "Failure", str3);
            jqavh.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        }
    }

    public static final void nyeBEo(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, String str2, String str3, UpiSinglePspBankAccount upiSinglePspBankAccount, String str4, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CheckBalanceResponse) {
            w7Cnq5.n84TFkA9((CheckBalanceResponse) iJRPaytmDataModel, jqavh, str, str2, str3, upiSinglePspBankAccount, str4);
        }
    }

    public static final void q1ORKN(W7Cnq5 w7Cnq5, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, JQAVH jqavh, String str3, VolleyError volleyError) {
        String message;
        NetworkResponse networkResponse;
        if (UpiGTMLoader.pv6OM().pe41HzYS()) {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            if (rNKsLmd.qLLw0g(volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError : null)) {
                w7Cnq5.bsO5Vo(rNKsLmd.dUI84(), str, upiSinglePspBankAccount, str2, jqavh, str3);
                return;
            }
        }
        String strEszJ2B0a = Bj.MY3jR.eszJ2B0a.eszJ2B0a();
        String strValueOf = String.valueOf((volleyError == null || (networkResponse = volleyError.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode));
        if (volleyError == null || (message = volleyError.getMessage()) == null) {
            message = "";
        }
        w7Cnq5.mK94T(strEszJ2B0a, str, upiSinglePspBankAccount, strValueOf, message, "Failure", str2);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        if ((volleyError != null ? volleyError.networkResponse : null) == null || !Gyx10a.ydGaB1bU(String.valueOf(volleyError.networkResponse.statusCode))) {
            jqavh.onError(n1vNRFSd);
        } else {
            n1vNRFSd.setmErrorCode("401");
            jqavh.onError(n1vNRFSd);
        }
    }

    public static final void qLLw0g(W7Cnq5 w7Cnq5, JQAVH jqavh, UpiSinglePspBankAccount upiSinglePspBankAccount, String str, String str2, IJRPaytmDataModel iJRPaytmDataModel) {
        w7Cnq5.rtsRj(iJRPaytmDataModel, jqavh, upiSinglePspBankAccount, str, str2);
    }

    public static final void uYRSwDm(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, String str2, String str3, UpiSinglePspBankAccount upiSinglePspBankAccount, String str4) {
        w7Cnq5.eTQUrp(jqavh, str, str2, str3, upiSinglePspBankAccount, str4);
    }

    public static final void wtGiK9b(W7Cnq5 w7Cnq5, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, JQAVH jqavh, VolleyError volleyError) {
        String message;
        NetworkResponse networkResponse;
        String strAXYSYCVY = Bj.MY3jR.eszJ2B0a.aXYSYCVY();
        String strValueOf = String.valueOf((volleyError == null || (networkResponse = volleyError.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode));
        if (volleyError == null || (message = volleyError.getMessage()) == null) {
            message = "";
        }
        w7Cnq5.mK94T(strAXYSYCVY, str, upiSinglePspBankAccount, strValueOf, message, "Failure", str2);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        if ((volleyError != null ? volleyError.networkResponse : null) == null || !Gyx10a.ydGaB1bU(String.valueOf(volleyError.networkResponse.statusCode))) {
            jqavh.onError(n1vNRFSd);
        } else {
            n1vNRFSd.setmErrorCode("401");
            jqavh.onError(n1vNRFSd);
        }
    }

    public final void bsO5Vo(List list, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, JQAVH jqavh, String str3) {
        String pspName;
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        AAnYcst aAnYcst = new AAnYcst(str, upiSinglePspBankAccount, str2, jqavh);
        Context context = this.eszJ2B0a;
        String strMTWLV = mTWLV(str3);
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        HashMap mapYxejkub = yxejkub(pspName);
        Map mapELbhX59K = net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        rNKsLmd.zPJpxWz(list, aAnYcst, str, context, strMTWLV, mapYxejkub, (HashMap) mapELbhX59K, null, new CheckBalanceResponse(null, null, 3, null));
    }

    public final void c1pvtY(final CheckBalanceResponse response, final JQAVH callback, final String psp, final String str, final UpiSinglePspBankAccount upiSinglePspBankAccount, final String str2) {
        PollConfig pollConfig;
        PollConfig pollConfig2;
        PollConfig pollConfig3;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(psp, "psp");
        if (!StringsKt.equals(response.getStatus(), "PENDING", true) || !Intrinsics.areEqual(response.getRespCode(), "106")) {
            if (StringsKt.equals(response.getStatus(), "SUCCESS", true) && Intrinsics.areEqual(response.getRespCode(), "0")) {
                mK94T(Bj.MY3jR.eszJ2B0a.eszJ2B0a(), str, upiSinglePspBankAccount, response.getRespCode(), response.getRespMessage(), "Success", str2);
                callback.eszJ2B0a(response);
                return;
            }
            mK94T(Bj.MY3jR.eszJ2B0a.eszJ2B0a(), str, upiSinglePspBankAccount, response.getRespCode(), response.getRespMessage(), "Failure", str2);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(response.getRespCode());
            n1vNRFSd.setAlertMessage(response.getRespMessage());
            callback.onError(n1vNRFSd);
            return;
        }
        CheckBalanceResponseDetails respDetails = response.getRespDetails();
        long initialDelayMilliSec = 0;
        this.ivfTYNl = (respDetails == null || (pollConfig3 = respDetails.getPollConfig()) == null) ? 0L : pollConfig3.getPollingTimeMilliSec();
        CheckBalanceResponseDetails respDetails2 = response.getRespDetails();
        int maxRetriesInt = (respDetails2 == null || (pollConfig2 = respDetails2.getPollConfig()) == null) ? 0 : pollConfig2.getMaxRetriesInt();
        this.eLbhX59K = maxRetriesInt;
        this.zDWsfFRp = maxRetriesInt;
        Handler handler = this.aXYSYCVY;
        if (handler != null) {
            Runnable runnable = new Runnable() { // from class: Fj.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.eImdmIyv(this.njNibPNp, callback, response, psp, str, upiSinglePspBankAccount, str2);
                }
            };
            CheckBalanceResponseDetails respDetails3 = response.getRespDetails();
            if (respDetails3 != null && (pollConfig = respDetails3.getPollConfig()) != null) {
                initialDelayMilliSec = pollConfig.getInitialDelayMilliSec();
            }
            handler.postDelayed(runnable, initialDelayMilliSec);
        }
    }

    public final void eTQUrp(final JQAVH jqavh, final String str, final String str2, final String str3, final UpiSinglePspBankAccount upiSinglePspBankAccount, final String str4) {
        String pspName;
        String accountType;
        String ifsc;
        UpiBankPspDetail pspLinkedAccount;
        if (Gyx10a.sVizei(this.eszJ2B0a)) {
            String strMTWLV = mTWLV(str);
            HashMap mapYxejkub = yxejkub(str2);
            Map mapELbhX59K = net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a);
            Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
            HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.GET, strMTWLV, new CheckBalanceResponse(null, null, 3, null), (HashMap) mapELbhX59K, mapYxejkub, null, new Response.Listener() { // from class: Fj.LNd998w
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    W7Cnq5.nyeBEo(this.njNibPNp, jqavh, str, str2, str3, upiSinglePspBankAccount, str4, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Fj.N1vNRFSd
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    W7Cnq5.wtGiK9b(this.njNibPNp, str3, upiSinglePspBankAccount, str4, jqavh, volleyError);
                }
            }, ""), null, null, 0, 0, false, false, null, null, 1020, null);
            return;
        }
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        String str5 = "";
        map.put("screenName", str4 == null ? "" : str4);
        map.put("event_category", "upi_check_balance");
        map.put("event_action", Bj.MY3jR.eszJ2B0a.aXYSYCVY());
        if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        map.put("event_label", pspName);
        if (upiSinglePspBankAccount == null || (accountType = upiSinglePspBankAccount.getAccountType()) == null) {
            accountType = "";
        }
        map.put("event_label2", accountType);
        if (upiSinglePspBankAccount != null && (ifsc = upiSinglePspBankAccount.getIfsc()) != null) {
            str5 = ifsc;
        }
        map.put("event_label3", str5);
        map.put("event_label4", "Failure");
        map.put("event_label5", "NA");
        map.put("event_label6", "Network not available");
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, rJCQt16());
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, jAM6dcNA());
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.eszJ2B0a, map);
        jqavh.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
    }

    public final String jAM6dcNA() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.dUI84 = jCurrentTimeMillis;
        return String.valueOf(jCurrentTimeMillis - this.osx7Pl0E);
    }

    public final void mK94T(String str, String str2, UpiSinglePspBankAccount upiSinglePspBankAccount, String str3, String str4, String str5, String str6) {
        String pspName;
        String accountType;
        String ifsc;
        UpiBankPspDetail pspLinkedAccount;
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        String str7 = "";
        if (str6 == null) {
            str6 = "";
        }
        map.put("screenName", str6);
        map.put("event_category", "upi_check_balance");
        if (str == null) {
            str = "";
        }
        map.put("event_action", str);
        if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        map.put("event_label", pspName);
        if (upiSinglePspBankAccount == null || (accountType = upiSinglePspBankAccount.getAccountType()) == null) {
            accountType = "";
        }
        map.put("event_label2", accountType);
        if (upiSinglePspBankAccount != null && (ifsc = upiSinglePspBankAccount.getIfsc()) != null) {
            str7 = ifsc;
        }
        map.put("event_label3", str7);
        map.put("event_label4", str5);
        if (str3.length() > 0) {
            map.put("event_label5", str3);
        }
        if (str4.length() > 0) {
            map.put("event_label6", str4);
        }
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, rJCQt16());
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, jAM6dcNA());
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.eszJ2B0a, map);
    }

    public final String mTWLV(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Bj.MY3jR.eszJ2B0a.aXYSYCVY());
        sb2.append("?requestId=" + str);
        return sb2.toString();
    }

    public final void n84TFkA9(CheckBalanceResponse checkBalanceResponse, JQAVH jqavh, String str, String str2, String str3, UpiSinglePspBankAccount upiSinglePspBankAccount, String str4) {
        if (StringsKt.equals(checkBalanceResponse.getStatus(), "SUCCESS", true) && checkBalanceResponse.getRespDetails() != null) {
            mK94T(Bj.MY3jR.eszJ2B0a.aXYSYCVY(), str3, upiSinglePspBankAccount, checkBalanceResponse.getRespCode(), checkBalanceResponse.getRespMessage(), "Success", str4);
            jqavh.eszJ2B0a(checkBalanceResponse.getRespDetails());
        } else {
            if (StringsKt.equals(checkBalanceResponse.getStatus(), "PENDING", true) && Intrinsics.areEqual(checkBalanceResponse.getRespCode(), "106")) {
                uTIfLNK0(str, jqavh, str2, str3, upiSinglePspBankAccount, str4);
                return;
            }
            mK94T(Bj.MY3jR.eszJ2B0a.aXYSYCVY(), str3, upiSinglePspBankAccount, checkBalanceResponse.getRespCode(), checkBalanceResponse.getRespMessage(), "Failure", str4);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(checkBalanceResponse.getRespCode());
            n1vNRFSd.setAlertMessage(checkBalanceResponse.getRespMessage());
            jqavh.onError(n1vNRFSd);
        }
    }

    public final void oyaOvpOs(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, RNKsLmd.MY3jR mY3jR, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, JQAVH jqavh) {
        String str3;
        String alertMessage;
        String alertMessage2;
        String str4;
        String str5 = "";
        mK94T(Bj.MY3jR.eszJ2B0a.eszJ2B0a(), str, upiSinglePspBankAccount, (n1vNRFSd == null || (str4 = n1vNRFSd.getmErrorCode()) == null) ? "" : str4, (n1vNRFSd == null || (alertMessage2 = n1vNRFSd.getAlertMessage()) == null) ? "" : alertMessage2, "Failure", str2);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        if (n1vNRFSd == null || (str3 = n1vNRFSd.getmErrorCode()) == null) {
            str3 = "";
        }
        n1vNRFSd2.setmErrorCode(str3);
        if (n1vNRFSd != null && (alertMessage = n1vNRFSd.getAlertMessage()) != null) {
            str5 = alertMessage;
        }
        n1vNRFSd2.setAlertMessage(str5);
        jqavh.onError(n1vNRFSd2);
    }

    public final String rJCQt16() {
        return String.valueOf(Math.abs(this.zDWsfFRp - this.eLbhX59K));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if ((r4 != null ? r4.getPollConfig() : null) != null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void rtsRj(com.paytm.network.model.IJRPaytmDataModel r11, net.one97.paytm.pluginupi.common.repository.JQAVH r12, Mj.UpiSinglePspBankAccount r13, java.lang.String r14, java.lang.String r15) {
        /*
            r10 = this;
            java.lang.String r1 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            java.lang.String r1 = "bankDetails"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            boolean r1 = r11 instanceof Ej.CheckBalanceResponse
            if (r1 == 0) goto L98
            net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader r1 = net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.pv6OM()
            boolean r1 = r1.pe41HzYS()
            java.lang.String r3 = ""
            if (r1 != 0) goto L3a
            r1 = r11
            Ej.MY3jR r1 = (Ej.CheckBalanceResponse) r1
            Mj.RFQ3AA8 r0 = r13.getPspLinkedAccount()
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getPspName()
            if (r0 != 0) goto L2a
            goto L31
        L2a:
            r3 = r0
            r2 = r12
            r5 = r13
            r4 = r14
            r6 = r15
            r0 = r10
            goto L36
        L31:
            r0 = r10
            r2 = r12
            r5 = r13
            r4 = r14
            r6 = r15
        L36:
            r0.c1pvtY(r1, r2, r3, r4, r5, r6)
            return
        L3a:
            r1 = r11
            Ej.MY3jR r1 = (Ej.CheckBalanceResponse) r1
            Ej.AAnYcst r0 = r1.getRespDetails()
            r2 = 0
            if (r0 == 0) goto L49
            java.util.List r0 = r0.getPollIntervalList()
            goto L4a
        L49:
            r0 = r2
        L4a:
            java.lang.String r4 = r1.getStatus()
            java.lang.String r5 = "FAILURE"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L7b
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L6a
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L62
            goto L6a
        L62:
            r5 = r12
            r3 = r13
            r2 = r14
            r4 = r15
            r6 = r1
            r1 = r0
            r0 = r10
            goto L77
        L6a:
            Ej.AAnYcst r4 = r1.getRespDetails()
            if (r4 == 0) goto L74
            Ej.RFQ3AA8 r2 = r4.getPollConfig()
        L74:
            if (r2 == 0) goto L62
            goto L7b
        L77:
            r0.sMxPLer(r1, r2, r3, r4, r5, r6)
            return
        L7b:
            Mj.RFQ3AA8 r0 = r13.getPspLinkedAccount()
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getPspName()
            if (r0 != 0) goto L88
            goto L8f
        L88:
            r3 = r0
            r2 = r12
            r5 = r13
            r4 = r14
            r6 = r15
            r0 = r10
            goto L94
        L8f:
            r0 = r10
            r2 = r12
            r5 = r13
            r4 = r14
            r6 = r15
        L94:
            r0.c1pvtY(r1, r2, r3, r4, r5, r6)
            return
        L98:
            Bj.MY3jR r1 = Bj.MY3jR.eszJ2B0a
            java.lang.String r3 = r1.eszJ2B0a()
            java.lang.String r7 = "NA"
            java.lang.String r8 = "Failure"
            java.lang.String r6 = "NA"
            r2 = r10
            r5 = r13
            r4 = r14
            r9 = r15
            r2.mK94T(r3, r4, r5, r6, r7, r8, r9)
            net.one97.paytm.pluginupi.common.network.N1vNRFSd r1 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd
            r1.<init>()
            r12.onError(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Fj.W7Cnq5.rtsRj(com.paytm.network.model.IJRPaytmDataModel, net.one97.paytm.pluginupi.common.repository.JQAVH, Mj.AXWzg4r, java.lang.String, java.lang.String):void");
    }

    public final void sMxPLer(List list, String str, UpiSinglePspBankAccount bankDetails, String str2, JQAVH callback, CheckBalanceResponse response) {
        Intrinsics.checkNotNullParameter(bankDetails, "bankDetails");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(response, "response");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = RNKsLmd.eszJ2B0a.dUI84();
        }
        bsO5Vo(list, str, bankDetails, str2, callback, response.getRequestId());
    }

    public final void uTIfLNK0(final String str, final JQAVH jqavh, final String str2, final String str3, final UpiSinglePspBankAccount upiSinglePspBankAccount, final String str4) {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 - 1;
        if (i10 <= 0) {
            mK94T(Bj.MY3jR.eszJ2B0a.aXYSYCVY(), str3, upiSinglePspBankAccount, "NA", "Polling Exceeded Retry Count", "Failure", str4);
            jqavh.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        } else {
            Handler handler = this.aXYSYCVY;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: Fj.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.uYRSwDm(this.njNibPNp, jqavh, str, str2, str3, upiSinglePspBankAccount, str4);
                    }
                }, this.ivfTYNl);
            }
        }
    }

    public final HashMap yxejkub(String str) {
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map = (HashMap) mapOZ7qYn;
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map, str);
        return map;
    }

    public final void zPJpxWz(final String txnId, Ej.N1vNRFSd upiPluginUserMpinDetails, final UpiSinglePspBankAccount bankDetails, final JQAVH callback, final String str, final String str2) {
        String pspName;
        String pspName2;
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(upiPluginUserMpinDetails, "upiPluginUserMpinDetails");
        Intrinsics.checkNotNullParameter(bankDetails, "bankDetails");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            mK94T(Bj.MY3jR.eszJ2B0a.eszJ2B0a(), str, bankDetails, "NA", "Network not available", "Failure", str2);
            callback.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return;
        }
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        String str3 = "";
        map.put("screenName", str2 == null ? "" : str2);
        map.put("event_category", "upi_check_balance");
        Bj.MY3jR mY3jR = Bj.MY3jR.eszJ2B0a;
        map.put("event_action", mY3jR.eszJ2B0a());
        UpiBankPspDetail pspLinkedAccount = bankDetails.getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        map.put("event_label", pspName);
        String accountType = bankDetails.getAccountType();
        if (accountType == null) {
            accountType = "";
        }
        map.put("event_label2", accountType);
        String ifsc = bankDetails.getIfsc();
        if (ifsc == null) {
            ifsc = "";
        }
        map.put("event_label3", ifsc);
        map.put("event_label4", "Called");
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.eszJ2B0a, map);
        this.osx7Pl0E = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mY3jR.eszJ2B0a());
        sb2.append("?requestId=" + txnId);
        sb2.append("&timestamp=" + System.currentTimeMillis());
        sb2.append("&fetchNewPollConfig=" + UpiGTMLoader.pv6OM().pe41HzYS());
        String string = sb2.toString();
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map2 = (HashMap) mapOZ7qYn;
        UpiBankPspDetail pspLinkedAccount2 = bankDetails.getPspLinkedAccount();
        if (pspLinkedAccount2 != null && (pspName2 = pspLinkedAccount2.getPspName()) != null) {
            str3 = pspName2;
        }
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map2, str3);
        String strELbhX59K = mY3jR.eLbhX59K(this.eszJ2B0a, bankDetails, upiPluginUserMpinDetails);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CheckBalanceResponse checkBalanceResponse = new CheckBalanceResponse(null, null, 3, null);
        Map mapELbhX59K = net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, string, checkBalanceResponse, (HashMap) mapELbhX59K, map2, strELbhX59K, new Response.Listener() { // from class: Fj.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.qLLw0g(this.njNibPNp, callback, bankDetails, str, str2, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Fj.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.q1ORKN(this.njNibPNp, str, bankDetails, str2, callback, txnId, volleyError);
            }
        }, str), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = new Handler(Looper.getMainLooper());
    }
}
