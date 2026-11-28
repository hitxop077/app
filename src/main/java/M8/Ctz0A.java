package M8;

import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Ctz0A {
    public final CPitRVD eszJ2B0a;

    public Ctz0A(String str) {
        CPitRVD cPitRVD = new CPitRVD(str == null ? "" : str);
        Intrinsics.checkNotNullParameter(cPitRVD, "<set-?>");
        this.eszJ2B0a = cPitRVD;
    }

    public final Ctz0A aXYSYCVY(String str, int i10) {
        if (str == null) {
            return this;
        }
        String str2 = "event_label";
        if (i10 > 1) {
            str2 = "event_label" + i10;
        }
        return eLbhX59K(str2, str);
    }

    public final Ctz0A eLbhX59K(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null && key.length() > 0 && value.length() > 0) {
            CPitRVD cPitRVD = this.eszJ2B0a;
            HashMap map = null;
            if (cPitRVD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankPPSEvent");
                cPitRVD = null;
            }
            cPitRVD.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            HashMap map2 = cPitRVD.eszJ2B0a;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Item.CTA_URL_TYPE_MAP);
            } else {
                map = map2;
            }
            map.put(key, value);
        }
        return this;
    }

    public final Ctz0A eszJ2B0a(String str) {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "vertical_name".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return eLbhX59K(lowerCase, str);
    }
}
