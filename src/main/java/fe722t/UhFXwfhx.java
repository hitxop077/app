package fe722t;

import android.util.Base64;
import app.metrics.analytics.NativeSignal;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UhFXwfhx implements MY3jR {
    public static final DfHk7 oZ7qYn = new DfHk7();
    public static volatile byte[] qLLw0g;
    public static volatile UhFXwfhx rjljd6i;
    public static final byte[] zPJpxWz;
    public final byte[] aXYSYCVY;
    public final Object dUI84;
    public final byte[] eLbhX59K;
    public final ArrayList ivfTYNl;
    public final Object osx7Pl0E;
    public final ArrayList zDWsfFRp;

    static {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        zPJpxWz = bArr;
        StringBuilder sb2 = new StringBuilder(64);
        for (char c10 = 'A'; c10 < '['; c10 = (char) (c10 + 1)) {
            sb2.append(c10);
        }
        for (char c11 = 'a'; c11 < '{'; c11 = (char) (c11 + 1)) {
            sb2.append(c11);
        }
        for (char c12 = '0'; c12 < ':'; c12 = (char) (c12 + 1)) {
            sb2.append(c12);
        }
        sb2.append("-_");
        String string = sb2.toString();
        char[] cArr = new char[14];
        for (int i10 = 0; i10 < 14; i10++) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "o1ozA7wq687wz6".charAt(i10), 0, false, 6, (Object) null);
            cArr[i10] = iIndexOf$default >= 0 ? string.charAt((iIndexOf$default + 50) % 64) : "o1ozA7wq687wz6".charAt(i10);
        }
        System.loadLibrary(new String(cArr));
    }

    public UhFXwfhx(String str) {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        this.aXYSYCVY = bArr;
        this.eLbhX59K = DfHk7.aXYSYCVY(str.getBytes(Charsets.UTF_8), bArr);
        this.zDWsfFRp = new ArrayList();
        this.ivfTYNl = new ArrayList();
        this.osx7Pl0E = new Object();
        this.dUI84 = new Object();
    }

    public static final String zDWsfFRp(UhFXwfhx uhFXwfhx, String str) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrAXYSYCVY = DfHk7.aXYSYCVY(uhFXwfhx.eLbhX59K, uhFXwfhx.aXYSYCVY);
        Charset charset = Charsets.UTF_8;
        String str2 = new String(bArrAXYSYCVY, charset);
        NativeSignal nativeSignal = NativeSignal.eszJ2B0a;
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(nativeSignal.azor()).generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 0)));
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(nativeSignal.azor());
        keyPairGenerator.initialize(new ECGenParameterSpec(nativeSignal.txvm()));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        KeyAgreement keyAgreement = KeyAgreement.getInstance(nativeSignal.qbnf());
        keyAgreement.init(keyPairGenerateKeyPair.getPrivate());
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        MessageDigest messageDigest = MessageDigest.getInstance(nativeSignal.wlkp());
        messageDigest.update(bArrGenerateSecret);
        byte[] bArrCopyOf = Arrays.copyOf(messageDigest.digest(), 32);
        byte[] bArr = new byte[12];
        new SecureRandom().nextBytes(bArr);
        Cipher cipher = Cipher.getInstance(nativeSignal.mvdz());
        cipher.init(1, new SecretKeySpec(bArrCopyOf, nativeSignal.rhqx()), new GCMParameterSpec(128, bArr));
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes(charset));
        byte[] encoded = keyPairGenerateKeyPair.getPublic().getEncoded();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(encoded.length + 13 + bArrDoFinal.length);
        byteBufferAllocate.put((byte) encoded.length);
        byteBufferAllocate.put(encoded);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(bArrDoFinal);
        return Base64.encodeToString(byteBufferAllocate.array(), 2);
    }

    @Override // fe722t.MY3jR
    public final void aXYSYCVY(int i10) {
        if (NativeSignal.eszJ2B0a.plqe(i10)) {
            synchronized (this.osx7Pl0E) {
                this.zDWsfFRp.add(Integer.valueOf(i10));
            }
        }
    }

    @Override // fe722t.MY3jR
    public final Object eLbhX59K(String str, String str2, String str3, HashMap map, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new TEyEX(str, str2, str3, map, this, null), continuation);
    }

    @Override // fe722t.MY3jR
    public final void eszJ2B0a(int i10) {
        synchronized (this.dUI84) {
            this.ivfTYNl.add(Integer.valueOf(i10));
        }
    }

    public final int[] ivfTYNl() {
        int[] intArray;
        synchronized (this.dUI84) {
            intArray = CollectionsKt.toIntArray(this.ivfTYNl);
        }
        return intArray;
    }
}
