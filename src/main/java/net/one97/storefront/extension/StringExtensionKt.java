package net.one97.storefront.extension;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.LogUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0001\u001a\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"getCleanedPhoneNumber", "", "isValidPhoneNumber", "", "fetchFromJsonPath", "", "source", "json", "Lorg/json/JSONObject;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringExtensionKt {
    public static final Object fetchFromJsonPath(String source, JSONObject json) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            if (StringsKt.isBlank(source)) {
                return null;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) source, new String[]{"."}, false, 0, 6, (Object) null);
            int i10 = 1;
            int size = listSplit$default.size() - 1;
            if (1 > size) {
                return json;
            }
            while (i10 != size) {
                json = json.optJSONObject((String) listSplit$default.get(i10));
                if (json == null) {
                    throw new IllegalArgumentException("Invalid path element");
                }
                if (i10 == size) {
                    return json;
                }
                i10++;
            }
            return json.opt((String) listSplit$default.get(i10));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    public static final String getCleanedPhoneNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = new Regex("\\D").replace(new Regex("^\\+91").replaceFirst(str, ""), "");
        if (strReplace.length() <= 10) {
            return strReplace;
        }
        String strSubstring = strReplace.substring(strReplace.length() - 10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean isValidPhoneNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return getCleanedPhoneNumber(str).length() == 10;
    }
}
