package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.VI3TfJlk;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd {
    public FragmentManager eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public final RFQ3AA8 eszJ2B0a;

        public AAnYcst(RFQ3AA8 rfq3aa8, int i10) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = i10;
        }

        public RFQ3AA8 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final CharSequence aXYSYCVY;
        public final int dUI84;
        public final CharSequence eLbhX59K;
        public final CharSequence eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean osx7Pl0E;
        public final CharSequence zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public CharSequence eszJ2B0a = null;
            public CharSequence aXYSYCVY = null;
            public CharSequence eLbhX59K = null;
            public CharSequence zDWsfFRp = null;
            public boolean ivfTYNl = true;
            public boolean osx7Pl0E = false;
            public int dUI84 = 0;

            public MY3jR aXYSYCVY(int i10) {
                this.dUI84 = i10;
                return this;
            }

            public MY3jR dUI84(CharSequence charSequence) {
                this.eszJ2B0a = charSequence;
                return this;
            }

            public MY3jR eLbhX59K(boolean z10) {
                this.ivfTYNl = z10;
                return this;
            }

            public LNd998w eszJ2B0a() {
                if (TextUtils.isEmpty(this.eszJ2B0a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.AAnYcst.ivfTYNl(this.dUI84)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.AAnYcst.eszJ2B0a(this.dUI84));
                }
                int i10 = this.dUI84;
                boolean zELbhX59K = i10 != 0 ? androidx.biometric.AAnYcst.eLbhX59K(i10) : this.osx7Pl0E;
                if (TextUtils.isEmpty(this.zDWsfFRp) && !zELbhX59K) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.zDWsfFRp) || !zELbhX59K) {
                    return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public MY3jR ivfTYNl(CharSequence charSequence) {
                this.zDWsfFRp = charSequence;
                return this;
            }

            public MY3jR osx7Pl0E(CharSequence charSequence) {
                this.aXYSYCVY = charSequence;
                return this;
            }

            public MY3jR zDWsfFRp(CharSequence charSequence) {
                this.eLbhX59K = charSequence;
                return this;
            }
        }

        public LNd998w(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.eszJ2B0a = charSequence;
            this.aXYSYCVY = charSequence2;
            this.eLbhX59K = charSequence3;
            this.zDWsfFRp = charSequence4;
            this.ivfTYNl = z10;
            this.osx7Pl0E = z11;
            this.dUI84 = i10;
        }

        public CharSequence aXYSYCVY() {
            return this.eLbhX59K;
        }

        public boolean dUI84() {
            return this.osx7Pl0E;
        }

        public CharSequence eLbhX59K() {
            CharSequence charSequence = this.zDWsfFRp;
            return charSequence != null ? charSequence : "";
        }

        public int eszJ2B0a() {
            return this.dUI84;
        }

        public CharSequence ivfTYNl() {
            return this.eszJ2B0a;
        }

        public boolean osx7Pl0E() {
            return this.ivfTYNl;
        }

        public CharSequence zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0293N1vNRFSd implements LksRT6 {
        public final WeakReference njNibPNp;

        public C0293N1vNRFSd(BiometricViewModel biometricViewModel) {
            this.njNibPNp = new WeakReference(biometricViewModel);
        }

        @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
        public void resetCallback() {
            if (this.njNibPNp.get() != null) {
                ((BiometricViewModel) this.njNibPNp.get()).cS1hSU();
            }
        }
    }

    public N1vNRFSd(FragmentActivity fragmentActivity, Executor executor, MY3jR mY3jR) {
        if (fragmentActivity == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (mY3jR == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        rjljd6i(fragmentActivity.getSupportFragmentManager(), oZ7qYn(fragmentActivity), executor, mY3jR);
    }

    public static androidx.biometric.RFQ3AA8 dUI84(FragmentManager fragmentManager) {
        androidx.biometric.RFQ3AA8 rfq3aa8Osx7Pl0E = osx7Pl0E(fragmentManager);
        if (rfq3aa8Osx7Pl0E != null) {
            return rfq3aa8Osx7Pl0E;
        }
        androidx.biometric.RFQ3AA8 rfq3aa8KizXFy = androidx.biometric.RFQ3AA8.kizXFy();
        fragmentManager.rtsRj().ivfTYNl(rfq3aa8KizXFy, "androidx.biometric.BiometricFragment").qLLw0g();
        fragmentManager.qCP0O();
        return rfq3aa8KizXFy;
    }

    public static void eszJ2B0a(Fragment fragment, BiometricViewModel biometricViewModel) {
        if (biometricViewModel != null) {
            fragment.getLifecycle().eszJ2B0a(new C0293N1vNRFSd(biometricViewModel));
        }
    }

    public static BiometricViewModel oZ7qYn(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (BiometricViewModel) new KpPYc30(fragmentActivity).eszJ2B0a(BiometricViewModel.class);
        }
        return null;
    }

    public static androidx.biometric.RFQ3AA8 osx7Pl0E(FragmentManager fragmentManager) {
        return (androidx.biometric.RFQ3AA8) fragmentManager.iQPti("androidx.biometric.BiometricFragment");
    }

    public void aXYSYCVY(LNd998w lNd998w) {
        if (lNd998w == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        zDWsfFRp(lNd998w, null);
    }

    public void eLbhX59K(LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
        if (lNd998w == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        if (rfq3aa8 == null) {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
        int iAXYSYCVY = androidx.biometric.AAnYcst.aXYSYCVY(lNd998w, rfq3aa8);
        if (androidx.biometric.AAnYcst.osx7Pl0E(iAXYSYCVY)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        if (Build.VERSION.SDK_INT < 30 && androidx.biometric.AAnYcst.eLbhX59K(iAXYSYCVY)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
        }
        zDWsfFRp(lNd998w, rfq3aa8);
    }

    public void ivfTYNl() {
        androidx.biometric.RFQ3AA8 rfq3aa8Osx7Pl0E;
        FragmentManager fragmentManager = this.eszJ2B0a;
        if (fragmentManager == null || (rfq3aa8Osx7Pl0E = osx7Pl0E(fragmentManager)) == null) {
            return;
        }
        rfq3aa8Osx7Pl0E.k1LND7E1(3);
    }

    public final void rjljd6i(FragmentManager fragmentManager, BiometricViewModel biometricViewModel, Executor executor, MY3jR mY3jR) {
        this.eszJ2B0a = fragmentManager;
        if (biometricViewModel != null) {
            if (executor != null) {
                biometricViewModel.eGN7m5(executor);
            }
            biometricViewModel.kYt7w(mY3jR);
        }
    }

    public final void zDWsfFRp(LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
        FragmentManager fragmentManager = this.eszJ2B0a;
        if (fragmentManager == null || fragmentManager.ixFdeR()) {
            return;
        }
        dUI84(this.eszJ2B0a).ekiPo(lNd998w, rfq3aa8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final Cipher aXYSYCVY;
        public final Mac eLbhX59K;
        public final Signature eszJ2B0a;
        public final IdentityCredential zDWsfFRp;

        public RFQ3AA8(Signature signature) {
            this.eszJ2B0a = signature;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
        }

        public IdentityCredential aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public Mac eLbhX59K() {
            return this.eLbhX59K;
        }

        public Cipher eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public Signature zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public RFQ3AA8(Cipher cipher) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = cipher;
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
        }

        public RFQ3AA8(Mac mac) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = mac;
            this.zDWsfFRp = null;
        }

        public RFQ3AA8(IdentityCredential identityCredential) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = identityCredential;
        }
    }

    public N1vNRFSd(Fragment fragment, Executor executor, MY3jR mY3jR) {
        if (fragment == null) {
            throw new IllegalArgumentException("Fragment must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (mY3jR != null) {
            FragmentActivity activity = fragment.getActivity();
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            BiometricViewModel biometricViewModelOZ7qYn = oZ7qYn(activity);
            eszJ2B0a(fragment, biometricViewModelOZ7qYn);
            rjljd6i(childFragmentManager, biometricViewModelOZ7qYn, executor, mY3jR);
            return;
        }
        throw new IllegalArgumentException("AuthenticationCallback must not be null.");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public void onAuthenticationFailed() {
        }

        public void onAuthenticationSucceeded(AAnYcst aAnYcst) {
        }

        public void onAuthenticationError(int i10, CharSequence charSequence) {
        }
    }
}
