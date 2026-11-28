package com.aa.dh;

import java.security.InvalidKeyException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface Curve25519CryptoService {
    byte[] computeSecret(Curve25519PublicKey curve25519PublicKey, Curve25519PrivateKey curve25519PrivateKey) throws InvalidKeyException;

    byte[] computeSecret(byte[] bArr, byte[] bArr2) throws InvalidKeyException;
}
