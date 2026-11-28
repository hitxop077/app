package p269io.ktor.client.plugins;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ZKBAd;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p317ka.LNd998w;
import p317ka.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf extends IOException implements ZKBAd {
    private final Long timeoutMillis;
    private final String url;

    public /* synthetic */ ItX6BnZf(String str, Long l10, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l10, (i10 & 4) != 0 ? null : th2);
    }

    public ItX6BnZf(String url, Long l10, Throwable th2) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request timeout has expired [url=");
        sb2.append(url);
        sb2.append(", request_timeout=");
        sb2.append(l10 == null ? SDKConstants.UNKNOWN : l10);
        sb2.append(" ms]");
        super(sb2.toString(), th2);
        this.url = url;
        this.timeoutMillis = l10;
    }

    @Override // kotlinx.coroutines.ZKBAd
    public ItX6BnZf createCopy() {
        return new ItX6BnZf(this.url, this.timeoutMillis, getCause());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ItX6BnZf(LNd998w request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strELbhX59K = request.zPJpxWz().eLbhX59K();
        EY5bX eY5bX = (EY5bX) request.dUI84(ZKBAd.eszJ2B0a);
        this(strELbhX59K, eY5bX != null ? eY5bX.eLbhX59K() : null, null, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ItX6BnZf(N1vNRFSd request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String urlString = request.oZ7qYn().getUrlString();
        EY5bX eY5bX = (EY5bX) request.eLbhX59K(ZKBAd.eszJ2B0a);
        this(urlString, eY5bX != null ? eY5bX.eLbhX59K() : null, null, 4, null);
    }
}
