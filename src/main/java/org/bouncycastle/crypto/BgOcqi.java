package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public interface BgOcqi {
    String getAlgorithmName();

    void init(boolean z10, JQAVH jqavh);

    byte ivfTYNl(byte b10);

    int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    void reset();
}
