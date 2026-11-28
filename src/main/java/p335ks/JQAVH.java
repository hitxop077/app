package p335ks;

import javax.crypto.interfaces.PBEKey;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends HicDZW implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public JQAVH(char[] cArr, boolean z10, byte[] bArr, int i10) {
        super(cArr, z10);
        this.salt = MY3jR.oZ7qYn(bArr);
        this.iterationCount = i10;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return this.iterationCount;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return this.salt;
    }

    public JQAVH(char[] cArr, byte[] bArr, int i10) {
        super(cArr);
        this.salt = MY3jR.oZ7qYn(bArr);
        this.iterationCount = i10;
    }
}
