package net.one97.paytm.phoenix.util;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.gson.Gson;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BankOTPPageRedirection;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public final String eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public static final AAnYcst aXYSYCVY = new AAnYcst();

            public AAnYcst() {
                super("{\"errorMessage\":\"Something went wrong. Please try again.\", \"STATUS\":\"EMPTY_RESPONSE\", \"RESPCODE\":\"227\"}", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends MY3jR {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(String responseStr) {
                super(responseStr, null);
                Intrinsics.checkNotNullParameter(responseStr, "responseStr");
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.util.U080F$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1853MY3jR extends MY3jR {
            public static final C1853MY3jR aXYSYCVY = new C1853MY3jR();

            public C1853MY3jR() {
                super("{\"errorMessage\":\"Looks like you have abandoned the payment. Please try again\", \"STATUS\":\"BACK_PRESSED\", \"RESPCODE\":\"227\"}", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends MY3jR {
            public static final N1vNRFSd aXYSYCVY = new N1vNRFSd();

            public N1vNRFSd() {
                super("{\"errorMessage\":\"Something went wrong. Please try again.\", \"STATUS\":\"UNKNOWN_ERROR\", \"RESPCODE\":\"227\"}", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Exception e10) {
                super(String.valueOf(e10), null);
                Intrinsics.checkNotNullParameter(e10, "e");
            }
        }

        public /* synthetic */ MY3jR(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public final JSONObject aXYSYCVY() {
            try {
                return this instanceof RFQ3AA8 ? eszJ2B0a(this.eszJ2B0a) : new JSONObject(this.eszJ2B0a);
            } catch (Exception e10) {
                return eszJ2B0a(e10.toString());
            }
        }

        public final JSONObject eszJ2B0a(String str) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorMessage", "An exception occurred. exception: " + str);
            jSONObject.put("STATUS", "EXCEPTION_OCCURRED");
            jSONObject.put(SDKConstants.GA_RESPCODE, "227");
            jSONObject.put("exception", str);
            return jSONObject;
        }

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }
    }

    public static final JSONObject aXYSYCVY(Intent intent) {
        String string;
        if (intent == null) {
            return MY3jR.N1vNRFSd.aXYSYCVY.aXYSYCVY();
        }
        try {
            if (intent.getBooleanExtra(SDKConstants.BACKPRESS_CANCEL, false)) {
                return MY3jR.C1853MY3jR.aXYSYCVY.aXYSYCVY();
            }
            Bundle bundle = (Bundle) intent.getParcelableExtra(SDKConstants.TRANSACTION_INFO_DATA);
            if (bundle != null && (string = bundle.getString(SDKConstants.RESPONSE)) != null && string.length() != 0) {
                return new MY3jR.LNd998w(string).aXYSYCVY();
            }
            return MY3jR.AAnYcst.aXYSYCVY.aXYSYCVY();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return new MY3jR.RFQ3AA8(e10).aXYSYCVY();
        }
    }

    public static final boolean eLbhX59K(Oi.MY3jR uiProvider, Ni.MY3jR activityRequestResultHandler, Bundle bundle) {
        Intent intentELbhX59K;
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (uiProvider.ca3iT() == null) {
            return false;
        }
        String string = bundle.getString("payMode", "");
        String string2 = bundle.getString("vertical", "");
        Intrinsics.checkNotNull(string);
        if (string.length() != 0) {
            Intrinsics.checkNotNull(string2);
            if (string2.length() != 0) {
                try {
                    String string3 = bundle.getString(SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, null);
                    if (string3 == null || string3.length() == 0) {
                        throw new NullPointerException("processTransactionInfo is empty/null");
                    }
                    ProcessTransactionInfo processTransactionInfo = (ProcessTransactionInfo) new Gson().fromJson(string3, ProcessTransactionInfo.class);
                    Objects.requireNonNull(processTransactionInfo);
                    String strEszJ2B0a = eszJ2B0a.eszJ2B0a(string2);
                    Intrinsics.checkNotNull(processTransactionInfo);
                    BankOTPPageRedirection bankOTPPageRedirection = new BankOTPPageRedirection(string, strEszJ2B0a, processTransactionInfo);
                    Context contextCa3iT = uiProvider.ca3iT();
                    if (contextCa3iT == null || (intentELbhX59K = net.one97.paytm.deeplink.BgOcqi.eLbhX59K(contextCa3iT, bankOTPPageRedirection)) == null) {
                        return false;
                    }
                    activityRequestResultHandler.yxejkub(intentELbhX59K, 11, "paytmNavigateTo");
                    return true;
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                    return false;
                }
            }
        }
        return false;
    }

    public final String eszJ2B0a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "cch")) {
            return BankOTPPageRedirection.CCH;
        }
        return Intrinsics.areEqual(lowerCase, Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME) ? BankOTPPageRedirection.RU : BankOTPPageRedirection.Other;
    }
}
