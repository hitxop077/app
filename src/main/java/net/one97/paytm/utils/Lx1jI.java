package net.one97.paytm.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Lx1jI {
    public static final void aXYSYCVY(Activity actvity, String context, String str) {
        Intrinsics.checkNotNullParameter(actvity, "actvity");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", context);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        actvity.startActivity(Intent.createChooser(intent, "Share via"));
    }

    public static final String eLbhX59K(Uri uri, Activity activity) {
        String queryParameter = uri.getQueryParameter(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION);
        if (queryParameter != null) {
            return queryParameter;
        }
        String queryParameter2 = uri.getQueryParameter("campaignDisplayName");
        if (queryParameter2 == null) {
            queryParameter2 = "offer";
        }
        String string = activity.getString(R.string.branch_share_message, queryParameter2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final Unit ivfTYNl(Uri uri, Activity activity, String url, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strELbhX59K = eLbhX59K(uri, activity);
        aXYSYCVY(activity, (strELbhX59K + " ") + ((Object) Html.fromHtml(url, 0)), uri.getQueryParameter("title"));
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(final Activity activity, String str) {
        final Uri uri;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str == null || (uri = Uri.parse(str)) == null) {
            return;
        }
        String str2 = "paytmmp://" + uri.getQueryParameter("b_key");
        String queryParameter = uri.getQueryParameter("campaign");
        HashMap map = new HashMap();
        map.put("af_dp", str2);
        AliKj1I.eszJ2B0a.jAM6dcNA(activity, queryParameter, map, new Function2() { // from class: net.one97.paytm.utils.JQAVH
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Lx1jI.ivfTYNl(uri, activity, (String) obj, ((Integer) obj2).intValue());
            }
        }, 0);
    }
}
