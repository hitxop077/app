package hby71;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import besgcl9a.Qq2TyU2J;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final String aXYSYCVY = JQAVH.class.getCanonicalName();
    public static final Qq2TyU2J eLbhX59K = new Qq2TyU2J(O5Z56VT6.q1ORKN());

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR {
        public Currency aXYSYCVY;
        public Bundle eLbhX59K;
        public BigDecimal eszJ2B0a;

        public MY3jR(BigDecimal purchaseAmount, Currency currency, Bundle param) {
            Intrinsics.checkNotNullParameter(purchaseAmount, "purchaseAmount");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(param, "param");
            this.eszJ2B0a = purchaseAmount;
            this.aXYSYCVY = currency;
            this.eLbhX59K = param;
        }

        public final Bundle aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final BigDecimal eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final Currency eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public static final boolean eLbhX59K() {
        dwu4u.GU39Hcg gU39HcgOsx7Pl0E = dwu4u.Bv3FS.osx7Pl0E(O5Z56VT6.uTIfLNK0());
        return gU39HcgOsx7Pl0E != null && O5Z56VT6.mTWLV() && gU39HcgOsx7Pl0E.osx7Pl0E();
    }

    public static final void ivfTYNl(String str, long j10) {
        Context contextQ1ORKN = O5Z56VT6.q1ORKN();
        dwu4u.GU39Hcg gU39HcgRJCQt16 = dwu4u.Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
        if (gU39HcgRJCQt16 == null || !gU39HcgRJCQt16.eszJ2B0a() || j10 <= 0) {
            return;
        }
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J(contextQ1ORKN);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
        qq2TyU2J.eLbhX59K("fb_aa_time_spent_on_view", j10, bundle);
    }

    public static final void osx7Pl0E(String purchase, String skuDetails, boolean z10) {
        MY3jR mY3jREszJ2B0a;
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        Intrinsics.checkNotNullParameter(skuDetails, "skuDetails");
        if (eLbhX59K() && (mY3jREszJ2B0a = eszJ2B0a.eszJ2B0a(purchase, skuDetails)) != null) {
            if (z10) {
                dwu4u.W7Cnq5 w7Cnq5 = dwu4u.W7Cnq5.eszJ2B0a;
                if (dwu4u.W7Cnq5.zDWsfFRp("app_events_if_auto_log_subs", O5Z56VT6.uTIfLNK0(), false)) {
                    eLbhX59K.osx7Pl0E(iwt6f.HicDZW.eszJ2B0a.uTIfLNK0(skuDetails) ? "StartTrial" : "Subscribe", mY3jREszJ2B0a.eLbhX59K(), mY3jREszJ2B0a.eszJ2B0a(), mY3jREszJ2B0a.aXYSYCVY());
                    return;
                }
            }
            eLbhX59K.dUI84(mY3jREszJ2B0a.eLbhX59K(), mY3jREszJ2B0a.eszJ2B0a(), mY3jREszJ2B0a.aXYSYCVY());
        }
    }

    public static final void zDWsfFRp() {
        Context contextQ1ORKN = O5Z56VT6.q1ORKN();
        String strUTIfLNK0 = O5Z56VT6.uTIfLNK0();
        if (O5Z56VT6.mTWLV() && (contextQ1ORKN instanceof Application)) {
            besgcl9a.U080F.aXYSYCVY.eszJ2B0a((Application) contextQ1ORKN, strUTIfLNK0);
        }
    }

    public final MY3jR eszJ2B0a(String str, String str2) {
        return aXYSYCVY(str, str2, new HashMap());
    }

    public final MY3jR aXYSYCVY(String str, String str2, Map map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_iap_product_id", jSONObject.getString(p497q7.SFMiYa.FAV_PRODUCT_ID));
            bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
            bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
            bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
            bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
            bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION));
            String strOptString = jSONObject2.optString("type");
            bundle.putCharSequence("fb_iap_product_type", strOptString);
            if (Intrinsics.areEqual(strOptString, "subs")) {
                bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                bundle.putCharSequence(lkIInf.ZIs, jSONObject2.optString("subscriptionPeriod"));
                bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
                Intrinsics.checkNotNullExpressionValue(introductoryPriceCycles, "introductoryPriceCycles");
                if (introductoryPriceCycles.length() != 0) {
                    bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                    bundle.putCharSequence("fb_intro_price_cycles", introductoryPriceCycles);
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                bundle.putCharSequence((String) entry.getKey(), (String) entry.getValue());
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
            Intrinsics.checkNotNullExpressionValue(currency, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");
            return new MY3jR(bigDecimal, currency, bundle);
        } catch (JSONException unused) {
            return null;
        }
    }
}
