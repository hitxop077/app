package p754yr;

import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 extends HicDZW {
    public byte[] njNibPNp;

    public LksRT6(RFQ3AA8 rfq3aa8) throws EOFException {
        byte[] bArr = new byte[20];
        this.njNibPNp = bArr;
        rfq3aa8.readFully(bArr);
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.rjljd6i(19, this.njNibPNp, false);
    }
}
