package Nl;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MY3jR {
    public final boolean eLbhX59K;
    public CJRCommonNetworkCallBuilder eszJ2B0a;
    public final String aXYSYCVY = "catalog-staging.paytm.com";
    public final String zDWsfFRp = "staging-util.paytm.com";

    public final JSONArray aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), U080F.LAUNCH).bsO5Vo("key_added_rule", "", false);
        if (Intrinsics.areEqual(strBsO5Vo, "")) {
            return new JSONArray();
        }
        try {
            return new JSONArray(strBsO5Vo);
        } catch (JSONException unused) {
            return new JSONArray();
        }
    }

    public final String eLbhX59K(String url, Context context) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONArray jSONArrayAXYSYCVY = aXYSYCVY(context);
        if (!StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            str = url;
        } else {
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) "catalog.paytm.com", false, 2, (Object) null)) {
                return StringsKt.replaceFirst(url, "catalog.paytm.com", "catalog-staging.paytm.com", true);
            }
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) "digitalcatalog.paytm.com", false, 2, (Object) null)) {
                return StringsKt.replace$default(url, "digitalcatalog.paytm.com", "digitalcatalog-staging.paytm.com", false, 4, (Object) null);
            }
            str = url;
            if (this.eLbhX59K) {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "cart-staging.paytm.com", false, 2, (Object) null)) {
                    return StringsKt.replaceFirst(str, "cart-staging.paytm.com", this.zDWsfFRp + "/cart-staging", true);
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "oms-staging.paytm.com", false, 2, (Object) null)) {
                    return StringsKt.replaceFirst(str, "oms-staging.paytm.com", this.zDWsfFRp + "/oms-staging", true);
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) this.aXYSYCVY, false, 2, (Object) null)) {
                    return StringsKt.replaceFirst(str, this.aXYSYCVY, this.zDWsfFRp + "/catalog-staging", true);
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "digitalproxy-staging.paytm.com", false, 2, (Object) null)) {
                    return StringsKt.replaceFirst(str, "digitalproxy-staging.paytm.com", this.zDWsfFRp + "/digitalproxy-staging", true);
                }
            }
        }
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) && jSONArrayAXYSYCVY != null && jSONArrayAXYSYCVY.length() > 0) {
            int length = jSONArrayAXYSYCVY.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayAXYSYCVY.getJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                String strOptString = jSONObject.optString(CJRConstants.SEARCH_PATTERN_TAG);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (StringsKt.contains((CharSequence) str, (CharSequence) strOptString, true)) {
                    String strOptString2 = jSONObject.optString(CJRConstants.SEARCH_PATTERN_TAG);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = jSONObject.optString(CJRConstants.REPLACEMENT_PATTERN_TAG);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    return StringsKt.replace$default(str, strOptString2, strOptString3, false, 4, (Object) null);
                }
            }
        }
        return str;
    }

    public final CJRCommonNetworkCallBuilder eszJ2B0a(Context context, String url, Ml.MY3jR listener, IJRPaytmDataModel model, Map map, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        CJRCommonNetworkCallBuilder paytmCommonApiListener = new CJRCommonNetworkCallBuilder().setContext(context).setUrl(eLbhX59K(url, context)).setRequestHeaders(map).setModel(model).setDefaultParamsNeeded(false).setPaytmCommonApiListener(listener);
        this.eszJ2B0a = paytmCommonApiListener;
        if (paytmCommonApiListener != null) {
            return paytmCommonApiListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkCall");
        return null;
    }
}
