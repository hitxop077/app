package p130e7;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final AAnYcst aXYSYCVY;
    public final List eLbhX59K;
    public final Context eszJ2B0a;
    public final X500Principal zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public interface AAnYcst {
        void aXYSYCVY();

        void eszJ2B0a(String str);
    }

    public /* synthetic */ MY3jR(Context context, AAnYcst aAnYcst, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, aAnYcst, list);
    }

    public final void aXYSYCVY() {
        for (String str : this.eLbhX59K) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Please call shaFingerPrint(fingerPrint: List<String>) before checking");
            }
            if (dUI84(str)) {
                this.aXYSYCVY.aXYSYCVY();
                return;
            }
        }
        this.aXYSYCVY.eszJ2B0a("The certificate is invalid");
    }

    public final boolean dUI84(String str) {
        return StringsKt.equals(eLbhX59K(), str, true);
    }

    public final String eLbhX59K() {
        Signature[] signatureArrOsx7Pl0E;
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        int iZDWsfFRp = zDWsfFRp();
        Intrinsics.checkNotNull(packageManager);
        PackageInfo packageInfoIvfTYNl = ivfTYNl(packageManager, iZDWsfFRp);
        if (packageInfoIvfTYNl == null || (signatureArrOsx7Pl0E = osx7Pl0E(packageInfoIvfTYNl)) == null) {
            signatureArrOsx7Pl0E = new Signature[0];
        }
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signatureArrOsx7Pl0E[0].toByteArray()));
            X509Certificate x509Certificate = certificateGenerateCertificate instanceof X509Certificate ? (X509Certificate) certificateGenerateCertificate : null;
            byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(x509Certificate != null ? x509Certificate.getEncoded() : null);
            Intrinsics.checkNotNull(bArrDigest);
            return eszJ2B0a(bArrDigest);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final String eszJ2B0a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String hexString = Integer.toHexString(bArr[i10]);
            int length2 = hexString.length();
            if (length2 == 1) {
                hexString = "0" + hexString;
            }
            if (length2 > 2) {
                Intrinsics.checkNotNull(hexString);
                hexString = hexString.substring(length2 - 2, length2);
                Intrinsics.checkNotNullExpressionValue(hexString, "substring(...)");
            }
            Intrinsics.checkNotNull(hexString);
            String upperCase = hexString.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb2.append(upperCase);
            if (i10 < bArr.length - 1) {
                sb2.append(':');
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final PackageInfo ivfTYNl(PackageManager packageManager, int i10) {
        try {
            return packageManager.getPackageInfo(this.eszJ2B0a.getPackageName(), i10);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
            return null;
        }
    }

    public final Signature[] osx7Pl0E(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT < 28) {
            return packageInfo.signatures;
        }
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo != null) {
            return signingInfo.getApkContentsSigners();
        }
        return null;
    }

    public final int zDWsfFRp() {
        return Build.VERSION.SDK_INT >= 28 ? 134217728 : 64;
    }

    public MY3jR(Context context, AAnYcst aAnYcst, List list) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = list;
        this.zDWsfFRp = new X500Principal("CN=Android Debug,O=Android,C=US");
    }

    /* JADX INFO: renamed from: e7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1342MY3jR {
        public AAnYcst aXYSYCVY;
        public List eLbhX59K;
        public Context eszJ2B0a;

        public C1342MY3jR(Context context, AAnYcst aAnYcst, List list) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = list;
        }

        public final C1342MY3jR aXYSYCVY(AAnYcst listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.aXYSYCVY = listener;
            return this;
        }

        public final C1342MY3jR eLbhX59K(List sha256FingerPrint) {
            Intrinsics.checkNotNullParameter(sha256FingerPrint, "sha256FingerPrint");
            this.eLbhX59K = sha256FingerPrint;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1342MY3jR)) {
                return false;
            }
            C1342MY3jR c1342MY3jR = (C1342MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c1342MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1342MY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c1342MY3jR.eLbhX59K);
        }

        public final MY3jR eszJ2B0a() {
            Context context = this.eszJ2B0a;
            if (context == null) {
                throw new NullPointerException("Context cannot be empty please use with(context: Context)");
            }
            AAnYcst aAnYcst = this.aXYSYCVY;
            if (aAnYcst == null) {
                throw new NullPointerException("Listener cannot be empty please use listener(listener: OnTamperDetectionListener)");
            }
            List list = this.eLbhX59K;
            if (list != null) {
                return new MY3jR(context, aAnYcst, list, null);
            }
            throw new NullPointerException("SHA256FingerPrint cannot be empty please use sha256FingerPrint(sha1FingerPrint: String)");
        }

        public int hashCode() {
            Context context = this.eszJ2B0a;
            int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
            AAnYcst aAnYcst = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
            List list = this.eLbhX59K;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Builder(context=" + this.eszJ2B0a + ", listener=" + this.aXYSYCVY + ", sha256FingerPrint=" + this.eLbhX59K + ")";
        }

        public final C1342MY3jR zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.eszJ2B0a = context;
            return this;
        }

        public /* synthetic */ C1342MY3jR(Context context, AAnYcst aAnYcst, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : context, (i10 & 2) != 0 ? null : aAnYcst, (i10 & 4) != 0 ? null : list);
        }
    }
}
