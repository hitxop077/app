package Mq;

import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final boolean aXYSYCVY(Request request, Proxy.Type type) {
        return !request.isHttps() && type == Proxy.Type.HTTP;
    }

    public final String eLbhX59K(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEncodedPath = url.encodedPath();
        String strEncodedQuery = url.encodedQuery();
        if (strEncodedQuery == null) {
            return strEncodedPath;
        }
        return strEncodedPath + '?' + strEncodedQuery;
    }

    public final String eszJ2B0a(Request request, Proxy.Type proxyType) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.method());
        sb2.append(' ');
        JQAVH jqavh = eszJ2B0a;
        if (jqavh.aXYSYCVY(request, proxyType)) {
            sb2.append(request.url());
        } else {
            sb2.append(jqavh.eLbhX59K(request.url()));
        }
        sb2.append(" HTTP/1.1");
        return sb2.toString();
    }
}
