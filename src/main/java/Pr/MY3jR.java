package Pr;

import Or.Bv3FS;
import Or.JQAVH;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.bouncycastle.crypto.GMtmhHQ;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements GMtmhHQ {
    public JQAVH eszJ2B0a;

    public MY3jR(JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
    }

    @Override // org.bouncycastle.crypto.GMtmhHQ
    public Or.AAnYcst eszJ2B0a(InputStream inputStream) throws IOException {
        int iBitLength = (this.eszJ2B0a.osx7Pl0E().bitLength() + 7) / 8;
        byte[] bArr = new byte[iBitLength];
        yt.AAnYcst.dUI84(inputStream, bArr, 0, iBitLength);
        return new Bv3FS(new BigInteger(1, bArr), this.eszJ2B0a);
    }
}
