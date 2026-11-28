package com.paytmbank.kych5.providers;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/paytmbank/kych5/providers/KycActivityResultHelper;", "", "<init>", "()V", "isHandledByBank", "context", "Landroid/content/Context;", "i", "", "i1", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycActivityResultHelper {
    public static final KycActivityResultHelper INSTANCE = new KycActivityResultHelper();

    private KycActivityResultHelper() {
    }

    public final Object isHandledByBank(Context context, int i10, int i11, Intent intent) throws JSONException {
        boolean booleanExtra;
        String stringExtra;
        String stringExtra2;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (i10 == 7130) {
            JSONObject jSONObject = new JSONObject();
            if (i11 == -1) {
                booleanExtra = intent != null ? intent.getBooleanExtra("isSelfiUploaded", false) : false;
                if (intent != null && (stringExtra = intent.getStringExtra("dmsID")) != null) {
                    str = stringExtra;
                }
                jSONObject.put("isSelfiUploaded", booleanExtra);
                jSONObject.put("dmsID", str);
            }
            return jSONObject.toString();
        }
        if (i10 != 7132) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (i11 == -1) {
            if (intent != null ? intent.getBooleanExtra("bottomViewClicked", false) : false) {
                jSONObject2.put("bottomViewClicked", true);
            } else {
                booleanExtra = intent != null ? intent.getBooleanExtra("isSelfiUploaded", false) : false;
                if (intent != null && (stringExtra2 = intent.getStringExtra("dmsID")) != null) {
                    str = stringExtra2;
                }
                jSONObject2.put("isSelfiUploaded", booleanExtra);
                jSONObject2.put("dmsID", str);
            }
        }
        return jSONObject2.toString();
    }
}
