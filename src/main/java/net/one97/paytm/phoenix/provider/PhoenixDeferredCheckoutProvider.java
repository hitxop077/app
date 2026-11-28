package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001`\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J2\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0003H&¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixDeferredCheckoutProvider;", "", "deferredCheckoutVerifyStep", "", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "activity", "Landroid/content/Context;", "additionalParamsMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "deferredCheckoutUpdateConvenienceFee", ScanNPayPaymentsConstants.BODY, "Lorg/json/JSONObject;", "deferredCheckoutCheckoutStep", "deferredCheckoutCheckoutError", "title", "message", "code", "", "context", "isShouldClosePG", "", "resetStep", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixDeferredCheckoutProvider {
    void deferredCheckoutCheckoutError(String title, String message, int code, Context context, boolean isShouldClosePG);

    void deferredCheckoutCheckoutStep(JSONObject intent, Context activity);

    void deferredCheckoutUpdateConvenienceFee(JSONObject body);

    void deferredCheckoutVerifyStep(Intent intent, Context activity, HashMap<String, Object> additionalParamsMap);

    void resetStep();
}
