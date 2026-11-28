package Zi;

import android.os.Bundle;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 extends MY3jR {
    public final Bundle aXYSYCVY;
    public final Lazy eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(Bundle containerBundle) {
        super(containerBundle);
        Intrinsics.checkNotNullParameter(containerBundle, "containerBundle");
        this.aXYSYCVY = containerBundle;
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: Zi.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.q1ORKN(this.njNibPNp);
            }
        });
    }

    public static final JSONObject q1ORKN(RFQ3AA8 rfq3aa8) {
        return rfq3aa8.uYRSwDm();
    }

    public final JSONObject uTIfLNK0() {
        return (JSONObject) this.eLbhX59K.getValue();
    }

    public final JSONObject uYRSwDm() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Bundle bundle = this.aXYSYCVY;
        boolean z10 = bundle.getBoolean("showTitleBar", true);
        boolean z11 = bundle.getBoolean("paytmShowTitleBar", true);
        if (z10 && z11) {
            jSONObject.put("showTitleBar", z10);
        } else if (z10 && !z11) {
            jSONObject.put("showTitleBar", z11);
        } else if (!z10 && z11) {
            jSONObject.put("showTitleBar", z10);
        }
        jSONObject.put("titleColor", oZ7qYn("titleColor"));
        jSONObject.put("titleBarColor", oZ7qYn("titleBarColor"));
        jSONObject.put("showBackButton", bundle.getBoolean("showBackButton", true));
        jSONObject.put("paytmChangeStatusBarColor", oZ7qYn("paytmChangeStatusBarColor"));
        jSONObject.put("paytmChangeBackButtonColor", oZ7qYn("paytmChangeBackButtonColor"));
        jSONObject.put("appIconUrl", bundle.getString("appIconUrl", ""));
        jSONObject.put("backBtnTextColor", oZ7qYn("backBtnTextColor"));
        jSONObject.put("defaultTitle", bundle.getString("defaultTitle", ""));
        jSONObject.put("statusBarStyle", dUI84("statusBarStyle"));
        jSONObject.put("showMenuButton", bundle.getBoolean("showMenuButton", true));
        jSONObject.put("showStatusBar", bundle.getBoolean("showStatusBar", true));
        jSONObject.put("landscape", rjljd6i("landscape", ""));
        jSONObject.put("renderWithinSafeArea", bundle.getBoolean("renderWithinSafeArea", true));
        jSONObject.put("renderScreenFromBottom", bundle.getBoolean("renderScreenFromBottom", false));
        jSONObject.put("isResultRequired", false);
        return jSONObject;
    }
}
