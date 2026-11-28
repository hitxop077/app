package Sq;

import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class U080F extends JQAVH {
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public final Class oZ7qYn;
    public final Class rjljd6i;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SFMiYa aXYSYCVY(MY3jR mY3jR, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return mY3jR.eszJ2B0a(str);
        }

        public final SFMiYa eszJ2B0a(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            try {
                Class<?> cls = Class.forName(packageName + ".OpenSSLSocketImpl");
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                Class<?> cls2 = Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                Class<?> cls3 = Class.forName(packageName + ".SSLParametersImpl");
                Intrinsics.checkNotNull(cls3);
                return new U080F(cls, cls2, cls3);
            } catch (Exception e10) {
                W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
                String name = OkHttpClient.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                w7Cnq5.eszJ2B0a(name, 5, "unable to load android socket classes", e10);
                return null;
            }
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(Class sslSocketClass, Class sslSocketFactoryClass, Class paramClass) {
        super(sslSocketClass);
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        Intrinsics.checkNotNullParameter(sslSocketFactoryClass, "sslSocketFactoryClass");
        Intrinsics.checkNotNullParameter(paramClass, "paramClass");
        this.oZ7qYn = sslSocketFactoryClass;
        this.rjljd6i = paramClass;
    }

    @Override // Sq.JQAVH, Sq.SFMiYa
    public X509TrustManager ivfTYNl(SSLSocketFactory sslSocketFactory) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        Object objMTWLV = Hq.Lx1jI.mTWLV(sslSocketFactory, this.rjljd6i, "sslParameters");
        Intrinsics.checkNotNull(objMTWLV);
        X509TrustManager x509TrustManager = (X509TrustManager) Hq.Lx1jI.mTWLV(objMTWLV, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager == null ? (X509TrustManager) Hq.Lx1jI.mTWLV(objMTWLV, X509TrustManager.class, "trustManager") : x509TrustManager;
    }

    @Override // Sq.JQAVH, Sq.SFMiYa
    public boolean osx7Pl0E(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return this.oZ7qYn.isInstance(sslSocketFactory);
    }
}
