package Sq;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class JQAVH implements SFMiYa {
    public static final VVpVRy.MY3jR dUI84;
    public static final MY3jR osx7Pl0E;
    public final Method aXYSYCVY;
    public final Method eLbhX59K;
    public final Class eszJ2B0a;
    public final Method ivfTYNl;
    public final Method zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: Sq.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0184MY3jR implements VVpVRy.MY3jR {
            public final /* synthetic */ String eszJ2B0a;

            public C0184MY3jR(String str) {
                this.eszJ2B0a = str;
            }

            @Override // Sq.VVpVRy.MY3jR
            public SFMiYa aXYSYCVY(SSLSocket sslSocket) {
                Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                return JQAVH.osx7Pl0E.aXYSYCVY(sslSocket.getClass());
            }

            @Override // Sq.VVpVRy.MY3jR
            public boolean eszJ2B0a(SSLSocket sslSocket) {
                Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return StringsKt.startsWith$default(name, this.eszJ2B0a + '.', false, 2, (Object) null);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH aXYSYCVY(Class cls) {
            Class superclass = cls;
            while (superclass != null && !Intrinsics.areEqual(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            Intrinsics.checkNotNull(superclass);
            return new JQAVH(superclass);
        }

        public final VVpVRy.MY3jR eLbhX59K(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new C0184MY3jR(packageName);
        }

        public final VVpVRy.MY3jR zDWsfFRp() {
            return JQAVH.dUI84;
        }

        public MY3jR() {
        }
    }

    static {
        MY3jR mY3jR = new MY3jR(null);
        osx7Pl0E = mY3jR;
        dUI84 = mY3jR.eLbhX59K("com.google.android.gms.org.conscrypt");
    }

    public JQAVH(Class sslSocketClass) throws NoSuchMethodException {
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        this.eszJ2B0a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
        this.aXYSYCVY = declaredMethod;
        this.eLbhX59K = sslSocketClass.getMethod("setHostname", String.class);
        this.zDWsfFRp = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.ivfTYNl = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // Sq.SFMiYa
    public boolean aXYSYCVY() {
        return okhttp3.internal.platform.AAnYcst.osx7Pl0E.aXYSYCVY();
    }

    @Override // Sq.SFMiYa
    public String eLbhX59K(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (!eszJ2B0a(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.zDWsfFRp.invoke(sslSocket, null);
            if (bArr != null) {
                return new String(bArr, Charsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && Intrinsics.areEqual(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // Sq.SFMiYa
    public boolean eszJ2B0a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.eszJ2B0a.isInstance(sslSocket);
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
            try {
                this.aXYSYCVY.invoke(sslSocket, Boolean.TRUE);
                this.ivfTYNl.invoke(sslSocket, okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.eLbhX59K(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
