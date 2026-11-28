package p008a4;

import android.graphics.Point;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR extends B3.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final boolean eszJ2B0a;

        public AAnYcst(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "DQRLoader(show=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements MY3jR {
        public final String eszJ2B0a;

        public AXWzg4r(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a = url;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AXWzg4r) && Intrinsics.areEqual(this.eszJ2B0a, ((AXWzg4r) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowOneTimeScannerPopup(url=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements MY3jR {
        public final String eszJ2B0a;

        public Bv3FS(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a = url;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.eszJ2B0a, ((Bv3FS) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OpenScanWebView(url=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public GU39Hcg(String qrData, String aid, String url) {
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a = qrData;
            this.aXYSYCVY = aid;
            this.eLbhX59K = url;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "OpenH5(qrData=" + this.eszJ2B0a + ", aid=" + this.aXYSYCVY + ", url=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public Gyx10a(String keyName, String qrData) {
            Intrinsics.checkNotNullParameter(keyName, "keyName");
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.eszJ2B0a = keyName;
            this.aXYSYCVY = qrData;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Gyx10a)) {
                return false;
            }
            Gyx10a gyx10a = (Gyx10a) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gyx10a.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ReturnActivityResult(keyName=" + this.eszJ2B0a + ", qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements MY3jR {
        public final String eszJ2B0a;

        public HicDZW(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a = url;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && Intrinsics.areEqual(this.eszJ2B0a, ((HicDZW) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OpenMiniApp(url=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements MY3jR {
        public final Uri aXYSYCVY;
        public final Uri eszJ2B0a;

        public JQAVH(Uri deeplink, Uri fallbackDeeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(fallbackDeeplink, "fallbackDeeplink");
            this.eszJ2B0a = deeplink;
            this.aXYSYCVY = fallbackDeeplink;
        }

        public final Uri aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY);
        }

        public final Uri eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "OpenPlayStoreDeeplink(deeplink=" + this.eszJ2B0a + ", fallbackDeeplink=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 implements MY3jR {
        public final String eszJ2B0a;

        public Jg4Z0Io9(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Jg4Z0Io9) && Intrinsics.areEqual(this.eszJ2B0a, ((Jg4Z0Io9) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowVCardErrorDialog(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public JmXmcSi(String originalUrl, String correctedUrl, String message) {
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(correctedUrl, "correctedUrl");
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = originalUrl;
            this.aXYSYCVY = correctedUrl;
            this.eLbhX59K = message;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JmXmcSi)) {
                return false;
            }
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jmXmcSi.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jmXmcSi.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "ShowOpenUrlDialog(originalUrl=" + this.eszJ2B0a + ", correctedUrl=" + this.aXYSYCVY + ", message=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public LNd998w(String str, String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            this.eszJ2B0a = str;
            this.aXYSYCVY = number;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "FireEASDeeplink(name=" + this.eszJ2B0a + ", number=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements MY3jR {
        public final Uri aXYSYCVY;
        public final Uri eszJ2B0a;

        public Lx1jI(Uri deeplink, Uri fallbackDeeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(fallbackDeeplink, "fallbackDeeplink");
            this.eszJ2B0a = deeplink;
            this.aXYSYCVY = fallbackDeeplink;
        }

        public final Uri aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Lx1jI)) {
                return false;
            }
            Lx1jI lx1jI = (Lx1jI) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY);
        }

        public final Uri eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "OpenPlayStoreUrl(deeplink=" + this.eszJ2B0a + ", fallbackDeeplink=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: renamed from: a4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0269MY3jR implements MY3jR {
        public final String aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public C0269MY3jR(String deeplink, String str, boolean z10) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = deeplink;
            this.aXYSYCVY = str;
            this.eLbhX59K = z10;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0269MY3jR)) {
                return false;
            }
            C0269MY3jR c0269MY3jR = (C0269MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0269MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0269MY3jR.aXYSYCVY) && this.eLbhX59K == c0269MY3jR.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "DQRDeeplink(deeplink=" + this.eszJ2B0a + ", qrCodeId=" + this.aXYSYCVY + ", isFromScan=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements MY3jR {
        public final String eszJ2B0a;

        public NUIvmoc(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NUIvmoc) && Intrinsics.areEqual(this.eszJ2B0a, ((NUIvmoc) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowCopyDialog(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements MY3jR {
        public final String eszJ2B0a;

        public O5Z56VT6(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof O5Z56VT6) && Intrinsics.areEqual(this.eszJ2B0a, ((O5Z56VT6) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowDQRErrorDialog(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final String eszJ2B0a;

        public RFQ3AA8(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = deeplink;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "FireDeeplink(deeplink=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements MY3jR {
        public final String aXYSYCVY;
        public final String dUI84;
        public final boolean eLbhX59K;
        public final boolean eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean oZ7qYn;
        public final boolean osx7Pl0E;
        public final long zDWsfFRp;

        public SFMiYa(boolean z10, String qrData, boolean z11, long j10, boolean z12, boolean z13, String utmMedium, boolean z14) {
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            Intrinsics.checkNotNullParameter(utmMedium, "utmMedium");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = qrData;
            this.eLbhX59K = z11;
            this.zDWsfFRp = j10;
            this.ivfTYNl = z12;
            this.osx7Pl0E = z13;
            this.dUI84 = utmMedium;
            this.oZ7qYn = z14;
        }

        public final long aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final boolean dUI84() {
            return this.osx7Pl0E;
        }

        public final String eLbhX59K() {
            return this.dUI84;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SFMiYa)) {
                return false;
            }
            SFMiYa sFMiYa = (SFMiYa) obj;
            return this.eszJ2B0a == sFMiYa.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, sFMiYa.aXYSYCVY) && this.eLbhX59K == sFMiYa.eLbhX59K && this.zDWsfFRp == sFMiYa.zDWsfFRp && this.ivfTYNl == sFMiYa.ivfTYNl && this.osx7Pl0E == sFMiYa.osx7Pl0E && Intrinsics.areEqual(this.dUI84, sFMiYa.dUI84) && this.oZ7qYn == sFMiYa.oZ7qYn;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((((((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn);
        }

        public final boolean ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean oZ7qYn() {
            return this.oZ7qYn;
        }

        public final boolean osx7Pl0E() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "OpenUPIQRScanDeeplinkActivity(isLoginRequired=" + this.eszJ2B0a + ", qrData=" + this.aXYSYCVY + ", isGalleryScan=" + this.eLbhX59K + ", tScanTime=" + this.zDWsfFRp + ", isMidScan=" + this.ivfTYNl + ", isPaytmMerchant=" + this.osx7Pl0E + ", utmMedium=" + this.dUI84 + ", isProprietaryQrScan=" + this.oZ7qYn + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements MY3jR {
        public static final U080F eszJ2B0a = new U080F();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof U080F);
        }

        public int hashCode() {
            return 1525605762;
        }

        public String toString() {
            return "QRResolved";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements MY3jR {
        public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof VI3TfJlk);
        }

        public int hashCode() {
            return -1294811944;
        }

        public String toString() {
            return "RestartScanner";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements MY3jR {
        public final Uri eszJ2B0a;

        public VVpVRy(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.eszJ2B0a = uri;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VVpVRy) && Intrinsics.areEqual(this.eszJ2B0a, ((VVpVRy) obj).eszJ2B0a);
        }

        public final Uri eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OpenSmartLink(uri=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements MY3jR {
        public final boolean aXYSYCVY;
        public final boolean dUI84;
        public final boolean eLbhX59K;
        public final boolean eszJ2B0a;
        public final Fragment ivfTYNl;
        public final boolean mTWLV;
        public final long oZ7qYn;
        public final Point[] osx7Pl0E;
        public final int q1ORKN;
        public final int qLLw0g;
        public final boolean rJCQt16;
        public final long rjljd6i;
        public final int uTIfLNK0;
        public final boolean uYRSwDm;
        public final p524r4.AAnYcst yxejkub;
        public final boolean zDWsfFRp;
        public final W3.Bv3FS zPJpxWz;

        public W7Cnq5(boolean z10, boolean z11, boolean z12, boolean z13, Fragment fragment, Point[] pointArr, boolean z14, long j10, long j11, W3.Bv3FS configState, int i10, int i11, int i12, boolean z15, p524r4.AAnYcst burstAnimSpecConfig, boolean z16, boolean z17) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(configState, "configState");
            Intrinsics.checkNotNullParameter(burstAnimSpecConfig, "burstAnimSpecConfig");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
            this.eLbhX59K = z12;
            this.zDWsfFRp = z13;
            this.ivfTYNl = fragment;
            this.osx7Pl0E = pointArr;
            this.dUI84 = z14;
            this.oZ7qYn = j10;
            this.rjljd6i = j11;
            this.zPJpxWz = configState;
            this.qLLw0g = i10;
            this.q1ORKN = i11;
            this.uTIfLNK0 = i12;
            this.uYRSwDm = z15;
            this.yxejkub = burstAnimSpecConfig;
            this.mTWLV = z16;
            this.rJCQt16 = z17;
        }

        public final long aXYSYCVY() {
            return this.rjljd6i;
        }

        public final Fragment dUI84() {
            return this.ivfTYNl;
        }

        public final boolean eLbhX59K() {
            return this.dUI84;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return this.eszJ2B0a == w7Cnq5.eszJ2B0a && this.aXYSYCVY == w7Cnq5.aXYSYCVY && this.eLbhX59K == w7Cnq5.eLbhX59K && this.zDWsfFRp == w7Cnq5.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, w7Cnq5.osx7Pl0E) && this.dUI84 == w7Cnq5.dUI84 && this.oZ7qYn == w7Cnq5.oZ7qYn && this.rjljd6i == w7Cnq5.rjljd6i && this.zPJpxWz == w7Cnq5.zPJpxWz && this.qLLw0g == w7Cnq5.qLLw0g && this.q1ORKN == w7Cnq5.q1ORKN && this.uTIfLNK0 == w7Cnq5.uTIfLNK0 && this.uYRSwDm == w7Cnq5.uYRSwDm && Intrinsics.areEqual(this.yxejkub, w7Cnq5.yxejkub) && this.mTWLV == w7Cnq5.mTWLV && this.rJCQt16 == w7Cnq5.rJCQt16;
        }

        public final boolean eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31;
            Point[] pointArr = this.osx7Pl0E;
            return ((((((((((((((((((((((iHashCode + (pointArr == null ? 0 : Arrays.hashCode(pointArr))) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + Long.hashCode(this.rjljd6i)) * 31) + this.zPJpxWz.hashCode()) * 31) + Integer.hashCode(this.qLLw0g)) * 31) + Integer.hashCode(this.q1ORKN)) * 31) + Integer.hashCode(this.uTIfLNK0)) * 31) + Boolean.hashCode(this.uYRSwDm)) * 31) + this.yxejkub.hashCode()) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16);
        }

        public final boolean ivfTYNl() {
            return this.mTWLV;
        }

        public final int oZ7qYn() {
            return this.q1ORKN;
        }

        public final Point[] osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public final long q1ORKN() {
            return this.oZ7qYn;
        }

        public final boolean qLLw0g() {
            return this.rJCQt16;
        }

        public final boolean rjljd6i() {
            return this.eLbhX59K;
        }

        public final int uTIfLNK0() {
            return this.qLLw0g;
        }

        public final boolean uYRSwDm() {
            return this.uYRSwDm;
        }

        public final boolean yxejkub() {
            return this.eszJ2B0a;
        }

        public final p524r4.AAnYcst zDWsfFRp() {
            return this.yxejkub;
        }

        public final int zPJpxWz() {
            return this.uTIfLNK0;
        }

        public String toString() {
            return "OpenEAS(isLoginRequired=" + this.eszJ2B0a + ", borderAnim=" + this.aXYSYCVY + ", qrBurstAnim=" + this.eLbhX59K + ", boundaryAnimation=" + this.zDWsfFRp + ", fragment=" + this.ivfTYNl + ", cornerPoints=" + Arrays.toString(this.osx7Pl0E) + ", boundaryToBeDrawn=" + this.dUI84 + ", revealSpeed=" + this.oZ7qYn + DxFIWmn.aZyeFqMgGKtx + this.rjljd6i + ", configState=" + this.zPJpxWz + ", scatterLottieAnimation=" + this.qLLw0g + ", preScatterLottieAnimation=" + this.q1ORKN + ", qrResource=" + this.uTIfLNK0 + ", vpaMatchesRegex=" + this.uYRSwDm + ", burstAnimSpecConfig=" + this.yxejkub + ", canPlayLottieAnimation=" + this.mTWLV + ", qrScaleAnimation=" + this.rJCQt16 + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements MY3jR {
        public final Uri eszJ2B0a;

        public XbU7b(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.eszJ2B0a = uri;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final Uri eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OpenActivityView(uri=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements MY3jR {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public N1vNRFSd(String deeplink, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = deeplink;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && this.eLbhX59K == n1vNRFSd.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "HandlePaytmDeeplink(deeplink=" + this.eszJ2B0a + ", isGalleryScan=" + this.aXYSYCVY + ", restartScannerOnFallback=" + this.eLbhX59K + ")";
        }

        public /* synthetic */ N1vNRFSd(String str, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z10, (i10 & 4) != 0 ? false : z11);
        }
    }
}
