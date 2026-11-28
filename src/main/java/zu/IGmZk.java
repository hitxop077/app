package zu;

import android.content.Context;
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
public final class IGmZk extends HurlStack {
    public final /* synthetic */ Context eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IGmZk(Ref.ObjectRef objectRef, Context context) {
        super(null, (SSLSocketFactory) objectRef.element);
        this.eszJ2B0a = context;
    }

    public static final boolean eszJ2B0a(Context context, String str, SSLSession sSLSession) {
        Intrinsics.checkNotNullParameter(context, "$context");
        String sslEndPoint = NativeInteractor.INSTANCE.getSslEndPoint();
        Intrinsics.checkNotNull(str);
        if (str.length() == 0) {
            String info = "HostName is Empty flag :" + (str.length() == 0);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(info, "info");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SFMiYa(context, info, null), 2, null);
            return false;
        }
        if (Intrinsics.areEqual(str, sslEndPoint)) {
            return true;
        }
        String info2 = "HostName is " + str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info2, "info");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SFMiYa(context, info2, null), 2, null);
        return false;
    }

    @Override // com.android.volley.toolbox.HurlStack
    public final HttpURLConnection createConnection(URL url) throws IOException {
        Intrinsics.checkNotNullParameter(url, "url");
        XR9Xco.eszJ2B0a.set(url.toString());
        HttpURLConnection httpURLConnectionCreateConnection = super.createConnection(url);
        Intrinsics.checkNotNull(httpURLConnectionCreateConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnectionCreateConnection;
        final Context context = this.eszJ2B0a;
        httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: zu.PI2oT3rO
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return IGmZk.eszJ2B0a(context, str, sSLSession);
            }
        });
        return httpsURLConnection;
    }
}
