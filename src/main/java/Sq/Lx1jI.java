package Sq;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI implements SFMiYa {
    public static final VVpVRy.MY3jR aXYSYCVY;
    public static final boolean eLbhX59K;
    public static final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return Lx1jI.eLbhX59K;
        }

        public final VVpVRy.MY3jR eszJ2B0a() {
            return Lx1jI.aXYSYCVY;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VVpVRy.MY3jR {
        @Override // Sq.VVpVRy.MY3jR
        public SFMiYa aXYSYCVY(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return new Lx1jI();
        }

        @Override // Sq.VVpVRy.MY3jR
        public boolean eszJ2B0a(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            Lx1jI.eszJ2B0a.aXYSYCVY();
            return false;
        }
    }

    static {
        AAnYcst aAnYcst = new AAnYcst(null);
        eszJ2B0a = aAnYcst;
        aXYSYCVY = new MY3jR();
        boolean z10 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, aAnYcst.getClass().getClassLoader());
            z10 = true;
        } catch (ClassNotFoundException unused) {
        }
        eLbhX59K = z10;
    }

    @Override // Sq.SFMiYa
    public boolean aXYSYCVY() {
        return eLbhX59K;
    }

    @Override // Sq.SFMiYa
    public String eLbhX59K(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null || Intrinsics.areEqual(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // Sq.SFMiYa
    public boolean eszJ2B0a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return false;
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
    public void zDWsfFRp(SSLSocket sslSocket, String str, List protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (eszJ2B0a(sslSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sslSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.setApplicationProtocols((String[]) okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.aXYSYCVY(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
