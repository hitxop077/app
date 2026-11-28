package p754yr;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class YcaGN extends HicDZW {
    public byte[] njNibPNp;

    public YcaGN(RFQ3AA8 rfq3aa8) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = rfq3aa8.read();
            if (i10 < 0) {
                this.njNibPNp = byteArrayOutputStream.toByteArray();
                return;
            }
            byteArrayOutputStream.write(i10);
        }
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.rjljd6i(12, this.njNibPNp, true);
    }
}
