package Pr;

import Or.AliKj1I;
import Or.XR9Xco;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.GMtmhHQ;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements GMtmhHQ {
    public XR9Xco eszJ2B0a;

    public AAnYcst(XR9Xco xR9Xco) {
        this.eszJ2B0a = xR9Xco;
    }

    @Override // org.bouncycastle.crypto.GMtmhHQ
    public Or.AAnYcst eszJ2B0a(InputStream inputStream) throws IOException {
        byte[] bArr;
        int i10 = inputStream.read();
        if (i10 == 0) {
            throw new IOException("Sender's public key invalid.");
        }
        if (i10 == 2 || i10 == 3) {
            bArr = new byte[((this.eszJ2B0a.eszJ2B0a().n84TFkA9() + 7) / 8) + 1];
        } else {
            if (i10 != 4 && i10 != 6 && i10 != 7) {
                throw new IOException("Sender's public key has invalid point encoding 0x" + Integer.toString(i10, 16));
            }
            bArr = new byte[(((this.eszJ2B0a.eszJ2B0a().n84TFkA9() + 7) / 8) * 2) + 1];
        }
        bArr[0] = (byte) i10;
        yt.AAnYcst.dUI84(inputStream, bArr, 1, bArr.length - 1);
        return new AliKj1I(this.eszJ2B0a.eszJ2B0a().qLLw0g(bArr), this.eszJ2B0a);
    }
}
