package Rf;

import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class RFQ3AA8 {
    public static final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        String mOriginalUrl;
        return (deepLinkData == null || (mOriginalUrl = deepLinkData.getMOriginalUrl()) == null || !StringsKt.startsWith$default(mOriginalUrl, "https://", false, 2, (Object) null)) ? false : true;
    }
}
