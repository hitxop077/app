package l5dlw2mg;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static FingerprintManager.CryptoObject aXYSYCVY(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager.CryptoObject dUI84(N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd == null) {
                return null;
            }
            if (n1vNRFSd.eszJ2B0a() != null) {
                return new FingerprintManager.CryptoObject(n1vNRFSd.eszJ2B0a());
            }
            if (n1vNRFSd.eLbhX59K() != null) {
                return new FingerprintManager.CryptoObject(n1vNRFSd.eLbhX59K());
            }
            if (n1vNRFSd.aXYSYCVY() != null) {
                return new FingerprintManager.CryptoObject(n1vNRFSd.aXYSYCVY());
            }
            return null;
        }

        public static FingerprintManager eLbhX59K(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        public static void eszJ2B0a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        public static boolean ivfTYNl(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static N1vNRFSd osx7Pl0E(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new N1vNRFSd(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new N1vNRFSd(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new N1vNRFSd(cryptoObject.getMac());
            }
            return null;
        }

        public static boolean zDWsfFRp(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final N1vNRFSd eszJ2B0a;

        public LNd998w(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
        }

        public N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: renamed from: l5dlw2mg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1539MY3jR extends FingerprintManager.AuthenticationCallback {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public C1539MY3jR(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.eszJ2B0a.eszJ2B0a(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.eszJ2B0a.aXYSYCVY();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.eszJ2B0a.eLbhX59K(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.eszJ2B0a.zDWsfFRp(new LNd998w(MY3jR.dUI84(AAnYcst.aXYSYCVY(authenticationResult))));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public abstract void aXYSYCVY();

        public abstract void eLbhX59K(int i10, CharSequence charSequence);

        public abstract void eszJ2B0a(int i10, CharSequence charSequence);

        public abstract void zDWsfFRp(LNd998w lNd998w);
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }

    public static N1vNRFSd dUI84(FingerprintManager.CryptoObject cryptoObject) {
        return AAnYcst.osx7Pl0E(cryptoObject);
    }

    public static MY3jR eLbhX59K(Context context) {
        return new MY3jR(context);
    }

    public static FingerprintManager.AuthenticationCallback oZ7qYn(RFQ3AA8 rfq3aa8) {
        return new C1539MY3jR(rfq3aa8);
    }

    public static FingerprintManager.CryptoObject rjljd6i(N1vNRFSd n1vNRFSd) {
        return AAnYcst.dUI84(n1vNRFSd);
    }

    public static FingerprintManager zDWsfFRp(Context context) {
        return AAnYcst.eLbhX59K(context);
    }

    public void aXYSYCVY(N1vNRFSd n1vNRFSd, int i10, p4g65ppv.N1vNRFSd n1vNRFSd2, RFQ3AA8 rfq3aa8, Handler handler) {
        eszJ2B0a(n1vNRFSd, i10, n1vNRFSd2 != null ? (CancellationSignal) n1vNRFSd2.aXYSYCVY() : null, rfq3aa8, handler);
    }

    public void eszJ2B0a(N1vNRFSd n1vNRFSd, int i10, CancellationSignal cancellationSignal, RFQ3AA8 rfq3aa8, Handler handler) {
        FingerprintManager fingerprintManagerZDWsfFRp = zDWsfFRp(this.eszJ2B0a);
        if (fingerprintManagerZDWsfFRp != null) {
            AAnYcst.eszJ2B0a(fingerprintManagerZDWsfFRp, rjljd6i(n1vNRFSd), cancellationSignal, i10, oZ7qYn(rfq3aa8), handler);
        }
    }

    public boolean ivfTYNl() {
        FingerprintManager fingerprintManagerZDWsfFRp = zDWsfFRp(this.eszJ2B0a);
        return fingerprintManagerZDWsfFRp != null && AAnYcst.zDWsfFRp(fingerprintManagerZDWsfFRp);
    }

    public boolean osx7Pl0E() {
        FingerprintManager fingerprintManagerZDWsfFRp = zDWsfFRp(this.eszJ2B0a);
        return fingerprintManagerZDWsfFRp != null && AAnYcst.ivfTYNl(fingerprintManagerZDWsfFRp);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public final Cipher aXYSYCVY;
        public final Mac eLbhX59K;
        public final Signature eszJ2B0a;

        public N1vNRFSd(Signature signature) {
            this.eszJ2B0a = signature;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
        }

        public Mac aXYSYCVY() {
            return this.eLbhX59K;
        }

        public Signature eLbhX59K() {
            return this.eszJ2B0a;
        }

        public Cipher eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public N1vNRFSd(Cipher cipher) {
            this.aXYSYCVY = cipher;
            this.eszJ2B0a = null;
            this.eLbhX59K = null;
        }

        public N1vNRFSd(Mac mac) {
            this.eLbhX59K = mac;
            this.aXYSYCVY = null;
            this.eszJ2B0a = null;
        }
    }
}
