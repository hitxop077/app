package In;

import En.ItemData;
import En.JmXmcSi;
import Fn.SFMiYa;
import Gn.Gyx10a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final void aXYSYCVY(JmXmcSi view, Gyx10a verticalData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(verticalData, "verticalData");
        if (SFMiYa.aXYSYCVY(view, "udata")) {
            String title = view.getTitle();
            view.mK94T(title != null ? eszJ2B0a.eLbhX59K(title, verticalData) : null);
            String subtitle = view.getSubtitle();
            view.eImdmIyv(subtitle != null ? eszJ2B0a.eLbhX59K(subtitle, verticalData) : null);
        }
    }

    public final String eLbhX59K(String value, Gyx10a verticalData) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(verticalData, "verticalData");
        if (value.length() == 0) {
            return value;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) value, "${", 0, false, 6, (Object) null);
        String strReplace$default = value;
        while (iIndexOf$default2 != -1 && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) value, "}", iIndexOf$default2, false, 4, (Object) null)) != -1) {
            String strSubstring = value.substring(iIndexOf$default2 + 2, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new String[]{","}, false, 0, 6, (Object) null);
            int i10 = iIndexOf$default + 1;
            String strSubstring2 = value.substring(iIndexOf$default2, i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            Object verticalData2 = verticalData.getVerticalData(StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
            if (verticalData2 != null) {
                strReplace$default = StringsKt.replace$default(strReplace$default, strSubstring2, verticalData2.toString(), false, 4, (Object) null);
            } else {
                String str = strReplace$default;
                strReplace$default = listSplit$default.size() > 1 ? StringsKt.replace$default(str, strSubstring2, StringsKt.trim((CharSequence) listSplit$default.get(1)).toString(), false, 4, (Object) null) : str;
            }
            iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) value, "${", i10, false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public final void eszJ2B0a(ItemData item, Gyx10a verticalData) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(verticalData, "verticalData");
        JsonObject customProperties = item.getCustomProperties();
        JsonElement jsonElement = customProperties != null ? (JsonElement) customProperties.get("udata") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (SFMiYa.eszJ2B0a(jsonPrimitive != null ? jsonPrimitive.dUI84() : null)) {
            String title = item.getTitle();
            item.rtsRj(title != null ? eszJ2B0a.eLbhX59K(title, verticalData) : null);
            String name = item.getName();
            item.rJCQt16(name != null ? eszJ2B0a.eLbhX59K(name, verticalData) : null);
            String imageUrl = item.getImageUrl();
            item.mTWLV(imageUrl != null ? eszJ2B0a.eLbhX59K(imageUrl, verticalData) : null);
        }
    }
}
