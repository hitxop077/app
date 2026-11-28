package p335ks;

import javax.crypto.interfaces.PBEKey;
import org.bouncycastle.crypto.GU39Hcg;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends XbU7b implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public W7Cnq5(char[] cArr, GU39Hcg gU39Hcg, byte[] bArr, int i10) {
        super(cArr, gU39Hcg);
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
}
