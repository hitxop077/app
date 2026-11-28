package net.one97.paytm.nativesdk.crypto;

import java.security.PublicKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/crypto/JsonEncryption;", "", "getPublicKey", "Ljava/security/PublicKey;", "encrypt", "", "data", "", SFMiYa.KEY_SECRET, "Ljavax/crypto/SecretKey;", "iv", "encryptSecretKey", SFMiYa.EXTRA_INTENT_SECRET_KEY, "publicKey", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface JsonEncryption {
    boolean encrypt(byte[] data, SecretKey secret, byte[] iv) throws Exception;

    boolean encryptSecretKey(SecretKey secretKey, PublicKey publicKey);

    PublicKey getPublicKey() throws Exception;
}
