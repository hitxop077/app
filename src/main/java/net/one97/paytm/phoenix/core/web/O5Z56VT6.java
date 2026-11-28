package net.one97.paytm.phoenix.core.web;

import android.webkit.WebView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O5Z56VT6 {
    public final String eszJ2B0a = "PhoenixWebClientReloadRequestManager";
    public MY3jR aXYSYCVY = MY3jR.NO_ONGOING_REQUEST;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NO_ONGOING_REQUEST,
        RECEIVED,
        IN_PROGRESS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final void aXYSYCVY() {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl(this.eszJ2B0a, "ReloadRequest current " + this.aXYSYCVY);
        if (this.aXYSYCVY == MY3jR.RECEIVED) {
            this.aXYSYCVY = MY3jR.IN_PROGRESS;
            ycaGN.ivfTYNl(this.eszJ2B0a, "clearHistoryForReloadRequest IN_PROGRESS logged");
        }
    }

    public final void eLbhX59K() {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl(this.eszJ2B0a, "ReloadRequest enabling at current " + this.aXYSYCVY);
        if (this.aXYSYCVY == MY3jR.NO_ONGOING_REQUEST) {
            this.aXYSYCVY = MY3jR.RECEIVED;
            ycaGN.ivfTYNl(this.eszJ2B0a, "ReloadRequest status RECEIVED");
        }
    }

    public final void eszJ2B0a(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl(this.eszJ2B0a, "ReloadRequest current " + this.aXYSYCVY);
        if (this.aXYSYCVY == MY3jR.IN_PROGRESS) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            webView.clearHistory();
            this.aXYSYCVY = MY3jR.NO_ONGOING_REQUEST;
            ycaGN.ivfTYNl(this.eszJ2B0a, "clearHistoryForReloadRequest cleared in " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
