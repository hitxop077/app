package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public interface MY3jR {
    int getInputBlockSize();

    int getOutputBlockSize();

    void init(boolean z10, JQAVH jqavh);

    byte[] processBlock(byte[] bArr, int i10, int i11);
}
