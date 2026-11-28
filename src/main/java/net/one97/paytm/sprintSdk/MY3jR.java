package net.one97.paytm.sprintSdk;

import android.content.Context;
import android.net.Uri;
import com.paytm.sprint.sdk.network.NetworkRequest;
import com.paytm.sprint.sdk.network.SprintRequestInterceptor;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements SprintRequestInterceptor {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "DefaultParamsUrlInterceptor";
    }

    public final String aXYSYCVY(String str) {
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(this.eszJ2B0a, false);
        int iZDWsfFRp = p497q7.LNd998w.zDWsfFRp(this.eszJ2B0a);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(strELbhX59K);
        if (strELbhX59K.length() > 0) {
            if (StringsKt.startsWith$default(strELbhX59K, "?", false, 2, (Object) null)) {
                strELbhX59K = strELbhX59K.substring(1);
                Intrinsics.checkNotNullExpressionValue(strELbhX59K, "substring(...)");
            }
            Intrinsics.checkNotNull(strELbhX59K);
            arrayList.add(strELbhX59K);
        }
        arrayList.add("device=android");
        arrayList.add("resolution=" + iZDWsfFRp);
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '?', 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, '#', 0, false, 6, (Object) null);
        String str2 = iIndexOf$default != -1 ? "&" : "?";
        if (iIndexOf$default2 == -1) {
            return str + str2 + strJoinToString$default;
        }
        String strSubstring = str.substring(0, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + str2 + strJoinToString$default + strSubstring2;
    }

    public final String eszJ2B0a(String str) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Map mapDUI84 = p497q7.Bv3FS.dUI84(this.eszJ2B0a, false);
            Intrinsics.checkNotNull(mapDUI84);
            for (Map.Entry entry : mapDUI84.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            builderBuildUpon.appendQueryParameter(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, "android");
            builderBuildUpon.appendQueryParameter("resolution", String.valueOf(p497q7.LNd998w.zDWsfFRp(this.eszJ2B0a)));
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mapDUI84.size();
            p497q7.LNd998w.zDWsfFRp(this.eszJ2B0a);
            return string;
        } catch (Exception e10) {
            e10.getMessage();
            return aXYSYCVY(str);
        }
    }

    @Override // com.paytm.sprint.sdk.network.SprintRequestInterceptor
    public NetworkRequest intercept(NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.getUrl();
        Objects.toString(request.getMethod());
        Object obj = request.getMetadata().get("addNetworkParams");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        request.getMetadata().containsKey("addNetworkParams");
        if (zBooleanValue) {
            return request;
        }
        String url = request.getUrl();
        String strEszJ2B0a = eszJ2B0a(url);
        NetworkRequest networkRequestBuild = request.toBuilder().url(strEszJ2B0a).build();
        url.length();
        strEszJ2B0a.length();
        return networkRequestBuild;
    }
}
