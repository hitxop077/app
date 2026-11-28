package Sq;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface SFMiYa {
    boolean aXYSYCVY();

    String eLbhX59K(SSLSocket sSLSocket);

    boolean eszJ2B0a(SSLSocket sSLSocket);

    default X509TrustManager ivfTYNl(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return null;
    }

    default boolean osx7Pl0E(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return false;
    }

    void zDWsfFRp(SSLSocket sSLSocket, String str, List list);
}
