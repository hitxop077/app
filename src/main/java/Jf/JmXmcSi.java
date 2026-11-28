package Jf;

import android.content.Context;
import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class JmXmcSi {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    public final String aXYSYCVY(String baseUrl, Context context, String txnId, AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        for (Map.Entry entry : net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.eszJ2B0a(context, txnId).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null) {
                builderBuildUpon.appendQueryParameter(str, str2);
            }
        }
        builderBuildUpon.appendQueryParameter("flowType", "UPI");
        if (aXWzg4r != null) {
            String strZDWsfFRp = aXWzg4r.zDWsfFRp();
            if (strZDWsfFRp != null) {
                if (StringsKt.isBlank(strZDWsfFRp)) {
                    strZDWsfFRp = null;
                }
                if (strZDWsfFRp != null) {
                    builderBuildUpon.appendQueryParameter("txnAmount", strZDWsfFRp);
                }
            }
            builderBuildUpon.appendQueryParameter("multiLanguage", String.valueOf(aXWzg4r.aXYSYCVY()));
            builderBuildUpon.appendQueryParameter("modifyCtaPlacement", String.valueOf(aXWzg4r.eszJ2B0a()));
            if (aXWzg4r.ivfTYNl()) {
                builderBuildUpon.appendQueryParameter("isShareReceipt", "true");
            }
            if (aXWzg4r.eLbhX59K()) {
                builderBuildUpon.appendQueryParameter("paymentSummaryCard", "true");
            }
        }
        Intrinsics.checkNotNull(builderBuildUpon);
        eszJ2B0a(builderBuildUpon);
        String strAXYSYCVY = ZTkvew3.aXYSYCVY(context, builderBuildUpon.build().toString());
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "addSimSubscriptionInUrl(...)");
        return strAXYSYCVY;
    }

    public final void eszJ2B0a(Uri.Builder builder) {
        builder.appendQueryParameter("child_site_id", p497q7.LNd998w.uYRSwDm());
        builder.appendQueryParameter("site_id", p497q7.LNd998w.fIz14cTt());
        String strUTIfLNK0 = p539rk.W7Cnq5.uTIfLNK0();
        if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
            return;
        }
        builder.appendQueryParameter("clVersion", strUTIfLNK0);
    }
}
