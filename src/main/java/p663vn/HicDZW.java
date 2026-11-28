package p663vn;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import p692wn.NotificationTemplate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public static final CharSequence ivfTYNl(Map map, Set set, MatchResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = (String) map.get(it2.getGroupValues().get(1));
        if (str != null) {
            set.add(it2.getGroupValues().get(1));
            return str;
        }
        throw new IllegalStateException("Parameter " + ((Object) it2.getGroupValues().get(1)) + " not found in sms body");
    }

    public static final CharSequence zDWsfFRp(Map map, Set set, MatchResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = (String) map.get(it2.getGroupValues().get(1));
        if (str != null) {
            set.add(it2.getGroupValues().get(1));
            return str;
        }
        throw new IllegalStateException("Parameter " + ((Object) it2.getGroupValues().get(1)) + " not found in sms body");
    }

    public final String dUI84(NotificationTemplate notificationTemplate) {
        String pushId = notificationTemplate.getPushId();
        if (pushId != null) {
            return pushId;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final MY3jR eLbhX59K(NotificationTemplate notificationTemplate, final Map parameters, String str, String str2, String str3) {
        String strReplace;
        String strReplace2;
        Intrinsics.checkNotNullParameter(notificationTemplate, "notificationTemplate");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        String title = notificationTemplate.getTitle();
        String str4 = (title == null || (strReplace2 = new Regex("\\{(\\w+)\\}").replace(title, new Function1() { // from class: vn.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.zDWsfFRp(parameters, linkedHashSet, (MatchResult) obj);
            }
        })) == null) ? "" : strReplace2;
        String description = notificationTemplate.getDescription();
        MY3jR mY3jR = new MY3jR(str4, (description == null || (strReplace = new Regex("\\{(\\w+)\\}").replace(description, new Function1() { // from class: vn.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.ivfTYNl(parameters, linkedHashSet, (MatchResult) obj);
            }
        })) == null) ? "" : strReplace, str, osx7Pl0E(notificationTemplate, str2, str3), dUI84(notificationTemplate));
        Pair pairEszJ2B0a = JQAVH.eszJ2B0a.aXYSYCVY(parameters, linkedHashSet).eszJ2B0a(mY3jR);
        Object first = pairEszJ2B0a.getFirst();
        Object second = pairEszJ2B0a.getSecond();
        Objects.toString(first);
        Objects.toString(second);
        if (((Boolean) pairEszJ2B0a.getFirst()).booleanValue()) {
            return mY3jR;
        }
        throw new IllegalStateException((String) pairEszJ2B0a.getSecond());
    }

    public final String osx7Pl0E(NotificationTemplate notificationTemplate, String str, String str2) {
        String deeplink = notificationTemplate.getDeeplink();
        if (deeplink == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(deeplink).buildUpon();
        if (str != null) {
            builderBuildUpon.appendQueryParameter("recharge_number", str);
        }
        if (str2 != null) {
            builderBuildUpon.appendQueryParameter("operatorKey", str2);
        }
        return builderBuildUpon.build().toString();
    }
}
