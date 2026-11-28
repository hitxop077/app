package okhttp3.internal.platform;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import p090cr.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static volatile RFQ3AA8 aXYSYCVY;
    public static final Logger eLbhX59K;
    public static final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List aXYSYCVY(List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Protocol) it2.next()).toString());
            }
            return arrayList2;
        }

        public final byte[] eLbhX59K(List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            for (String str : aXYSYCVY(protocols)) {
                n1vNRFSd.bJd1xA(str.length());
                n1vNRFSd.p5ixf7A(str);
            }
            return n1vNRFSd.pfHToxF();
        }

        public final RFQ3AA8 ivfTYNl() {
            return RFQ3AA8.aXYSYCVY;
        }

        public final boolean osx7Pl0E() {
            return LNd998w.eszJ2B0a.eLbhX59K();
        }

        public final RFQ3AA8 zDWsfFRp() {
            return LNd998w.eszJ2B0a.eszJ2B0a();
        }

        public MY3jR() {
        }
    }

    static {
        MY3jR mY3jR = new MY3jR(null);
        eszJ2B0a = mY3jR;
        aXYSYCVY = mY3jR.zDWsfFRp();
        eLbhX59K = Logger.getLogger(OkHttpClient.class.getName());
    }

    public static /* synthetic */ void uTIfLNK0(RFQ3AA8 rfq3aa8, String str, int i10, Throwable th2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i11 & 2) != 0) {
            i10 = 4;
        }
        if ((i11 & 4) != 0) {
            th2 = null;
        }
        rfq3aa8.q1ORKN(str, i10, th2);
    }

    public void dUI84(Socket socket, InetSocketAddress address, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        socket.connect(address, i10);
    }

    public void eLbhX59K(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
    }

    public Vq.N1vNRFSd ivfTYNl(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        return new Vq.AAnYcst((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public abstract X509TrustManager jAM6dcNA(SSLSocketFactory sSLSocketFactory);

    public SSLSocketFactory mTWLV(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            SSLContext sSLContextYxejkub = yxejkub();
            sSLContextYxejkub.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = sSLContextYxejkub.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getSocketFactory(...)");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public final String oZ7qYn() {
        return "OkHttp";
    }

    public abstract void osx7Pl0E(SSLSocket sSLSocket, String str, List list);

    public void q1ORKN(String message, int i10, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        eLbhX59K.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    public abstract boolean qLLw0g(String str);

    public X509TrustManager rJCQt16() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                Intrinsics.checkNotNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public abstract String rjljd6i(SSLSocket sSLSocket);

    public String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public void uYRSwDm(String message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        q1ORKN(message, 5, (Throwable) obj);
    }

    public SSLContext yxejkub() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(...)");
        return sSLContext;
    }

    public Vq.RFQ3AA8 zDWsfFRp(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        return new Vq.MY3jR(ivfTYNl(trustManager));
    }

    public Object zPJpxWz(String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        if (eLbhX59K.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }
}
