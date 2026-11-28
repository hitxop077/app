package com.aa.util.encryption;

import android.os.Build;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/aa/util/encryption/RSAHelper;", "", "()V", "Companion", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RSAHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0006\u0010\u000b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/aa/util/encryption/RSAHelper$Companion;", "", "()V", "encryptKeyWithRSA", "", "pemFormatPublicKey", "data", "", "getPEMDecodedStream", "Ljava/security/Key;", "pemEncodedKey", "getPublicKeyFromService", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String encryptKeyWithRSA(String pemFormatPublicKey, byte[] data) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(pemFormatPublicKey, "pemFormatPublicKey");
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPPadding");
            cipher.init(1, getPEMDecodedStream(pemFormatPublicKey), new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), PSource.PSpecified.DEFAULT));
            byte[] bArrDoFinal = cipher.doFinal(data);
            return Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(bArrDoFinal) : android.util.Base64.encodeToString(bArrDoFinal, 0);
        }

        @JvmStatic
        public final Key getPEMDecodedStream(String pemEncodedKey) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
            String strReplace;
            boolean z10;
            byte[] bArrDecode;
            Intrinsics.checkNotNullParameter(pemEncodedKey, "pemEncodedKey");
            if (StringsKt.startsWith$default(pemEncodedKey, "-----BEGIN PRIVATE KEY-----", false, 2, (Object) null)) {
                strReplace = new Regex("-----END PRIVATE KEY-----").replace(new Regex("-----BEGIN PRIVATE KEY-----").replace(pemEncodedKey, ""), "");
                z10 = true;
            } else {
                strReplace = new Regex("-----END PUBLIC KEY-----").replace(new Regex("-----BEGIN PUBLIC KEY-----").replace(pemEncodedKey, ""), "");
                z10 = false;
            }
            String strReplace2 = new Regex("\n").replace(strReplace, "");
            if (Build.VERSION.SDK_INT >= 26) {
                bArrDecode = Base64.getDecoder().decode(strReplace2);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "{\n                Base64…encodedKey)\n            }");
            } else {
                bArrDecode = android.util.Base64.decode(strReplace2, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "{\n                androi…64.DEFAULT)\n            }");
            }
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return z10 ? keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode)) : keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode));
        }

        public final String getPublicKeyFromService() throws IOException {
            return "-----BEGIN PUBLIC KEY-----\nMIICIjANBgkqhkiG9w0BAQEFAAOCAg8AMIICCgKCAgEA2yjel0OsMHYTmeslicEG\nLgUP55YoZIEr6ziR8RHf6yUHfaJZISJbS79VRcPSambBa3pvPP2bG/sC+9xD4qLE\nu4seHnY7JktlAEhf/o4hownEpRuKlRrKtGnzhUnE9ebtJ8JMzgWtvBtGZZAtAx+c\nkpEAMQTayCpeoHQ79WIhE8P18rzHDHZw/ohjBbNsFmyscGK++fJeTKuDkxsMARZ8\n8aJhgMLAIZ6aFBub4yAhW1EvGrDJ2G2R19MlWUDVSfwoFMS3mRy4iK3SNZqEVKhk\nmBKX9qu9Aff2JMPIh71b03CuRfR95CazFvhme9IZzPCz1+dagbAs4GDlYE5PqKIK\nbXRSZDlMNHixD5KGUqWF9ouMCL5u0ikGE/Y8Y2uPJfPFcjpI8EGjqM6aV5Wunt6G\nIMfNxf3kza19zOTMX3s6PUaTZ9tibWXlTfQE00iyvut3VKXMIeNlkhNYdGJmOu+8\ntoLxpocrGz9d+pnl+OMvr1MoxfQY8FaXYgfG2MUFJs7sjos2RUCZPBApvPyi8KZ/\nYiDusp665AgLjp9tGcf+4ju4an9/zUc3BIZOh4HYP/MF4NIGqMzPei8a6VmWzrwW\nSqrc+NCfljO839sMnmxCTJIx9us8KsrNbYM/hWl4DIwe6dVnsaKej2vICZjSah8X\nA8rRg2TSjQbdT2WYNmhgEvkCAwEAAQ==\n-----END PUBLIC KEY-----";
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final Key getPEMDecodedStream(String str) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
        return INSTANCE.getPEMDecodedStream(str);
    }
}
