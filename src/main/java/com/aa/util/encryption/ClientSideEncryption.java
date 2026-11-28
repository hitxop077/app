package com.aa.util.encryption;

import android.os.Build;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/aa/util/encryption/ClientSideEncryption;", "", "()V", "Companion", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ClientSideEncryption {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/aa/util/encryption/ClientSideEncryption$Companion;", "", "()V", "getEncryptedPayload", "", "fiStatementXml", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getEncryptedPayload(String fiStatementXml) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(fiStatementXml, "fiStatementXml");
            AESHelper.Companion companion = AESHelper.INSTANCE;
            SecretKey secretKeyGenerateKey = companion.generateKey(128);
            RSAHelper.Companion companion2 = RSAHelper.INSTANCE;
            String publicKeyFromService = companion2.getPublicKeyFromService();
            IvParameterSpec ivParameterSpecGenerateIv = companion.generateIv();
            String str = companion2.encryptKeyWithRSA(publicKeyFromService, secretKeyGenerateKey != null ? secretKeyGenerateKey.getEncoded() : null) + '.' + companion.encrypt(AESHelper.AES_GCM_ALGORITHM, fiStatementXml, secretKeyGenerateKey, ivParameterSpecGenerateIv) + '.';
            if (Build.VERSION.SDK_INT >= 26) {
                return str + Base64.getEncoder().encodeToString(ivParameterSpecGenerateIv.getIV());
            }
            return str + android.util.Base64.encodeToString(ivParameterSpecGenerateIv.getIV(), 0);
        }

        private Companion() {
        }
    }
}
