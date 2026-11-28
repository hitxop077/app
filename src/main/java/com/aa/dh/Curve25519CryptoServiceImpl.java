package com.aa.dh;

import java.security.InvalidKeyException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Curve25519CryptoServiceImpl implements Curve25519CryptoService {
    @Override // com.aa.dh.Curve25519CryptoService
    public byte[] computeSecret(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        Curve25519.curve(bArr3, bArr2, bArr);
        return bArr3;
    }

    @Override // com.aa.dh.Curve25519CryptoService
    public byte[] computeSecret(Curve25519PublicKey curve25519PublicKey, Curve25519PrivateKey curve25519PrivateKey) throws InvalidKeyException {
        return computeSecret(curve25519PublicKey.getEncoded(), curve25519PrivateKey.getEncoded());
    }
}
