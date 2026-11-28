package p754yr;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class Qq2TyU2J extends HicDZW {
    public byte[] fdmP9GD;
    public int gmzPK;
    public AliKj1I njNibPNp;
    public byte[] vo5p9AUA;
    public EY5bX xINpNt2d;
    public int zYD7SXW6;

    public Qq2TyU2J(RFQ3AA8 rfq3aa8) throws EOFException {
        this.njNibPNp = this instanceof AfGFIA ? new ItX6BnZf(rfq3aa8) : new AliKj1I(rfq3aa8);
        int i10 = rfq3aa8.read();
        this.gmzPK = i10;
        if (i10 == 255 || i10 == 254) {
            this.zYD7SXW6 = rfq3aa8.read();
            this.xINpNt2d = new EY5bX(rfq3aa8);
        } else {
            this.zYD7SXW6 = i10;
        }
        EY5bX eY5bX = this.xINpNt2d;
        if ((eY5bX == null || eY5bX.osx7Pl0E() != 101 || this.xINpNt2d.ivfTYNl() != 1) && this.gmzPK != 0) {
            if (this.zYD7SXW6 < 7) {
                this.fdmP9GD = new byte[8];
            } else {
                this.fdmP9GD = new byte[16];
            }
            byte[] bArr = this.fdmP9GD;
            rfq3aa8.osx7Pl0E(bArr, 0, bArr.length);
        }
        this.vo5p9AUA = rfq3aa8.ivfTYNl();
    }

    public int aXYSYCVY() {
        return this.zYD7SXW6;
    }

    public int dUI84() {
        return this.gmzPK;
    }

    public byte[] eLbhX59K() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b = new XbU7b(byteArrayOutputStream);
        xbU7b.write(this.njNibPNp.eLbhX59K());
        xbU7b.write(this.gmzPK);
        int i10 = this.gmzPK;
        if (i10 == 255 || i10 == 254) {
            xbU7b.write(this.zYD7SXW6);
            xbU7b.oZ7qYn(this.xINpNt2d);
        }
        byte[] bArr = this.fdmP9GD;
        if (bArr != null) {
            xbU7b.write(bArr);
        }
        byte[] bArr2 = this.vo5p9AUA;
        if (bArr2 != null && bArr2.length > 0) {
            xbU7b.write(bArr2);
        }
        xbU7b.close();
        return byteArrayOutputStream.toByteArray();
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.rjljd6i(5, eLbhX59K(), true);
    }

    public AliKj1I ivfTYNl() {
        return this.njNibPNp;
    }

    public byte[] oZ7qYn() {
        return this.vo5p9AUA;
    }

    public EY5bX osx7Pl0E() {
        return this.xINpNt2d;
    }

    public byte[] zDWsfFRp() {
        return this.fdmP9GD;
    }
}
