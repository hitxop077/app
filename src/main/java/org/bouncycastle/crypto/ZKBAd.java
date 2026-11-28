package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public interface ZKBAd {
    int doFinal(byte[] bArr, int i10);

    String getAlgorithmName();

    int getMacSize();

    void init(JQAVH jqavh);

    void reset();

    void update(byte b10);

    void update(byte[] bArr, int i10, int i11);
}
