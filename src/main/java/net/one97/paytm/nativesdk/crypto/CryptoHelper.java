package net.one97.paytm.nativesdk.crypto;

import easypay.manager.Constants;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/crypto/CryptoHelper;", "", "<init>", "()V", "secureEncryption", "Lnet/one97/paytm/nativesdk/crypto/JsonEncryptionImpl;", "performEncryption", "", "message", "getKeyId", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CryptoHelper {
    public static final int $stable = 8;
    private final JsonEncryptionImpl secureEncryption = new JsonEncryptionImpl("RSA-OAEP-256", "A256GCM", "");

    public final String getKeyId() {
        return KeyUtils.INSTANCE.getKeyId();
    }

    public final String performEncryption(String message) throws Exception {
        Intrinsics.checkNotNullParameter(message, "message");
        System.currentTimeMillis();
        byte[] randomNonce = this.secureEncryption.getRandomNonce();
        SecretKey aESKey = this.secureEncryption.getAESKey(Constants.ALGTHM_TYPE_AES, 256);
        PublicKey publicKey = this.secureEncryption.getPublicKey();
        JsonEncryptionImpl jsonEncryptionImpl = this.secureEncryption;
        byte[] bytes = message.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        jsonEncryptionImpl.encrypt(bytes, aESKey, randomNonce);
        this.secureEncryption.encryptSecretKey(aESKey, publicKey);
        System.currentTimeMillis();
        return this.secureEncryption.getJWE();
    }
}
