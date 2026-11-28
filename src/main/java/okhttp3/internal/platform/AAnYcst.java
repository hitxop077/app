package okhttp3.internal.platform;

import Rq.N1vNRFSd;
import Sq.Bv3FS;
import Sq.JQAVH;
import Sq.Lx1jI;
import Sq.SFMiYa;
import Sq.U080F;
import Sq.VVpVRy;
import Sq.XbU7b;
import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends RFQ3AA8 implements N1vNRFSd {
    public static final boolean oZ7qYn;
    public final List ivfTYNl;
    public Context zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final String dUI84 = "OkHttp";

    /* JADX INFO: renamed from: okhttp3.internal.platform.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2142AAnYcst implements Vq.N1vNRFSd {
        public final Method aXYSYCVY;
        public final X509TrustManager eszJ2B0a;

        public C2142AAnYcst(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            Intrinsics.checkNotNullParameter(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.eszJ2B0a = trustManager;
            this.aXYSYCVY = findByIssuerAndSignatureMethod;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2142AAnYcst)) {
                return false;
            }
            C2142AAnYcst c2142AAnYcst = (C2142AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c2142AAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c2142AAnYcst.aXYSYCVY);
        }

        @Override // Vq.N1vNRFSd
        public X509Certificate eszJ2B0a(X509Certificate cert) {
            Intrinsics.checkNotNullParameter(cert, "cert");
            try {
                Object objInvoke = this.aXYSYCVY.invoke(this.eszJ2B0a, cert);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e10) {
                throw new AssertionError("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.eszJ2B0a + ", findByIssuerAndSignatureMethod=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return AAnYcst.oZ7qYn;
        }

        public final RFQ3AA8 eszJ2B0a() {
            if (aXYSYCVY()) {
                return new AAnYcst();
            }
            return null;
        }

        public MY3jR() {
        }
    }

    static {
        oZ7qYn = RFQ3AA8.eszJ2B0a.osx7Pl0E() && Build.VERSION.SDK_INT < 29;
    }

    public AAnYcst() {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new SFMiYa[]{U080F.MY3jR.aXYSYCVY(U080F.zPJpxWz, null, 1, null), new VVpVRy(JQAVH.osx7Pl0E.zDWsfFRp()), new VVpVRy(Bv3FS.eszJ2B0a.aXYSYCVY()), new VVpVRy(Lx1jI.eszJ2B0a.eszJ2B0a())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (((SFMiYa) obj).aXYSYCVY()) {
                arrayList.add(obj);
            }
        }
        this.ivfTYNl = arrayList;
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public void dUI84(Socket socket, InetSocketAddress address, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        try {
            socket.connect(address, i10);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e10;
            }
            throw new IOException("Exception in connect", e10);
        }
    }

    @Override // Rq.N1vNRFSd
    public void eszJ2B0a(Context context) {
        this.zDWsfFRp = context;
    }

    @Override // Rq.N1vNRFSd
    public Context getApplicationContext() {
        return this.zDWsfFRp;
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public Vq.N1vNRFSd ivfTYNl(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            StrictMode.noteSlowCall("buildTrustRootIndex");
            Method declaredMethod = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            Intrinsics.checkNotNull(declaredMethod);
            return new C2142AAnYcst(trustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.ivfTYNl(trustManager);
        }
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public X509TrustManager jAM6dcNA(SSLSocketFactory sslSocketFactory) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        Iterator it2 = this.ivfTYNl.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((SFMiYa) next).osx7Pl0E(sslSocketFactory));
        SFMiYa sFMiYa = (SFMiYa) next;
        if (sFMiYa != null) {
            return sFMiYa.ivfTYNl(sslSocketFactory);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public void osx7Pl0E(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Iterator it2 = this.ivfTYNl.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((SFMiYa) next).eszJ2B0a(sslSocket));
        SFMiYa sFMiYa = (SFMiYa) next;
        if (sFMiYa != null) {
            sFMiYa.zDWsfFRp(sslSocket, str, protocols);
        }
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public void q1ORKN(String message, int i10, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public boolean qLLw0g(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public String rjljd6i(SSLSocket sslSocket) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Iterator it2 = this.ivfTYNl.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((SFMiYa) next).eszJ2B0a(sslSocket));
        SFMiYa sFMiYa = (SFMiYa) next;
        if (sFMiYa != null) {
            return sFMiYa.eLbhX59K(sslSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public SSLContext yxejkub() {
        StrictMode.noteSlowCall("newSSLContext");
        return super.yxejkub();
    }

    @Override // okhttp3.internal.platform.RFQ3AA8
    public Vq.RFQ3AA8 zDWsfFRp(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        XbU7b xbU7bEszJ2B0a = XbU7b.zDWsfFRp.eszJ2B0a(trustManager);
        return xbU7bEszJ2B0a != null ? xbU7bEszJ2B0a : super.zDWsfFRp(trustManager);
    }
}
