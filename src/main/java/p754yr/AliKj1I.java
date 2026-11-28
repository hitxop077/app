package p754yr;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I extends HicDZW {
    public int gmzPK;
    public int njNibPNp;
    public long vo5p9AUA;
    public LNd998w xINpNt2d;
    public int zYD7SXW6;

    public AliKj1I(RFQ3AA8 rfq3aa8) throws IOException {
        LNd998w gMtmhHQ;
        this.njNibPNp = rfq3aa8.read();
        this.vo5p9AUA = (((long) rfq3aa8.read()) << 24) | ((long) (rfq3aa8.read() << 16)) | ((long) (rfq3aa8.read() << 8)) | ((long) rfq3aa8.read());
        if (this.njNibPNp <= 3) {
            this.gmzPK = (rfq3aa8.read() << 8) | rfq3aa8.read();
        }
        byte b10 = (byte) rfq3aa8.read();
        this.zYD7SXW6 = b10;
        if (b10 == 1 || b10 == 2 || b10 == 3) {
            gMtmhHQ = new GMtmhHQ(rfq3aa8);
        } else if (b10 != 22) {
            switch (b10) {
                case 16:
                case 20:
                    gMtmhHQ = new NUIvmoc(rfq3aa8);
                    break;
                case 17:
                    gMtmhHQ = new JQAVH(rfq3aa8);
                    break;
                case 18:
                    gMtmhHQ = new Bv3FS(rfq3aa8);
                    break;
                case 19:
                    gMtmhHQ = new VVpVRy(rfq3aa8);
                    break;
                default:
                    throw new IOException("unknown PGP public key algorithm encountered: " + this.zYD7SXW6);
            }
        } else {
            gMtmhHQ = new VI3TfJlk(rfq3aa8);
        }
        this.xINpNt2d = gMtmhHQ;
    }

    public int aXYSYCVY() {
        return this.zYD7SXW6;
    }

    public byte[] eLbhX59K() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b = new XbU7b(byteArrayOutputStream);
        xbU7b.write(this.njNibPNp);
        xbU7b.write((byte) (this.vo5p9AUA >> 24));
        xbU7b.write((byte) (this.vo5p9AUA >> 16));
        xbU7b.write((byte) (this.vo5p9AUA >> 8));
        xbU7b.write((byte) this.vo5p9AUA);
        if (this.njNibPNp <= 3) {
            xbU7b.write((byte) (this.gmzPK >> 8));
            xbU7b.write((byte) this.gmzPK);
        }
        xbU7b.write(this.zYD7SXW6);
        xbU7b.oZ7qYn((N1vNRFSd) this.xINpNt2d);
        xbU7b.close();
        return byteArrayOutputStream.toByteArray();
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.rjljd6i(6, eLbhX59K(), true);
    }

    public int ivfTYNl() {
        return this.njNibPNp;
    }

    public LNd998w zDWsfFRp() {
        return this.xINpNt2d;
    }
}
