package Sq;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements SFMiYa {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.osx7Pl0E() && Build.VERSION.SDK_INT >= 29;
        }

        public final SFMiYa eszJ2B0a() {
            if (aXYSYCVY()) {
                return new N1vNRFSd();
            }
            return null;
        }

        public MY3jR() {
        }
    }

    @Override // Sq.SFMiYa
    public boolean aXYSYCVY() {
        return eszJ2B0a.aXYSYCVY();
    }

    @Override // Sq.SFMiYa
    public String eLbhX59K(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        try {
            String applicationProtocol = sslSocket.getApplicationProtocol();
            if (applicationProtocol == null || Intrinsics.areEqual(applicationProtocol, "")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // Sq.SFMiYa
    public boolean eszJ2B0a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sslSocket);
    }

    @Override // Sq.SFMiYa
    public X509TrustManager ivfTYNl(SSLSocketFactory sSLSocketFactory) {
        return super.ivfTYNl(sSLSocketFactory);
    }

    @Override // Sq.SFMiYa
    public boolean osx7Pl0E(SSLSocketFactory sSLSocketFactory) {
        return super.osx7Pl0E(sSLSocketFactory);
    }

    @Override // Sq.SFMiYa
    public void zDWsfFRp(SSLSocket sslSocket, String str, List protocols) throws IOException {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sslSocket, true);
            SSLParameters sSLParameters = sslSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.aXYSYCVY(protocols).toArray(new String[0]));
            sslSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e10) {
            throw new IOException("Android internal error", e10);
        }
    }
}
