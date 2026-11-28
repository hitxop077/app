package com.aa.dh;

import java.security.KeyPair;
import java.util.Base64;
import java.util.Random;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Curve25519Util {

    /* JADX INFO: renamed from: com.aa.dh.Curve25519Util$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$aa$dh$Curve25519Util$EncodedMode;

        static {
            int[] iArr = new int[EncodedMode.values().length];
            $SwitchMap$com$aa$dh$Curve25519Util$EncodedMode = iArr;
            try {
                iArr[EncodedMode.BASE64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum EncodedMode {
        BASE64,
        X509
    }

    public static Curve25519PublicKey buildPublicKey(String str, EncodedMode encodedMode) {
        if (AnonymousClass1.$SwitchMap$com$aa$dh$Curve25519Util$EncodedMode[encodedMode.ordinal()] == 1) {
            return new Curve25519PublicKey(Base64.getDecoder().decode(str));
        }
        throw new IllegalArgumentException("Failed to generate Curve25519 public key from the input");
    }

    public static KeyPair generateKeyPair(Random random) {
        byte[] bArr = new byte[32];
        random.nextBytes(bArr);
        byte[] bArr2 = new byte[32];
        Curve25519.keygen(bArr2, new byte[32], bArr);
        return new KeyPair(new Curve25519PublicKey(bArr2), new Curve25519PrivateKey(bArr));
    }
}
