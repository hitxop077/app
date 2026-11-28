package zu;

import com.android.volley.toolbox.HurlStack;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class IMpOqqn extends HurlStack {
    /* JADX WARN: Multi-variable type inference failed */
    public IMpOqqn(Ref.ObjectRef objectRef) {
        super(null, (SSLSocketFactory) objectRef.element);
    }

    public static final boolean eszJ2B0a(String str, SSLSession sSLSession) {
        String sslEndPoint = NativeInteractor.INSTANCE.getSslEndPoint();
        Intrinsics.checkNotNull(str);
        if (str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, sslEndPoint);
    }

    @Override // com.android.volley.toolbox.HurlStack
    public final HttpURLConnection createConnection(URL url) throws IOException {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpURLConnection httpURLConnectionCreateConnection = super.createConnection(url);
        Intrinsics.checkNotNull(httpURLConnectionCreateConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnectionCreateConnection;
        httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: zu.RkdvoZ
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return IMpOqqn.eszJ2B0a(str, sSLSession);
            }
        });
        return httpsURLConnection;
    }
}
