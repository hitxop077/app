package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends Fragment {
    public Handler njNibPNp = new Handler(Looper.getMainLooper());
    public BiometricViewModel vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.vo5p9AUA.vY04b().onAuthenticationFailed();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS {
        public static Intent eszJ2B0a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements RNKsLmd {
        public GU39Hcg() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                RFQ3AA8.this.k1LND7E1(1);
                RFQ3AA8.this.dismiss();
                RFQ3AA8.this.vo5p9AUA.o8XBpFs(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Gyx10a implements Runnable {
        public final WeakReference njNibPNp;

        public Gyx10a(RFQ3AA8 rfq3aa8) {
            this.njNibPNp = new WeakReference(rfq3aa8);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.get() != null) {
                ((RFQ3AA8) this.njNibPNp.get()).dtqdTx();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Runnable {
        public HicDZW() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.vo5p9AUA.zqwV0(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements Runnable {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CharSequence vo5p9AUA;

        public JQAVH(int i10, CharSequence charSequence) {
            this.njNibPNp = i10;
            this.vo5p9AUA = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.cHqesYC(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements RNKsLmd {
        public LNd998w() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(h2jhy0.MY3jR mY3jR) {
            if (mY3jR != null) {
                RFQ3AA8.this.eKMa02P(mY3jR.aXYSYCVY(), mY3jR.eLbhX59K());
                RFQ3AA8.this.vo5p9AUA.hOufK(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements Runnable {
        public final /* synthetic */ androidx.biometric.N1vNRFSd.AAnYcst njNibPNp;

        public Lx1jI(androidx.biometric.N1vNRFSd.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.vo5p9AUA.vY04b().onAuthenticationSucceeded(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CharSequence vo5p9AUA;

        public MY3jR(int i10, CharSequence charSequence) {
            this.njNibPNp = i10;
            this.vo5p9AUA = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.vo5p9AUA.vY04b().onAuthenticationError(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements RNKsLmd {
        public N1vNRFSd() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            if (charSequence != null) {
                RFQ3AA8.this.awwDYus(charSequence);
                RFQ3AA8.this.vo5p9AUA.hOufK(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class NUIvmoc implements Runnable {
        public final WeakReference njNibPNp;

        public NUIvmoc(BiometricViewModel biometricViewModel) {
            this.njNibPNp = new WeakReference(biometricViewModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.get() != null) {
                ((BiometricViewModel) this.njNibPNp.get()).uGNMI(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class O5Z56VT6 implements Runnable {
        public final WeakReference njNibPNp;

        public O5Z56VT6(BiometricViewModel biometricViewModel) {
            this.njNibPNp = new WeakReference(biometricViewModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.get() != null) {
                ((BiometricViewModel) this.njNibPNp.get()).mbqfW(false);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0294RFQ3AA8 implements RNKsLmd {
        public C0294RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(androidx.biometric.N1vNRFSd.AAnYcst aAnYcst) {
            if (aAnYcst != null) {
                RFQ3AA8.this.sxFvHXY(aAnYcst);
                RFQ3AA8.this.vo5p9AUA.nTsRtF9(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa {
        public static void aXYSYCVY(BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }

        public static void eszJ2B0a(BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F {
        public static void eszJ2B0a(BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk implements Executor {
        public final Handler njNibPNp = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.njNibPNp.post(runnable);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy {
        public static void aXYSYCVY(BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        public static void dUI84(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        public static BiometricPrompt eLbhX59K(BiometricPrompt.Builder builder) {
            return builder.build();
        }

        public static void eszJ2B0a(BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        public static void ivfTYNl(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        public static void oZ7qYn(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }

        public static void osx7Pl0E(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        public static BiometricPrompt.Builder zDWsfFRp(Context context) {
            return new BiometricPrompt.Builder(context);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements RNKsLmd {
        public W7Cnq5() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                if (RFQ3AA8.this.zQo6G()) {
                    RFQ3AA8.this.xdu68();
                } else {
                    RFQ3AA8.this.eYV4OT();
                }
                RFQ3AA8.this.vo5p9AUA.aJzbOa5L(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements RNKsLmd {
        public XbU7b() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                RFQ3AA8.this.nZA6mbkU();
                RFQ3AA8.this.vo5p9AUA.m8rcW6(false);
            }
        }
    }

    public static RFQ3AA8 kizXFy() {
        return new RFQ3AA8();
    }

    public static int mEx3H(l5dlw2mg.MY3jR mY3jR) {
        if (mY3jR.osx7Pl0E()) {
            return !mY3jR.ivfTYNl() ? 11 : 0;
        }
        return 12;
    }

    private boolean oBgel() {
        FragmentActivity activity = getActivity();
        return activity != null && activity.isChangingConfigurations();
    }

    public void awwDYus(CharSequence charSequence) {
        if (yhZm6()) {
            l67YuttP(charSequence);
        }
    }

    public final void bPMWP() {
        if (this.vo5p9AUA.xaBTL6e()) {
            this.vo5p9AUA.i8UtiT().execute(new AAnYcst());
        }
    }

    public void cHqesYC(int i10, CharSequence charSequence) {
        y2LsG(i10, charSequence);
        dismiss();
    }

    public void catQJwg(BiometricPrompt biometricPrompt, Context context) {
        BiometricPrompt.CryptoObject cryptoObjectZDWsfFRp = androidx.biometric.XbU7b.zDWsfFRp(this.vo5p9AUA.vZ7b2());
        CancellationSignal cancellationSignalAXYSYCVY = this.vo5p9AUA.ueK9oLv().aXYSYCVY();
        VI3TfJlk vI3TfJlk = new VI3TfJlk();
        BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallbackEszJ2B0a = this.vo5p9AUA.q621agW().eszJ2B0a();
        try {
            if (cryptoObjectZDWsfFRp == null) {
                VVpVRy.aXYSYCVY(biometricPrompt, cancellationSignalAXYSYCVY, vI3TfJlk, biometricPrompt$AuthenticationCallbackEszJ2B0a);
            } else {
                VVpVRy.eszJ2B0a(biometricPrompt, cryptoObjectZDWsfFRp, cancellationSignalAXYSYCVY, vI3TfJlk, biometricPrompt$AuthenticationCallbackEszJ2B0a);
            }
        } catch (NullPointerException unused) {
            cHqesYC(1, context != null ? context.getString(h2jhy0.SFMiYa.default_error_msg) : "");
        }
    }

    public void dismiss() {
        this.vo5p9AUA.ytuWpJ(false);
        wPmIc();
        if (!this.vo5p9AUA.lLajV96G() && isAdded()) {
            getParentFragmentManager().rtsRj().rtsRj(this).qLLw0g();
        }
        Context context = getContext();
        if (context == null || !h2jhy0.RFQ3AA8.ivfTYNl(context, Build.MODEL)) {
            return;
        }
        this.vo5p9AUA.uGNMI(true);
        this.njNibPNp.postDelayed(new NUIvmoc(this.vo5p9AUA), 600L);
    }

    public void dtqdTx() {
        if (this.vo5p9AUA.aaT6EaG() || getContext() == null) {
            return;
        }
        this.vo5p9AUA.ytuWpJ(true);
        this.vo5p9AUA.rJZoEBN(true);
        if (yhZm6()) {
            verQq();
        } else {
            oTNo2();
        }
    }

    public final int dxmdhl6() {
        Context context = getContext();
        return (context == null || !h2jhy0.RFQ3AA8.osx7Pl0E(context, Build.MODEL)) ? 2000 : 0;
    }

    public void eKMa02P(int i10, CharSequence charSequence) {
        if (!h2jhy0.LNd998w.aXYSYCVY(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && h2jhy0.LNd998w.eLbhX59K(i10) && context != null && h2jhy0.XbU7b.aXYSYCVY(context) && androidx.biometric.AAnYcst.eLbhX59K(this.vo5p9AUA.hdY4U1I())) {
            ncaY0ovd();
            return;
        }
        if (!yhZm6()) {
            if (charSequence == null) {
                charSequence = getString(h2jhy0.SFMiYa.default_error_msg) + " " + i10;
            }
            cHqesYC(i10, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = h2jhy0.LNd998w.eszJ2B0a(getContext(), i10);
        }
        if (i10 == 5) {
            int iN40GqHTQ = this.vo5p9AUA.n40GqHTQ();
            if (iN40GqHTQ == 0 || iN40GqHTQ == 3) {
                y2LsG(i10, charSequence);
            }
            dismiss();
            return;
        }
        if (this.vo5p9AUA.rOicYIrx()) {
            cHqesYC(i10, charSequence);
        } else {
            l67YuttP(charSequence);
            this.njNibPNp.postDelayed(new JQAVH(i10, charSequence), dxmdhl6());
        }
        this.vo5p9AUA.zqwV0(true);
    }

    public void eYV4OT() {
        CharSequence charSequenceMO2eijT = this.vo5p9AUA.mO2eijT();
        if (charSequenceMO2eijT == null) {
            charSequenceMO2eijT = getString(h2jhy0.SFMiYa.default_error_msg);
        }
        cHqesYC(13, charSequenceMO2eijT);
        k1LND7E1(2);
    }

    public void ekiPo(androidx.biometric.N1vNRFSd.LNd998w lNd998w, androidx.biometric.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.vo5p9AUA.mpAwBV(lNd998w);
        int iAXYSYCVY = androidx.biometric.AAnYcst.aXYSYCVY(lNd998w, rfq3aa8);
        if (Build.VERSION.SDK_INT < 30 && iAXYSYCVY == 15 && rfq3aa8 == null) {
            this.vo5p9AUA.eeGvX4e(androidx.biometric.XbU7b.eszJ2B0a());
        } else {
            this.vo5p9AUA.eeGvX4e(rfq3aa8);
        }
        if (zQo6G()) {
            this.vo5p9AUA.ygu2r(getString(h2jhy0.SFMiYa.confirm_device_credential_password));
        } else {
            this.vo5p9AUA.ygu2r(null);
        }
        if (zQo6G() && androidx.biometric.LNd998w.oZ7qYn(activity).aXYSYCVY(255) != 0) {
            this.vo5p9AUA.rJZoEBN(true);
            ncaY0ovd();
        } else if (this.vo5p9AUA.lRish()) {
            this.njNibPNp.postDelayed(new Gyx10a(this), 600L);
        } else {
            dtqdTx();
        }
    }

    public void fNlKEW8(l5dlw2mg.MY3jR mY3jR, Context context) {
        try {
            mY3jR.aXYSYCVY(androidx.biometric.XbU7b.ivfTYNl(this.vo5p9AUA.vZ7b2()), 0, this.vo5p9AUA.ueK9oLv().eLbhX59K(), this.vo5p9AUA.q621agW().aXYSYCVY(), null);
        } catch (NullPointerException unused) {
            cHqesYC(1, h2jhy0.LNd998w.eszJ2B0a(context, 1));
        }
    }

    public void k1LND7E1(int i10) {
        if (i10 == 3 || !this.vo5p9AUA.dQccS3()) {
            if (yhZm6()) {
                this.vo5p9AUA.gUh8W(i10);
                if (i10 == 1) {
                    y2LsG(10, h2jhy0.LNd998w.eszJ2B0a(getContext(), 10));
                }
            }
            this.vo5p9AUA.ueK9oLv().eszJ2B0a();
        }
    }

    public final void k5jtefQd(androidx.biometric.N1vNRFSd.AAnYcst aAnYcst) {
        if (this.vo5p9AUA.xaBTL6e()) {
            this.vo5p9AUA.rJZoEBN(false);
            this.vo5p9AUA.i8UtiT().execute(new Lx1jI(aAnYcst));
        }
    }

    public final void l67YuttP(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(h2jhy0.SFMiYa.default_error_msg);
        }
        this.vo5p9AUA.mnnFu(2);
        this.vo5p9AUA.jcL6PiUV(charSequence);
    }

    public final void lF33E() {
        if (getActivity() == null) {
            return;
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) new KpPYc30(getActivity()).eszJ2B0a(BiometricViewModel.class);
        this.vo5p9AUA = biometricViewModel;
        biometricViewModel.pRC4y().observe(this, new C0294RFQ3AA8());
        this.vo5p9AUA.wsnPLH().observe(this, new LNd998w());
        this.vo5p9AUA.mdZSo().observe(this, new N1vNRFSd());
        this.vo5p9AUA.fxjjp3L().observe(this, new XbU7b());
        this.vo5p9AUA.rGuJugJ().observe(this, new W7Cnq5());
        this.vo5p9AUA.vtWRdB6().observe(this, new GU39Hcg());
    }

    public void nZA6mbkU() {
        if (yhZm6()) {
            l67YuttP(getString(h2jhy0.SFMiYa.fingerprint_not_recognized));
        }
        bPMWP();
    }

    public final void ncaY0ovd() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        KeyguardManager keyguardManagerEszJ2B0a = h2jhy0.XbU7b.eszJ2B0a(activity);
        if (keyguardManagerEszJ2B0a == null) {
            cHqesYC(12, getString(h2jhy0.SFMiYa.generic_error_no_keyguard));
            return;
        }
        CharSequence charSequenceZY0gbzI = this.vo5p9AUA.zY0gbzI();
        CharSequence charSequenceKHUok5hr = this.vo5p9AUA.kHUok5hr();
        CharSequence charSequenceHk3cm = this.vo5p9AUA.hk3cm();
        if (charSequenceKHUok5hr == null) {
            charSequenceKHUok5hr = charSequenceHk3cm;
        }
        Intent intentEszJ2B0a = Bv3FS.eszJ2B0a(keyguardManagerEszJ2B0a, charSequenceZY0gbzI, charSequenceKHUok5hr);
        if (intentEszJ2B0a == null) {
            cHqesYC(14, getString(h2jhy0.SFMiYa.generic_error_no_device_credential));
            return;
        }
        this.vo5p9AUA.kwniG(true);
        if (yhZm6()) {
            wPmIc();
        }
        intentEszJ2B0a.setFlags(134742016);
        startActivityForResult(intentEszJ2B0a, 1);
    }

    public final void oTNo2() {
        BiometricPrompt.Builder builderZDWsfFRp = VVpVRy.zDWsfFRp(requireContext().getApplicationContext());
        CharSequence charSequenceZY0gbzI = this.vo5p9AUA.zY0gbzI();
        CharSequence charSequenceKHUok5hr = this.vo5p9AUA.kHUok5hr();
        CharSequence charSequenceHk3cm = this.vo5p9AUA.hk3cm();
        if (charSequenceZY0gbzI != null) {
            VVpVRy.oZ7qYn(builderZDWsfFRp, charSequenceZY0gbzI);
        }
        if (charSequenceKHUok5hr != null) {
            VVpVRy.dUI84(builderZDWsfFRp, charSequenceKHUok5hr);
        }
        if (charSequenceHk3cm != null) {
            VVpVRy.ivfTYNl(builderZDWsfFRp, charSequenceHk3cm);
        }
        CharSequence charSequenceMO2eijT = this.vo5p9AUA.mO2eijT();
        if (!TextUtils.isEmpty(charSequenceMO2eijT)) {
            VVpVRy.osx7Pl0E(builderZDWsfFRp, charSequenceMO2eijT, this.vo5p9AUA.i8UtiT(), this.vo5p9AUA.znIff());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            SFMiYa.eszJ2B0a(builderZDWsfFRp, this.vo5p9AUA.lAA5v0F());
        }
        int iHdY4U1I = this.vo5p9AUA.hdY4U1I();
        if (i10 >= 30) {
            U080F.eszJ2B0a(builderZDWsfFRp, iHdY4U1I);
        } else if (i10 >= 29) {
            SFMiYa.aXYSYCVY(builderZDWsfFRp, androidx.biometric.AAnYcst.eLbhX59K(iHdY4U1I));
        }
        catQJwg(VVpVRy.eLbhX59K(builderZDWsfFRp), getContext());
    }

    public final void oXxpXY(int i10) {
        if (i10 == -1) {
            rVUZ0kT(new androidx.biometric.N1vNRFSd.AAnYcst(null, 1));
        } else {
            cHqesYC(10, getString(h2jhy0.SFMiYa.generic_error_user_canceled));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.vo5p9AUA.kwniG(false);
            oXxpXY(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lF33E();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && androidx.biometric.AAnYcst.eLbhX59K(this.vo5p9AUA.hdY4U1I())) {
            this.vo5p9AUA.mbqfW(true);
            this.njNibPNp.postDelayed(new O5Z56VT6(this.vo5p9AUA), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.vo5p9AUA.lLajV96G() || oBgel()) {
            return;
        }
        k1LND7E1(0);
    }

    public final void rVUZ0kT(androidx.biometric.N1vNRFSd.AAnYcst aAnYcst) {
        k5jtefQd(aAnYcst);
        dismiss();
    }

    public void sxFvHXY(androidx.biometric.N1vNRFSd.AAnYcst aAnYcst) {
        rVUZ0kT(aAnYcst);
    }

    public final boolean tGEOvI2() {
        return Build.VERSION.SDK_INT == 28 && !h2jhy0.W7Cnq5.eszJ2B0a(getContext());
    }

    public final void verQq() {
        Context applicationContext = requireContext().getApplicationContext();
        l5dlw2mg.MY3jR mY3jRELbhX59K = l5dlw2mg.MY3jR.eLbhX59K(applicationContext);
        int iMEx3H = mEx3H(mY3jRELbhX59K);
        if (iMEx3H != 0) {
            cHqesYC(iMEx3H, h2jhy0.LNd998w.eszJ2B0a(applicationContext, iMEx3H));
            return;
        }
        if (isAdded()) {
            this.vo5p9AUA.zqwV0(true);
            if (!h2jhy0.RFQ3AA8.osx7Pl0E(applicationContext, Build.MODEL)) {
                this.njNibPNp.postDelayed(new HicDZW(), 500L);
                h2jhy0.N1vNRFSd.lF33E().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.vo5p9AUA.gUh8W(0);
            fNlKEW8(mY3jRELbhX59K, applicationContext);
        }
    }

    public final void wPmIc() {
        this.vo5p9AUA.ytuWpJ(false);
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            h2jhy0.N1vNRFSd n1vNRFSd = (h2jhy0.N1vNRFSd) parentFragmentManager.iQPti("androidx.biometric.FingerprintDialogFragment");
            if (n1vNRFSd != null) {
                if (n1vNRFSd.isAdded()) {
                    n1vNRFSd.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.rtsRj().rtsRj(n1vNRFSd).qLLw0g();
                }
            }
        }
    }

    public void xdu68() {
        ncaY0ovd();
    }

    public final void y2LsG(int i10, CharSequence charSequence) {
        if (!this.vo5p9AUA.lLajV96G() && this.vo5p9AUA.xaBTL6e()) {
            this.vo5p9AUA.rJZoEBN(false);
            this.vo5p9AUA.i8UtiT().execute(new MY3jR(i10, charSequence));
        }
    }

    public final boolean yhZm6() {
        return Build.VERSION.SDK_INT < 28 || zECWbFJ() || tGEOvI2();
    }

    public final boolean zECWbFJ() {
        FragmentActivity activity = getActivity();
        return (activity == null || this.vo5p9AUA.vZ7b2() == null || !h2jhy0.RFQ3AA8.dUI84(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    public boolean zQo6G() {
        return Build.VERSION.SDK_INT <= 28 && androidx.biometric.AAnYcst.eLbhX59K(this.vo5p9AUA.hdY4U1I());
    }
}
