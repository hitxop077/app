package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CWlPQz9u extends Jg4Z0Io9 implements BgOcqi {
    public final N1vNRFSd eszJ2B0a;

    public CWlPQz9u(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    public N1vNRFSd getUnderlyingCipher() {
        return this.eszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public final byte ivfTYNl(byte b10) {
        return osx7Pl0E(b10);
    }

    public abstract byte osx7Pl0E(byte b10);

    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i10 + i11;
        if (i13 > bArr.length) {
            throw new AXWzg4r("input buffer too small");
        }
        if (i12 + i11 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        while (i10 < i13) {
            bArr2[i12] = osx7Pl0E(bArr[i10]);
            i12++;
            i10++;
        }
        return i11;
    }
}
