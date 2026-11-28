package net.one97.paytm.moneytransfer.postpayment.orchestration;

import Ae.AAnYcst;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.model.transaction.CTAModelPlugin;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class PpsSummarySuccessDefaultCtaProvider {
    public static volatile List zDWsfFRp;
    public static final PpsSummarySuccessDefaultCtaProvider eszJ2B0a = new PpsSummarySuccessDefaultCtaProvider();
    public static final Gson aXYSYCVY = new Gson();
    public static final Type eLbhX59K = new TypeToken<List<? extends CTAModelPlugin>>() { // from class: net.one97.paytm.moneytransfer.postpayment.orchestration.PpsSummarySuccessDefaultCtaProvider$ctaListType$1
    }.getType();
    public static final int ivfTYNl = 8;

    public static /* synthetic */ List eLbhX59K(PpsSummarySuccessDefaultCtaProvider ppsSummarySuccessDefaultCtaProvider, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return ppsSummarySuccessDefaultCtaProvider.aXYSYCVY(str, z10);
    }

    public final List aXYSYCVY(String str, boolean z10) {
        JsonArray asJsonArray;
        String string = StringsKt.trim((CharSequence) str).toString();
        if (string.length() == 0) {
            return z10 ? aXYSYCVY(AAnYcst.eszJ2B0a.osx7Pl0E(), false) : CollectionsKt.emptyList();
        }
        try {
            List list = null;
            if (StringsKt.startsWith$default(string, "[", false, 2, (Object) null)) {
                asJsonArray = JsonParser.parseString(string).getAsJsonArray();
            } else {
                asJsonArray = JsonParser.parseString(string).getAsJsonObject().getAsJsonArray("ctaList");
                if (asJsonArray == null) {
                    return CollectionsKt.emptyList();
                }
            }
            List list2 = (List) aXYSYCVY.fromJson(asJsonArray, eLbhX59K);
            if (list2 != null) {
                List<CTAModelPlugin> list3 = list2;
                for (CTAModelPlugin cTAModelPlugin : list3) {
                    String title = cTAModelPlugin.getTitle();
                    if (title == null || StringsKt.isBlank(title)) {
                        String label = cTAModelPlugin.getLabel();
                        if (label != null && !StringsKt.isBlank(label)) {
                            cTAModelPlugin.setTitle(cTAModelPlugin.getLabel());
                        }
                    }
                }
                list = list3;
            }
            return list == null ? CollectionsKt.emptyList() : list;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            Fe.AAnYcst.eszJ2B0a.dUI84("PpsSummarySuccessDefaultCtaProvider", "pps_summary_default_cta_parse_failed", TuplesKt.to("configPresent", Boolean.valueOf(string.length() > 0)), TuplesKt.to("usingBuiltinFallback", Boolean.valueOf(z10)), TuplesKt.to("exceptionClass", e10.getClass().getSimpleName()));
            return z10 ? aXYSYCVY(AAnYcst.eszJ2B0a.osx7Pl0E(), false) : CollectionsKt.emptyList();
        }
    }

    public final List eszJ2B0a() {
        List list = zDWsfFRp;
        if (list != null) {
            return list;
        }
        List listELbhX59K = eLbhX59K(this, UhFXwfhx.pOWyalWZ.q1ORKN().qOG2riO(), false, 2, null);
        zDWsfFRp = listELbhX59K;
        return listELbhX59K;
    }
}
