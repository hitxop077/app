package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public interface LksRT6 {
    int doFinal(byte[] bArr, int i10);

    String getAlgorithmName();

    int getDigestSize();

    void reset();

    void update(byte b10);

    void update(byte[] bArr, int i10, int i11);
}
