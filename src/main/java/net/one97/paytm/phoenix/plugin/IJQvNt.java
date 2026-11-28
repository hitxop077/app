package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.CSTInitActivity;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IJQvNt extends net.one97.paytm.phoenix.core.AAnYcst {
    public IJQvNt() {
        super("paytmOpenCST");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidUIContext(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        if (!StringsKt.equals$default(params != null ? params.optString("type") : null, "orderItem", false, 2, null)) {
            bridgeContext.dUI84(event, 1, "Key not found");
            return false;
        }
        JSONObject jSONObject = params != null ? params.getJSONObject("data") : null;
        String strOptString = jSONObject != null ? jSONObject.optString("order_id") : null;
        if (jSONObject == null || TextUtils.isEmpty(strOptString)) {
            bridgeContext.dUI84(event, 1, "Key not found");
            return false;
        }
        Bundle bundleYxejkub = yxejkub(jSONObject, strOptString);
        Activity activity = event.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        mTWLV(activity, bundleYxejkub);
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        return true;
    }

    public final void mTWLV(Context context, Bundle bundle) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClass(context, CSTInitActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Bundle yxejkub(JSONObject jSONObject, String str) {
        Iterator<String> itKeys;
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            try {
                itKeys = jSONObject.keys();
            } catch (JSONException unused) {
            }
        } else {
            itKeys = null;
        }
        while (itKeys != null && itKeys.hasNext()) {
            String next = itKeys != null ? itKeys.next() : null;
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
            Object obj = jSONObject.get(next);
            String simpleName = obj.getClass().getSimpleName();
            switch (simpleName.hashCode()) {
                case -1808118735:
                    if (!simpleName.equals("String")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        bundle.putString(next, (String) obj);
                    }
                    break;
                case -672261858:
                    if (!simpleName.equals("Integer")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        bundle.putInt(next, ((Integer) obj).intValue());
                    }
                    break;
                case 2374300:
                    if (!simpleName.equals("Long")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                        bundle.putLong(next, ((Long) obj).longValue());
                    }
                    break;
                case 67973692:
                    if (!simpleName.equals("Float")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                        bundle.putFloat(next, ((Float) obj).floatValue());
                    }
                    break;
                case 1729365000:
                    if (!simpleName.equals("Boolean")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                        bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                    }
                    break;
                case 1752376903:
                    if (!simpleName.equals("JSONObject")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        if (obj instanceof JSONObject) {
                            ((JSONObject) obj).put("order_id", str);
                        }
                        bundle.putString("h5_order_item", obj.toString());
                        bundle.putBoolean("isH5Redirection", true);
                    }
                    break;
                case 2052876273:
                    if (!simpleName.equals("Double")) {
                        bundle.putString(next, obj.toString());
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
                        bundle.putDouble(next, ((Double) obj).doubleValue());
                    }
                    break;
                default:
                    bundle.putString(next, obj.toString());
                    break;
            }
        }
        bundle.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, str);
        return bundle;
    }
}
