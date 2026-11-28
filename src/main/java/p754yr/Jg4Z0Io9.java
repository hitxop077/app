package p754yr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 extends JmXmcSi {
    public byte[] gmzPK;
    public int vo5p9AUA;
    public long zYD7SXW6;

    public Jg4Z0Io9(RFQ3AA8 rfq3aa8) throws IOException {
        super(rfq3aa8);
        this.vo5p9AUA = rfq3aa8.read();
        this.gmzPK = new byte[rfq3aa8.read()];
        for (int i10 = 0; i10 != this.gmzPK.length; i10++) {
            int i11 = rfq3aa8.read();
            if (i11 < 0) {
                throw new IOException("literal data truncated in header");
            }
            this.gmzPK[i10] = (byte) i11;
        }
        long j10 = (((long) rfq3aa8.read()) << 24) | ((long) (rfq3aa8.read() << 16)) | ((long) (rfq3aa8.read() << 8)) | ((long) rfq3aa8.read());
        this.zYD7SXW6 = j10;
        if (j10 < 0) {
            throw new IOException("literal data truncated in header");
        }
    }
}
