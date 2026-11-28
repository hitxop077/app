package com.aa.dh;

import java.security.Key;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Curve25519Key implements Key {
    private byte[] encoded;

    public Curve25519Key(byte[] bArr) {
        this.encoded = bArr;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return Curve25519.ALGORITHM;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.encoded;
    }

    @Override // java.security.Key
    public String getFormat() {
        return null;
    }
}
