package p033b;

import android.security.keystore.KeyGenParameterSpec;
import b9h6jsx2.VVpVRy;
import easypay.manager.Constants;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;
import p153f.JmXmcSi;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements VVpVRy {
    public KeyStore aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public KeyStore aXYSYCVY;
        public String eszJ2B0a = null;

        public AAnYcst() {
            this.aXYSYCVY = null;
            if (!RFQ3AA8.osx7Pl0E()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.aXYSYCVY = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }

        public AAnYcst aXYSYCVY(KeyStore keyStore) {
            if (keyStore == null) {
                throw new IllegalArgumentException("val cannot be null");
            }
            this.aXYSYCVY = keyStore;
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            return new RFQ3AA8(this);
        }
    }

    public static b9h6jsx2.MY3jR dUI84(b9h6jsx2.MY3jR mY3jR) throws KeyStoreException {
        byte[] bArrELbhX59K = JmXmcSi.eLbhX59K(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrELbhX59K, mY3jR.aXYSYCVY(mY3jR.eszJ2B0a(bArrELbhX59K, bArr), bArr))) {
            return mY3jR;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    public static boolean osx7Pl0E() {
        return true;
    }

    public static void zDWsfFRp(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (new RFQ3AA8().ivfTYNl(str)) {
            throw new IllegalArgumentException(String.format("cannot generate a new key %s because it already exists; please delete it with deleteKey() and try again", str));
        }
        String strAXYSYCVY = XR9Xco.aXYSYCVY("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES, "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strAXYSYCVY, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    @Override // b9h6jsx2.VVpVRy
    public synchronized b9h6jsx2.MY3jR aXYSYCVY(String str) {
        try {
            String str2 = this.eszJ2B0a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.eszJ2B0a, str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return dUI84(new p033b.AAnYcst(XR9Xco.aXYSYCVY("android-keystore://", str), this.aXYSYCVY));
    }

    @Override // b9h6jsx2.VVpVRy
    public synchronized boolean eszJ2B0a(String str) {
        String str2 = this.eszJ2B0a;
        if (str2 == null || !str2.equals(str)) {
            return this.eszJ2B0a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    public synchronized boolean ivfTYNl(String str) {
        String strAXYSYCVY;
        strAXYSYCVY = XR9Xco.aXYSYCVY("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.aXYSYCVY = keyStore;
                keyStore.load(null);
            } catch (IOException e10) {
                throw new GeneralSecurityException(e10);
            } catch (InterruptedException unused2) {
            }
            return this.aXYSYCVY.containsAlias(strAXYSYCVY);
        }
        return this.aXYSYCVY.containsAlias(strAXYSYCVY);
    }

    public RFQ3AA8() {
        this(new AAnYcst());
    }

    public RFQ3AA8(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst.eszJ2B0a;
        this.aXYSYCVY = aAnYcst.aXYSYCVY;
    }
}
