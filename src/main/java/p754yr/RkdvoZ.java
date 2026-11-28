package p754yr;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ extends HicDZW {
    public int fdmP9GD;
    public int gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public long xINpNt2d;
    public int zYD7SXW6;

    public RkdvoZ(int i10, int i11, int i12, long j10, boolean z10) {
        this.njNibPNp = 3;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = i12;
        this.xINpNt2d = j10;
        this.fdmP9GD = !z10 ? 1 : 0;
    }

    public int aXYSYCVY() {
        return this.gmzPK;
    }

    public int eLbhX59K() {
        return this.zYD7SXW6;
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b2 = new XbU7b(byteArrayOutputStream);
        xbU7b2.write(this.njNibPNp);
        xbU7b2.write(this.vo5p9AUA);
        xbU7b2.write(this.gmzPK);
        xbU7b2.write(this.zYD7SXW6);
        xbU7b2.write((byte) (this.xINpNt2d >> 56));
        xbU7b2.write((byte) (this.xINpNt2d >> 48));
        xbU7b2.write((byte) (this.xINpNt2d >> 40));
        xbU7b2.write((byte) (this.xINpNt2d >> 32));
        xbU7b2.write((byte) (this.xINpNt2d >> 24));
        xbU7b2.write((byte) (this.xINpNt2d >> 16));
        xbU7b2.write((byte) (this.xINpNt2d >> 8));
        xbU7b2.write((byte) this.xINpNt2d);
        xbU7b2.write(this.fdmP9GD);
        xbU7b2.close();
        xbU7b.rjljd6i(4, byteArrayOutputStream.toByteArray(), true);
    }

    public int ivfTYNl() {
        return this.vo5p9AUA;
    }

    public long zDWsfFRp() {
        return this.xINpNt2d;
    }

    public RkdvoZ(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8.read();
        this.vo5p9AUA = rfq3aa8.read();
        this.gmzPK = rfq3aa8.read();
        this.zYD7SXW6 = rfq3aa8.read();
        long j10 = this.xINpNt2d | (((long) rfq3aa8.read()) << 56);
        this.xINpNt2d = j10;
        long j11 = j10 | (((long) rfq3aa8.read()) << 48);
        this.xINpNt2d = j11;
        long j12 = j11 | (((long) rfq3aa8.read()) << 40);
        this.xINpNt2d = j12;
        long j13 = j12 | (((long) rfq3aa8.read()) << 32);
        this.xINpNt2d = j13;
        long j14 = j13 | (((long) rfq3aa8.read()) << 24);
        this.xINpNt2d = j14;
        long j15 = j14 | (((long) rfq3aa8.read()) << 16);
        this.xINpNt2d = j15;
        long j16 = j15 | (((long) rfq3aa8.read()) << 8);
        this.xINpNt2d = j16;
        this.xINpNt2d = j16 | ((long) rfq3aa8.read());
        this.fdmP9GD = rfq3aa8.read();
    }
}
