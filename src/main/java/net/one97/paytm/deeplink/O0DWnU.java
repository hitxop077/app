package net.one97.paytm.deeplink;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class O0DWnU {
    public static final String eszJ2B0a = "mall_internal_top_searches";
    public static final String aXYSYCVY = "mall_internal_update_cart_cache";
    public static final String eLbhX59K = "mall_internal_image_plugin";
    public static final String zDWsfFRp = "mall_internal_send_scan_result";
    public static final String ivfTYNl = "mall_internal_get_session_details";

    public static final String eszJ2B0a(String deepLinkUrl, String encoding) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(deepLinkUrl, "deepLinkUrl");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        String strDecode = URLDecoder.decode(StringsKt.replace$default(deepLinkUrl, ku.XbU7b.ANY_NON_NULL_MARKER, "%2B", false, 4, (Object) null), encoding);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }
}
