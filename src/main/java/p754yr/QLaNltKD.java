package p754yr;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class QLaNltKD extends HicDZW {
    public EY5bX gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public byte[] zYD7SXW6;

    public QLaNltKD(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8.read();
        this.vo5p9AUA = rfq3aa8.read();
        this.gmzPK = new EY5bX(rfq3aa8);
        this.zYD7SXW6 = rfq3aa8.ivfTYNl();
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b2 = new XbU7b(byteArrayOutputStream);
        xbU7b2.write(this.njNibPNp);
        xbU7b2.write(this.vo5p9AUA);
        xbU7b2.oZ7qYn(this.gmzPK);
        byte[] bArr = this.zYD7SXW6;
        if (bArr != null && bArr.length > 0) {
            xbU7b2.write(bArr);
        }
        xbU7b2.close();
        xbU7b.rjljd6i(3, byteArrayOutputStream.toByteArray(), true);
    }
}
