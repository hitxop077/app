package okhttp3.internal.platform;

import Rq.N1vNRFSd;
import Sq.Bv3FS;
import Sq.JQAVH;
import Sq.Lx1jI;
import Sq.SFMiYa;
import Sq.VVpVRy;
import Sq.XbU7b;
import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.CloseGuard;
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
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends RFQ3AA8 implements N1vNRFSd {
    public static final boolean dUI84;
    public static final C2143MY3jR osx7Pl0E = new C2143MY3jR(null);
    public final List ivfTYNl;
    public Context zDWsfFRp;

    /* JADX INFO: renamed from: okhttp3.internal.platform.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2143MY3jR {
        public /* synthetic */ C2143MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return MY3jR.dUI84;
        }

        public final RFQ3AA8 eszJ2B0a() {
            if (aXYSYCVY()) {
                return new MY3jR();
            }
            return null;
        }

        public C2143MY3jR() {
        }
    }

    static {
        dUI84 = RFQ3AA8.eszJ2B0a.osx7Pl0E() && Build.VERSION.SDK_INT >= 29;
    }

    public MY3jR() {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new SFMiYa[]{Sq.N1vNRFSd.eszJ2B0a.eszJ2B0a(), new VVpVRy(JQAVH.osx7Pl0E.zDWsfFRp()), new VVpVRy(Bv3FS.eszJ2B0a.aXYSYCVY()), new VVpVRy(Lx1jI.eszJ2B0a.eszJ2B0a())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (((SFMiYa) obj).aXYSYCVY()) {
                arrayList.add(obj);
            }
        }
        this.ivfTYNl = arrayList;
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
        StrictMode.noteSlowCall("buildTrustRootIndex");
        return super.ivfTYNl(trustManager);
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
    public void uYRSwDm(String message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (Build.VERSION.SDK_INT < 30) {
            super.uYRSwDm(message, obj);
        } else {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.CloseGuard");
            Rq.AAnYcst.eszJ2B0a(obj).warnIfOpen();
        }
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

    @Override // okhttp3.internal.platform.RFQ3AA8
    public Object zPJpxWz(String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        if (Build.VERSION.SDK_INT < 30) {
            return super.zPJpxWz(closer);
        }
        CloseGuard closeGuardEszJ2B0a = Rq.LNd998w.eszJ2B0a();
        closeGuardEszJ2B0a.open(closer);
        return closeGuardEszJ2B0a;
    }
}
