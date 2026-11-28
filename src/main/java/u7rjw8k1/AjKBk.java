package u7rjw8k1;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk {
    public static final AjKBk eszJ2B0a = new AjKBk();

    public static /* synthetic */ String eLbhX59K(AjKBk ajKBk, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return ajKBk.aXYSYCVY(str, str2);
    }

    public final String aXYSYCVY(String s10, String str) {
        Intrinsics.checkNotNullParameter(s10, "s");
        String strEncode = Uri.encode(s10, str);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    public final String eszJ2B0a(String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        String strDecode = Uri.decode(s10);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }

    public final Uri zDWsfFRp(String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        Uri uri = Uri.parse(uriString);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }
}
