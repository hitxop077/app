package Pr;

import Or.BcXKTU;
import Or.ZIAa4n;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.GMtmhHQ;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements GMtmhHQ {
    public final boolean eszJ2B0a;

    public RFQ3AA8(boolean z10) {
        this.eszJ2B0a = z10;
    }

    @Override // org.bouncycastle.crypto.GMtmhHQ
    public Or.AAnYcst eszJ2B0a(InputStream inputStream) throws IOException {
        int i10 = this.eszJ2B0a ? 32 : 56;
        byte[] bArr = new byte[i10];
        yt.AAnYcst.dUI84(inputStream, bArr, 0, i10);
        return this.eszJ2B0a ? new BcXKTU(bArr, 0) : new ZIAa4n(bArr, 0);
    }
}
