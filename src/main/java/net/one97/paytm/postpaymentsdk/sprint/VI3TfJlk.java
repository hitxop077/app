package net.one97.paytm.postpaymentsdk.sprint;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.PairDetails;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class VI3TfJlk {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

    public final String aXYSYCVY(String str, String str2) {
        String string = StringsKt.trim((CharSequence) ivfTYNl(str)).toString();
        String string2 = StringsKt.trim((CharSequence) ivfTYNl(str2)).toString();
        if (StringsKt.isBlank(string) || StringsKt.isBlank(string2)) {
            return "";
        }
        return string + ": " + string2;
    }

    public final void dUI84(JSONObject jSONObject, List list) throws JSONException {
        Object next;
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!eszJ2B0a.eLbhX59K(((PairDetails) next).getField()));
        PairDetails pairDetails = (PairDetails) next;
        jSONObject.put(p497q7.SFMiYa.URL_TYPE_FEE_LOWER_CASE, new JSONObject().put("label", ivfTYNl(pairDetails != null ? pairDetails.getField() : null)).put("value", ivfTYNl(pairDetails != null ? pairDetails.getValue() : null)).put(p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, pairDetails != null));
    }

    public final boolean eLbhX59K(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) p497q7.SFMiYa.URL_TYPE_FEE_LOWER_CASE, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "mark-up", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "markup", false, 2, (Object) null);
    }

    public final String eszJ2B0a(Context context, InternationalTxnDetails details) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(details, "details");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title", context.getString(Sk.GU39Hcg.pps_conversion_details_title));
        jSONObject.put("closeIcon", new JSONObject().put("url", "localDrawable://ic_pps_bottm_sheet_cancel").put("contentDescription", context.getString(Sk.GU39Hcg.pps_close_cta_title)));
        jSONObject.put("divider", new JSONObject().put("url", "localDrawable://ic_pps_bottm_sheet_cancel").put("contentDescription", ""));
        jSONObject.put("cta", new JSONObject().put("label", context.getString(Sk.GU39Hcg.pps_conversion_okay_got_it)));
        oZ7qYn(jSONObject, details.getPaymentDetails());
        osx7Pl0E(jSONObject, details.getConvertedDetails());
        dUI84(jSONObject, details.getConvertedDetails());
        String string = new JSONObject().put(ScanNPayPaymentsConstants.BODY, jSONObject).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String ivfTYNl(String str) {
        return str == null ? "" : str;
    }

    public final void oZ7qYn(JSONObject jSONObject, List list) throws JSONException {
        int i10 = 0;
        while (i10 < 3) {
            PairDetails pairDetails = (PairDetails) CollectionsKt.getOrNull(list, i10);
            i10++;
            jSONObject.put("pay" + i10, new JSONObject().put("label", ivfTYNl(pairDetails != null ? pairDetails.getField() : null)).put("value", ivfTYNl(pairDetails != null ? pairDetails.getValue() : null)).put(p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, pairDetails != null));
        }
    }

    public final void osx7Pl0E(JSONObject jSONObject, List list) throws JSONException {
        Object next;
        Object next2;
        List list2 = list;
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            PairDetails pairDetails = (PairDetails) next;
            VI3TfJlk vI3TfJlk = eszJ2B0a;
            if (!vI3TfJlk.zDWsfFRp(pairDetails.getField()) && !vI3TfJlk.eLbhX59K(pairDetails.getField())) {
                break;
            }
        }
        PairDetails pairDetails2 = (PairDetails) next;
        Iterator it3 = list2.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (!eszJ2B0a.zDWsfFRp(((PairDetails) next2).getField()));
        PairDetails pairDetails3 = (PairDetails) next2;
        String strAXYSYCVY = aXYSYCVY(pairDetails3 != null ? pairDetails3.getField() : null, pairDetails3 != null ? pairDetails3.getValue() : null);
        jSONObject.put("converted", new JSONObject().put("label", ivfTYNl(pairDetails2 != null ? pairDetails2.getField() : null)).put("value", ivfTYNl(pairDetails2 != null ? pairDetails2.getValue() : null)).put("subtitle", strAXYSYCVY).put("subtitleVisible", !StringsKt.isBlank(strAXYSYCVY)).put(p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, pairDetails2 != null));
    }

    public final boolean zDWsfFRp(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        String lowerCase2 = "Conversion Rate".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, lowerCase2) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "conversion rate", false, 2, (Object) null);
    }
}
