package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public l5dlw2mg.MY3jR.RFQ3AA8 aXYSYCVY;
    public final LNd998w eLbhX59K;
    public BiometricPrompt$AuthenticationCallback eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public abstract void aXYSYCVY();

        public abstract void eLbhX59K(CharSequence charSequence);

        public abstract void eszJ2B0a(int i10, CharSequence charSequence);

        public abstract void zDWsfFRp(N1vNRFSd.AAnYcst aAnYcst);
    }

    /* JADX INFO: renamed from: androidx.biometric.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0292MY3jR extends l5dlw2mg.MY3jR.RFQ3AA8 {
        public C0292MY3jR() {
        }

        @Override // l5dlw2mg.MY3jR.RFQ3AA8
        public void aXYSYCVY() {
            MY3jR.this.eLbhX59K.aXYSYCVY();
        }

        @Override // l5dlw2mg.MY3jR.RFQ3AA8
        public void eLbhX59K(int i10, CharSequence charSequence) {
            MY3jR.this.eLbhX59K.eLbhX59K(charSequence);
        }

        @Override // l5dlw2mg.MY3jR.RFQ3AA8
        public void eszJ2B0a(int i10, CharSequence charSequence) {
            MY3jR.this.eLbhX59K.eszJ2B0a(i10, charSequence);
        }

        @Override // l5dlw2mg.MY3jR.RFQ3AA8
        public void zDWsfFRp(l5dlw2mg.MY3jR.LNd998w lNd998w) {
            MY3jR.this.eLbhX59K.zDWsfFRp(new N1vNRFSd.AAnYcst(lNd998w != null ? XbU7b.eLbhX59K(lNd998w.eszJ2B0a()) : null, 2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static int eszJ2B0a(BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    public MY3jR(LNd998w lNd998w) {
        this.eLbhX59K = lNd998w;
    }

    public l5dlw2mg.MY3jR.RFQ3AA8 aXYSYCVY() {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new C0292MY3jR();
        }
        return this.aXYSYCVY;
    }

    public BiometricPrompt$AuthenticationCallback eszJ2B0a() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = AAnYcst.eszJ2B0a(this.eLbhX59K);
        }
        return this.eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static BiometricPrompt$AuthenticationCallback eszJ2B0a(LNd998w lNd998w) {
            return new C0291MY3jR(lNd998w);
        }

        /* JADX INFO: renamed from: androidx.biometric.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0291MY3jR extends BiometricPrompt$AuthenticationCallback {
            public final /* synthetic */ LNd998w eszJ2B0a;

            public C0291MY3jR(LNd998w lNd998w) {
                this.eszJ2B0a = lNd998w;
            }

            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.eszJ2B0a.eszJ2B0a(i10, charSequence);
            }

            public void onAuthenticationFailed() {
                this.eszJ2B0a.aXYSYCVY();
            }

            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                N1vNRFSd.RFQ3AA8 rfq3aa8AXYSYCVY = authenticationResult != null ? XbU7b.aXYSYCVY(authenticationResult.getCryptoObject()) : null;
                int i10 = Build.VERSION.SDK_INT;
                int iEszJ2B0a = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        iEszJ2B0a = RFQ3AA8.eszJ2B0a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    iEszJ2B0a = 2;
                }
                this.eszJ2B0a.zDWsfFRp(new N1vNRFSd.AAnYcst(rfq3aa8AXYSYCVY, iEszJ2B0a));
            }

            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }
        }
    }
}
