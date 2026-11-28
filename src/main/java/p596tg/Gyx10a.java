package p596tg;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Gyx10a {
    public static final Gyx10a eszJ2B0a = new Gyx10a();

    public final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getApplicationContext().getSharedPreferences("oauth_native_landing", 0).getString("current_country_iso", null);
        if (string != null) {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            }
        }
        return null;
    }

    public final void eLbhX59K(Context context, String isoCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        if (StringsKt.isBlank(isoCode) || StringsKt.equals(isoCode, "IN", true)) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("oauth_native_landing", 0).edit();
        String upperCase = isoCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        editorEdit.putString("current_country_iso", upperCase).apply();
    }

    public final String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("oauth_native_landing", 0);
        String str = null;
        String string = sharedPreferences.getString("current_country_iso", null);
        if (string != null && !StringsKt.isBlank(string)) {
            str = string;
        }
        if (str != null) {
            sharedPreferences.edit().remove("current_country_iso").apply();
        }
        return str;
    }
}
