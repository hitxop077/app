package Xk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final boolean aXYSYCVY(TransactionStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == TransactionStatus.FAILURE) {
            return false;
        }
        JSONObject jSONObjectELbhX59K = eLbhX59K(new Regex("\\s+").replace(Wk.MY3jR.eszJ2B0a.yiLiUsMh(), " "));
        String strEszJ2B0a = eszJ2B0a(status);
        JSONArray jSONArrayOptJSONArray = jSONObjectELbhX59K.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && StringsKt.equals(jSONObjectOptJSONObject.optString("status"), strEszJ2B0a, true)) {
                return jSONObjectOptJSONObject.optBoolean("value", false);
            }
        }
        return false;
    }

    public final JSONObject eLbhX59K(String str) {
        try {
            if (StringsKt.isBlank(str)) {
                str = "{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": true},{\"status\": \"Pending\",\"value\": true},{\"status\": \"Deemed\",\"value\": true},{\"status\": \"Processing\",\"value\": false}]}";
            }
            return new JSONObject(str);
        } catch (Exception unused) {
            return new JSONObject("{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": true},{\"status\": \"Pending\",\"value\": true},{\"status\": \"Deemed\",\"value\": true},{\"status\": \"Processing\",\"value\": false}]}");
        }
    }

    public final String eszJ2B0a(TransactionStatus transactionStatus) {
        int i10 = MY3jR.eszJ2B0a[transactionStatus.ordinal()];
        if (i10 == 1) {
            return "Success";
        }
        if (i10 == 2) {
            return "Failure";
        }
        if (i10 != 3) {
            return i10 != 4 ? PostPaymentConstants.RIVE_STATE_MACHINE : "Deemed";
        }
        return "Pending";
    }
}
