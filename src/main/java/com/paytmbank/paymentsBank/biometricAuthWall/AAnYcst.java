package com.paytmbank.paymentsBank.biometricAuthWall;

import G8.FtzTzIH2;
import G8.YcaGN;
import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.text.TextUtils;
import android.util.Base64;
import androidx.biometric.N1vNRFSd;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final C1276AAnYcst rjljd6i = new C1276AAnYcst(null);
    public N1vNRFSd.LNd998w aXYSYCVY;
    public KeyGenerator dUI84;
    public Cipher eLbhX59K;
    public MY3jR eszJ2B0a;
    public N1vNRFSd ivfTYNl;
    public Cipher oZ7qYn;
    public KeyStore osx7Pl0E;
    public N1vNRFSd zDWsfFRp;

    /* JADX INFO: renamed from: com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1276AAnYcst {
        public /* synthetic */ C1276AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd.LNd998w eszJ2B0a(String title, String subTitle, String desc, String negativeBtnText) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(negativeBtnText, "negativeBtnText");
            N1vNRFSd.LNd998w.MY3jR mY3jR = new N1vNRFSd.LNd998w.MY3jR();
            if (TextUtils.isEmpty(title)) {
                Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                title = applicationContext != null ? applicationContext.getString(YcaGN.pb_finger_print_login_header) : null;
                Intrinsics.checkNotNull(title);
            }
            N1vNRFSd.LNd998w.MY3jR mY3jRELbhX59K = mY3jR.dUI84(title).zDWsfFRp(desc).eLbhX59K(false);
            if (TextUtils.isEmpty(negativeBtnText)) {
                Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
                negativeBtnText = applicationContext2 != null ? applicationContext2.getString(YcaGN.pb_use_passcode) : null;
                Intrinsics.checkNotNull(negativeBtnText);
            }
            N1vNRFSd.LNd998w lNd998wEszJ2B0a = mY3jRELbhX59K.ivfTYNl(negativeBtnText).eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "build(...)");
            return lNd998wEszJ2B0a;
        }

        public C1276AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends N1vNRFSd.MY3jR {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ FragmentActivity eszJ2B0a;

        public LNd998w(FragmentActivity fragmentActivity, AAnYcst aAnYcst, String str) {
            this.eszJ2B0a = fragmentActivity;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = str;
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationError(int i10, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            super.onAuthenticationError(i10, errString);
            FtzTzIH2.eszJ2B0a(this.eszJ2B0a, "biometric_enabled_fail", "biometric passcode", "fail", "", CJRConstants.APP);
            this.aXYSYCVY.eszJ2B0a.a(i10, (String) errString, "encryption_flow");
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            FtzTzIH2.eszJ2B0a(this.eszJ2B0a, "biometric_enabled_fail", "biometric passcode", "fail", "", CJRConstants.APP);
            this.aXYSYCVY.eszJ2B0a.d("encryption_flow");
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationSucceeded(N1vNRFSd.AAnYcst result) {
            Intrinsics.checkNotNullParameter(result, "result");
            super.onAuthenticationSucceeded(result);
            FtzTzIH2.eszJ2B0a(this.eszJ2B0a, "biometric_enabled_success", "biometric passcode", "success", "", CJRConstants.APP);
            this.aXYSYCVY.uTIfLNK0(result, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(int i10, String str, String str2);

        void a(String str, String str2);

        void b(String str);

        void d(String str);

        void e(String str);

        void f();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends N1vNRFSd.MY3jR {
        public final /* synthetic */ String aXYSYCVY;

        public RFQ3AA8(String str) {
            this.aXYSYCVY = str;
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationError(int i10, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            errString.toString();
            super.onAuthenticationError(i10, errString);
            AAnYcst.this.eszJ2B0a.a(i10, (String) errString, "decryption_flow");
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            AAnYcst.this.eszJ2B0a.d("decryption_flow");
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationSucceeded(N1vNRFSd.AAnYcst result) {
            Intrinsics.checkNotNullParameter(result, "result");
            super.onAuthenticationSucceeded(result);
            AAnYcst.this.osx7Pl0E(result, this.aXYSYCVY);
        }
    }

    public AAnYcst(MY3jR mHost, N1vNRFSd.LNd998w promptInfo) {
        Intrinsics.checkNotNullParameter(mHost, "mHost");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        this.eszJ2B0a = mHost;
        this.aXYSYCVY = promptInfo;
        q1ORKN();
        ivfTYNl();
    }

    public static /* synthetic */ N1vNRFSd eLbhX59K(AAnYcst aAnYcst, Fragment fragment, String str, Context context, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            context = null;
        }
        return aAnYcst.eszJ2B0a(fragment, str, context);
    }

    public final N1vNRFSd aXYSYCVY(FragmentActivity fragmentActivity, String str) {
        Executor executorRjljd6i = fc6oya3h.RFQ3AA8.rjljd6i(fragmentActivity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(executorRjljd6i, "getMainExecutor(...)");
        return new N1vNRFSd(fragmentActivity, executorRjljd6i, new LNd998w(fragmentActivity, this, str));
    }

    public final void dUI84(Fragment fragment, String iv, String encryptedXCode, Context context) {
        AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(encryptedXCode, "encryptedXCode");
        try {
            if (fragment != null) {
                aAnYcst = this;
                aAnYcst.ivfTYNl = eLbhX59K(aAnYcst, fragment, encryptedXCode, null, 4, null);
            } else {
                aAnYcst = this;
                if (context != null) {
                    aAnYcst.ivfTYNl = eszJ2B0a(fragment, encryptedXCode, context);
                }
            }
            Cipher cipher = aAnYcst.eLbhX59K;
            Cipher cipher2 = null;
            if (cipher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deCipher");
                cipher = null;
            }
            if (qLLw0g(cipher, "bank_biometric_key", iv)) {
                N1vNRFSd n1vNRFSd = aAnYcst.ivfTYNl;
                Intrinsics.checkNotNull(n1vNRFSd);
                N1vNRFSd.LNd998w lNd998w = aAnYcst.aXYSYCVY;
                Cipher cipher3 = aAnYcst.eLbhX59K;
                if (cipher3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deCipher");
                } else {
                    cipher2 = cipher3;
                }
                n1vNRFSd.eLbhX59K(lNd998w, new N1vNRFSd.RFQ3AA8(cipher2));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final N1vNRFSd eszJ2B0a(Fragment fragment, String str, Context context) {
        Context contextRequireContext;
        if (fragment != null) {
            contextRequireContext = fragment.requireContext();
        } else {
            contextRequireContext = context != null ? context : null;
        }
        Intrinsics.checkNotNull(contextRequireContext);
        Executor executorRjljd6i = fc6oya3h.RFQ3AA8.rjljd6i(contextRequireContext);
        Intrinsics.checkNotNullExpressionValue(executorRjljd6i, "getMainExecutor(...)");
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(str);
        if (fragment != null) {
            return new N1vNRFSd(fragment, executorRjljd6i, rfq3aa8);
        }
        if (context == null || !(context instanceof FragmentActivity)) {
            return null;
        }
        return new N1vNRFSd((FragmentActivity) context, executorRjljd6i, rfq3aa8);
    }

    public final void ivfTYNl() {
        try {
            this.oZ7qYn = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.eLbhX59K = Cipher.getInstance("AES/CBC/PKCS7Padding");
        } catch (Exception unused) {
        }
    }

    public final void osx7Pl0E(N1vNRFSd.AAnYcst aAnYcst, String str) {
        Cipher cipherEszJ2B0a;
        try {
            N1vNRFSd.RFQ3AA8 rfq3aa8AXYSYCVY = aAnYcst.aXYSYCVY();
            if (rfq3aa8AXYSYCVY == null || (cipherEszJ2B0a = rfq3aa8AXYSYCVY.eszJ2B0a()) == null) {
                return;
            }
            byte[] bArrDoFinal = cipherEszJ2B0a.doFinal(Base64.decode(str, 0));
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            this.eszJ2B0a.b(new String(bArrDoFinal, Charsets.UTF_8));
        } catch (Exception unused) {
        }
    }

    public final void q1ORKN() {
        try {
            this.osx7Pl0E = KeyStore.getInstance("AndroidKeyStore");
        } catch (KeyStoreException unused) {
        }
        try {
            this.dUI84 = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES, "AndroidKeyStore");
        } catch (Exception unused2) {
        }
    }

    public final boolean qLLw0g(Cipher cipher, String str, String str2) {
        try {
            KeyStore keyStore = this.osx7Pl0E;
            if (keyStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                keyStore = null;
            }
            keyStore.load(null);
            KeyStore keyStore2 = this.osx7Pl0E;
            if (keyStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                keyStore2 = null;
            }
            Key key = keyStore2.getKey(str, null);
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
            cipher.init(2, (SecretKey) key, new IvParameterSpec(Base64.decode(str2, 0)));
            return true;
        } catch (Exception e10) {
            if (e10 instanceof KeyPermanentlyInvalidatedException) {
                this.eszJ2B0a.e("decryption_flow");
            }
            return false;
        }
    }

    public final void rjljd6i(String str, boolean z10) {
        try {
            KeyStore keyStore = this.osx7Pl0E;
            KeyGenerator keyGenerator = null;
            if (keyStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                keyStore = null;
            }
            keyStore.load(null);
            KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setUserAuthenticationRequired(true).setEncryptionPaddings("PKCS7Padding");
            Intrinsics.checkNotNullExpressionValue(encryptionPaddings, "setEncryptionPaddings(...)");
            encryptionPaddings.setInvalidatedByBiometricEnrollment(z10);
            KeyGenerator keyGenerator2 = this.dUI84;
            if (keyGenerator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyGenerator");
            } else {
                keyGenerator = keyGenerator2;
            }
            keyGenerator.init(encryptionPaddings.build());
            keyGenerator.generateKey();
        } catch (Exception unused) {
        }
    }

    public final void uTIfLNK0(N1vNRFSd.AAnYcst aAnYcst, String str) {
        Cipher cipherEszJ2B0a;
        try {
            N1vNRFSd.RFQ3AA8 rfq3aa8AXYSYCVY = aAnYcst.aXYSYCVY();
            if (rfq3aa8AXYSYCVY == null || (cipherEszJ2B0a = rfq3aa8AXYSYCVY.eszJ2B0a()) == null) {
                return;
            }
            MY3jR mY3jR = this.eszJ2B0a;
            String strEncodeToString = Base64.encodeToString(cipherEszJ2B0a.getIV(), 0);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString2 = Base64.encodeToString(cipherEszJ2B0a.doFinal(bytes), 0);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
            mY3jR.a(strEncodeToString, strEncodeToString2);
        } catch (Exception unused) {
        }
    }

    public final void uYRSwDm(FragmentActivity fragment, String xCode) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(xCode, "xCode");
        try {
            rjljd6i("bank_biometric_key", true);
            this.zDWsfFRp = aXYSYCVY(fragment, xCode);
            Cipher cipher = this.oZ7qYn;
            Cipher cipher2 = null;
            if (cipher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cipher");
                cipher = null;
            }
            if (!zPJpxWz(cipher, "bank_biometric_key")) {
                this.eszJ2B0a.f();
                return;
            }
            N1vNRFSd n1vNRFSd = this.zDWsfFRp;
            Intrinsics.checkNotNull(n1vNRFSd);
            N1vNRFSd.LNd998w lNd998w = this.aXYSYCVY;
            Cipher cipher3 = this.oZ7qYn;
            if (cipher3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cipher");
            } else {
                cipher2 = cipher3;
            }
            n1vNRFSd.eLbhX59K(lNd998w, new N1vNRFSd.RFQ3AA8(cipher2));
        } catch (Exception unused) {
        }
    }

    public final boolean zPJpxWz(Cipher cipher, String str) {
        try {
            KeyStore keyStore = this.osx7Pl0E;
            if (keyStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                keyStore = null;
            }
            keyStore.load(null);
            KeyStore keyStore2 = this.osx7Pl0E;
            if (keyStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                keyStore2 = null;
            }
            Key key = keyStore2.getKey(str, null);
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
            cipher.init(1, (SecretKey) key);
            return true;
        } catch (Exception e10) {
            if (!(e10 instanceof KeyPermanentlyInvalidatedException)) {
                return false;
            }
            this.eszJ2B0a.e("encryption_flow");
            return false;
        }
    }
}
