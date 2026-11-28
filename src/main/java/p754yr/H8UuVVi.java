package p754yr;

import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public class H8UuVVi extends HicDZW {
    public byte[] njNibPNp;

    public H8UuVVi(RFQ3AA8 rfq3aa8) throws EOFException {
        byte[] bArr = {80, 71, 80};
        this.njNibPNp = bArr;
        rfq3aa8.readFully(bArr);
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.rjljd6i(10, this.njNibPNp, true);
    }
}
