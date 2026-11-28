package com.paytmbank.payments.h5.providers;

import android.content.Context;
import android.content.Intent;
import com.paytmbank.paymentsBank.W7Cnq5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/paytmbank/payments/h5/providers/BankActivityResultHelper;", "", "<init>", "()V", "isHandledByBank", "context", "Landroid/content/Context;", "i", "", "i1", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankActivityResultHelper {
    public static final BankActivityResultHelper INSTANCE = new BankActivityResultHelper();

    private BankActivityResultHelper() {
    }

    public final Object isHandledByBank(Context context, int i10, int i11, Intent intent) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 == 6143) {
            JSONObject jSONObject = new JSONObject();
            if (i11 == -1) {
                jSONObject.put("success", true);
                JSONObject jSONObject2 = new JSONObject();
                if (intent != null) {
                    jSONObject2.put("bankAccessToken", intent.getStringExtra("passcode"));
                }
                jSONObject.put("data", jSONObject2);
            }
            return jSONObject;
        }
        switch (i10) {
            case 6130:
                return intent != null ? intent.getStringExtra("passcode") : "";
            case 6131:
                return intent != null ? Boolean.valueOf(intent.getBooleanExtra("isPassCodeSet", false)) : Boolean.FALSE;
            case 6132:
                JSONObject jSONObject3 = new JSONObject();
                if (i11 == -1) {
                    boolean booleanExtra = intent != null ? intent.getBooleanExtra("loginStatus", false) : false;
                    if (booleanExtra) {
                        jSONObject3.put("loginStatus", booleanExtra);
                        jSONObject3.put(ScanNPayPaymentsConstants.BANK_SCOPE_TOKEN, W7Cnq5.eszJ2B0a.eszJ2B0a(context));
                        return jSONObject3;
                    }
                    jSONObject3.put("loginStatus", booleanExtra);
                    jSONObject3.put(ScanNPayPaymentsConstants.BANK_SCOPE_TOKEN, "");
                }
                return jSONObject3;
            default:
                return null;
        }
    }
}
