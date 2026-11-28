package net.one97.paytm.oauth.sprint.login.handoff;

import com.appsflyer.AdRevenueScheme;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final String eszJ2B0a(p596tg.W7Cnq5 record) throws JSONException {
        Intrinsics.checkNotNullParameter(record, "record");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AdRevenueScheme.COUNTRY, record.eszJ2B0a());
        jSONObject.put("isd_code", record.eLbhX59K());
        jSONObject.put("iso_code", record.zDWsfFRp());
        jSONObject.put("pattern", ArraysKt.joinToString$default(record.osx7Pl0E(), (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        jSONObject.put("delimiters", ArraysKt.joinToString$default(record.aXYSYCVY(), (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        jSONObject.put("regex", record.dUI84());
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
