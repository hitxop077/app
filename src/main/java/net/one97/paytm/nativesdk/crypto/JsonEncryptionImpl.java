package net.one97.paytm.nativesdk.crypto;

import android.util.Base64;
import com.aa.util.encryption.AESHelper;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\"\u001a\u00020#H\u0016J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010+\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010)2\u0006\u0010-\u001a\u00020#H\u0016J \u0010.\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0006\u0010/\u001a\u00020'J\u0016\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\rJ\u0012\u00103\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\u0010\u00106\u001a\u0002072\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u00108\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\t\"\u0004\b!\u0010\u0015¨\u00069"}, d2 = {"Lnet/one97/paytm/nativesdk/crypto/JsonEncryptionImpl;", "Lnet/one97/paytm/nativesdk/crypto/JsonEncryption;", "alg", "", "enc", "kid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlg", "()Ljava/lang/String;", "getEnc", "getKid", "TAG_LENGTH_BIT", "", "IV_LENGTH_BYTE", "AES_KEY_BIT", "ENCRYPT_ALGO", "KEY_ENCRYPT_ALGO", "encodedPayload", "getEncodedPayload", "setEncodedPayload", "(Ljava/lang/String;)V", "encodedAuthTag", "getEncodedAuthTag", "setEncodedAuthTag", "encodedIv", "getEncodedIv", "setEncodedIv", "encodedJweHeader", "getEncodedJweHeader", "setEncodedJweHeader", "encodedSecretKey", "getEncodedSecretKey", "setEncodedSecretKey", "getPublicKey", "Ljava/security/PublicKey;", "encrypt", "", "data", "", SFMiYa.KEY_SECRET, "Ljavax/crypto/SecretKey;", "iv", "encryptSecretKey", SFMiYa.EXTRA_INTENT_SECRET_KEY, "publicKey", "getEncodeHeader", "getRandomNonce", "getAESKey", "algorithm", "keySize", "isEmpty", "str", "", "getOAEPSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "getJWE", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonEncryptionImpl implements JsonEncryption {
    public static final int $stable = 8;
    private final int AES_KEY_BIT;
    private final String ENCRYPT_ALGO;
    private final int IV_LENGTH_BYTE;
    private final String KEY_ENCRYPT_ALGO;
    private final int TAG_LENGTH_BIT;
    private final String alg;
    private final String enc;
    private String encodedAuthTag;
    private String encodedIv;
    private String encodedJweHeader;
    private String encodedPayload;
    private String encodedSecretKey;
    private final String kid;

    public JsonEncryptionImpl(String alg, String enc, String kid) {
        Intrinsics.checkNotNullParameter(alg, "alg");
        Intrinsics.checkNotNullParameter(enc, "enc");
        Intrinsics.checkNotNullParameter(kid, "kid");
        this.alg = alg;
        this.enc = enc;
        this.kid = kid;
        this.TAG_LENGTH_BIT = 128;
        this.IV_LENGTH_BYTE = 12;
        this.AES_KEY_BIT = 256;
        this.ENCRYPT_ALGO = AESHelper.AES_GCM_ALGORITHM;
        this.KEY_ENCRYPT_ALGO = "RSA/ECB/OAEPWithSHA-1AndMGF1Padding";
        this.encodedPayload = "";
        this.encodedAuthTag = "";
        this.encodedIv = "";
        this.encodedJweHeader = "";
        this.encodedSecretKey = "";
    }

    private final String getEncodeHeader(String alg, String enc, String kid) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", alg);
        jSONObject.put("kid", kid);
        jSONObject.put("enc", enc);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = StringsKt.replace$default(string, "\\", "", false, 4, (Object) null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        this.encodedJweHeader = strEncodeToString;
        return strEncodeToString;
    }

    private final AlgorithmParameterSpec getOAEPSpec(String alg) {
        return new OAEPParameterSpec(Intrinsics.areEqual(alg, "RSA-OAEP-256") ? "SHA-256" : "SHA-1", "MGF1", Intrinsics.areEqual(alg, "RSA-OAEP-256") ? MGF1ParameterSpec.SHA256 : MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
    }

    private final boolean isEmpty(CharSequence str) {
        return str == null || str.length() == 0;
    }

    @Override // net.one97.paytm.nativesdk.crypto.JsonEncryption
    public boolean encrypt(byte[] data, SecretKey secret, byte[] iv) throws Exception {
        Intrinsics.checkNotNullParameter(data, "data");
        Cipher cipher = Cipher.getInstance(this.ENCRYPT_ALGO);
        cipher.init(1, secret, new GCMParameterSpec(this.TAG_LENGTH_BIT, iv));
        byte[] bytes = getEncodeHeader(this.alg, this.enc, this.kid).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        cipher.updateAAD(bytes);
        int outputSize = cipher.getOutputSize(data.length);
        byte[] bArr = new byte[outputSize];
        cipher.doFinal(new byte[0], 0, 0, bArr, cipher.update(data, 0, data.length, bArr, 0));
        int i10 = outputSize - 16;
        this.encodedPayload = Base64.encodeToString(Arrays.copyOfRange(bArr, 0, i10), 2);
        this.encodedAuthTag = Base64.encodeToString(Arrays.copyOfRange(bArr, i10, outputSize), 2);
        this.encodedIv = Base64.encodeToString(iv, 2);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.crypto.JsonEncryption
    public boolean encryptSecretKey(SecretKey secretKey, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Cipher cipher = Cipher.getInstance(this.KEY_ENCRYPT_ALGO);
        cipher.init(1, publicKey, getOAEPSpec(this.alg));
        Intrinsics.checkNotNull(secretKey);
        this.encodedSecretKey = Base64.encodeToString(cipher.doFinal(secretKey.getEncoded()), 2);
        return true;
    }

    public final SecretKey getAESKey(String algorithm, int keySize) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        KeyGenerator keyGenerator = KeyGenerator.getInstance(algorithm);
        keyGenerator.init(keySize);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    public final String getAlg() {
        return this.alg;
    }

    public final String getEnc() {
        return this.enc;
    }

    public final String getEncodedAuthTag() {
        return this.encodedAuthTag;
    }

    public final String getEncodedIv() {
        return this.encodedIv;
    }

    public final String getEncodedJweHeader() {
        return this.encodedJweHeader;
    }

    public final String getEncodedPayload() {
        return this.encodedPayload;
    }

    public final String getEncodedSecretKey() {
        return this.encodedSecretKey;
    }

    public final String getJWE() {
        return this.encodedJweHeader + "." + this.encodedSecretKey + "." + this.encodedIv + "." + this.encodedPayload + "." + this.encodedAuthTag;
    }

    public final String getKid() {
        return this.kid;
    }

    @Override // net.one97.paytm.nativesdk.crypto.JsonEncryption
    public PublicKey getPublicKey() {
        return KeyUtils.INSTANCE.getPublicKey();
    }

    public final byte[] getRandomNonce() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public final void setEncodedAuthTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encodedAuthTag = str;
    }

    public final void setEncodedIv(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encodedIv = str;
    }

    public final void setEncodedJweHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encodedJweHeader = str;
    }

    public final void setEncodedPayload(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encodedPayload = str;
    }

    public final void setEncodedSecretKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encodedSecretKey = str;
    }
}
