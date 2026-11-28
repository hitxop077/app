package p754yr;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import wt.MY3jR;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 extends HicDZW {
    public int gmzPK;
    public int njNibPNp;
    public long vo5p9AUA;
    public byte[][] zYD7SXW6;

    public PGzD6265(long j10, int i10, byte[][] bArr) {
        this.njNibPNp = 3;
        this.vo5p9AUA = j10;
        this.gmzPK = i10;
        this.zYD7SXW6 = new byte[bArr.length][];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            this.zYD7SXW6[i11] = MY3jR.oZ7qYn(bArr[i11]);
        }
    }

    public int aXYSYCVY() {
        return this.gmzPK;
    }

    public byte[][] eLbhX59K() {
        return this.zYD7SXW6;
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b2 = new XbU7b(byteArrayOutputStream);
        xbU7b2.write(this.njNibPNp);
        xbU7b2.write((byte) (this.vo5p9AUA >> 56));
        xbU7b2.write((byte) (this.vo5p9AUA >> 48));
        xbU7b2.write((byte) (this.vo5p9AUA >> 40));
        xbU7b2.write((byte) (this.vo5p9AUA >> 32));
        xbU7b2.write((byte) (this.vo5p9AUA >> 24));
        xbU7b2.write((byte) (this.vo5p9AUA >> 16));
        xbU7b2.write((byte) (this.vo5p9AUA >> 8));
        xbU7b2.write((byte) this.vo5p9AUA);
        xbU7b2.write(this.gmzPK);
        int i10 = 0;
        while (true) {
            byte[][] bArr = this.zYD7SXW6;
            if (i10 == bArr.length) {
                xbU7b2.close();
                xbU7b.rjljd6i(1, byteArrayOutputStream.toByteArray(), true);
                return;
            } else {
                xbU7b2.write(bArr[i10]);
                i10++;
            }
        }
    }

    public long zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public PGzD6265(RFQ3AA8 rfq3aa8) throws IOException {
        this.njNibPNp = rfq3aa8.read();
        long j10 = this.vo5p9AUA | (((long) rfq3aa8.read()) << 56);
        this.vo5p9AUA = j10;
        long j11 = j10 | (((long) rfq3aa8.read()) << 48);
        this.vo5p9AUA = j11;
        long j12 = j11 | (((long) rfq3aa8.read()) << 40);
        this.vo5p9AUA = j12;
        long j13 = j12 | (((long) rfq3aa8.read()) << 32);
        this.vo5p9AUA = j13;
        long j14 = j13 | (((long) rfq3aa8.read()) << 24);
        this.vo5p9AUA = j14;
        long j15 = j14 | (((long) rfq3aa8.read()) << 16);
        this.vo5p9AUA = j15;
        long j16 = j15 | (((long) rfq3aa8.read()) << 8);
        this.vo5p9AUA = j16;
        this.vo5p9AUA = j16 | ((long) rfq3aa8.read());
        int i10 = rfq3aa8.read();
        this.gmzPK = i10;
        if (i10 == 1 || i10 == 2) {
            this.zYD7SXW6 = new byte[][]{new XR9Xco(rfq3aa8).getEncoded()};
            return;
        }
        if (i10 != 16) {
            if (i10 == 18) {
                this.zYD7SXW6 = new byte[][]{AAnYcst.zDWsfFRp(rfq3aa8)};
                return;
            } else if (i10 != 20) {
                throw new IOException("unknown PGP public key algorithm encountered");
            }
        }
        byte[][] bArr = new byte[2][];
        this.zYD7SXW6 = bArr;
        bArr[0] = new XR9Xco(rfq3aa8).getEncoded();
        this.zYD7SXW6[1] = new XR9Xco(rfq3aa8).getEncoded();
    }
}
