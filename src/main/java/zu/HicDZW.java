package zu;

import android.content.Context;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW implements X509TrustManager {
    public final /* synthetic */ Context eszJ2B0a;

    public HicDZW(Context context) {
        this.eszJ2B0a = context;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] certs, String str) {
        Intrinsics.checkNotNullParameter(certs, "certs");
        LogUtil logUtil = LogUtil.INSTANCE;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        logUtil.getClass();
        CPitRVD.eszJ2B0a.ivfTYNl(this.eszJ2B0a, certs);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] certs, String str) {
        Intrinsics.checkNotNullParameter(certs, "certs");
        LogUtil logUtil = LogUtil.INSTANCE;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        logUtil.getClass();
        CPitRVD.eszJ2B0a.ivfTYNl(this.eszJ2B0a, certs);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
