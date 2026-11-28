package Sq;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS implements SFMiYa {
    public static final VVpVRy.MY3jR aXYSYCVY;
    public static final boolean eLbhX59K;
    public static final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy.MY3jR aXYSYCVY() {
            return Bv3FS.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return Bv3FS.eLbhX59K;
        }

        public final boolean eszJ2B0a(int i10, int i11, int i12) {
            Conscrypt.Version version = Conscrypt.version();
            if (version == null) {
                return false;
            }
            if (version.major() != i10) {
                return version.major() > i10;
            }
            if (version.minor() != i11) {
                return version.minor() > i11;
            }
            return version.patch() >= i12;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VVpVRy.MY3jR {
        @Override // Sq.VVpVRy.MY3jR
        public SFMiYa aXYSYCVY(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return new Bv3FS();
        }

        @Override // Sq.VVpVRy.MY3jR
        public boolean eszJ2B0a(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return Bv3FS.eszJ2B0a.eLbhX59K() && Conscrypt.isConscrypt(sslSocket);
        }
    }

    static {
        AAnYcst aAnYcst = new AAnYcst(null);
        eszJ2B0a = aAnYcst;
        aXYSYCVY = new MY3jR();
        boolean z10 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, aAnYcst.getClass().getClassLoader());
            if (Conscrypt.isAvailable() && aAnYcst.eszJ2B0a(2, 1, 0)) {
                z10 = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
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
        if (eszJ2B0a(sslSocket)) {
            return Conscrypt.getApplicationProtocol(sslSocket);
        }
        return null;
    }

    @Override // Sq.SFMiYa
    public boolean eszJ2B0a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket);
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
            Conscrypt.setUseSessionTickets(sslSocket, true);
            Conscrypt.setApplicationProtocols(sslSocket, (String[]) okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.aXYSYCVY(protocols).toArray(new String[0]));
        }
    }
}
