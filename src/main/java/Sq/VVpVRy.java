package Sq;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy implements SFMiYa {
    public SFMiYa aXYSYCVY;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        SFMiYa aXYSYCVY(SSLSocket sSLSocket);

        boolean eszJ2B0a(SSLSocket sSLSocket);
    }

    public VVpVRy(MY3jR socketAdapterFactory) {
        Intrinsics.checkNotNullParameter(socketAdapterFactory, "socketAdapterFactory");
        this.eszJ2B0a = socketAdapterFactory;
    }

    @Override // Sq.SFMiYa
    public boolean aXYSYCVY() {
        return true;
    }

    public final synchronized SFMiYa dUI84(SSLSocket sSLSocket) {
        try {
            if (this.aXYSYCVY == null && this.eszJ2B0a.eszJ2B0a(sSLSocket)) {
                this.aXYSYCVY = this.eszJ2B0a.aXYSYCVY(sSLSocket);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.aXYSYCVY;
    }

    @Override // Sq.SFMiYa
    public String eLbhX59K(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        SFMiYa sFMiYaDUI84 = dUI84(sslSocket);
        if (sFMiYaDUI84 != null) {
            return sFMiYaDUI84.eLbhX59K(sslSocket);
        }
        return null;
    }

    @Override // Sq.SFMiYa
    public boolean eszJ2B0a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.eszJ2B0a.eszJ2B0a(sslSocket);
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
        SFMiYa sFMiYaDUI84 = dUI84(sslSocket);
        if (sFMiYaDUI84 != null) {
            sFMiYaDUI84.zDWsfFRp(sslSocket, str, protocols);
        }
    }
}
