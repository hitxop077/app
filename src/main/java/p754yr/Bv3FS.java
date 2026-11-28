package p754yr;

import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends SFMiYa {
    public byte gmzPK;
    public byte xINpNt2d;
    public byte zYD7SXW6;

    public Bv3FS(RFQ3AA8 rfq3aa8) throws EOFException {
        super(rfq3aa8);
        int i10 = rfq3aa8.read();
        byte[] bArr = new byte[i10];
        if (i10 != 3) {
            throw new IllegalStateException("kdf parameters size of 3 expected.");
        }
        rfq3aa8.readFully(bArr);
        this.gmzPK = bArr[0];
        this.zYD7SXW6 = bArr[1];
        this.xINpNt2d = bArr[2];
        dUI84();
        oZ7qYn();
    }

    public final void dUI84() {
        switch (this.zYD7SXW6) {
            case 8:
            case 9:
            case 10:
                return;
            default:
                throw new IllegalStateException("Hash algorithm must be SHA-256 or stronger.");
        }
    }

    @Override // p754yr.SFMiYa, p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) {
        super.eszJ2B0a(xbU7b);
        xbU7b.write(3);
        xbU7b.write(this.gmzPK);
        xbU7b.write(this.zYD7SXW6);
        xbU7b.write(this.xINpNt2d);
    }

    public byte ivfTYNl() {
        return this.zYD7SXW6;
    }

    public final void oZ7qYn() {
        byte b10 = this.xINpNt2d;
        if (b10 != 7 && b10 != 8 && b10 != 9) {
            throw new IllegalStateException("Symmetric key algorithm must be AES-128 or stronger.");
        }
    }

    public byte osx7Pl0E() {
        return this.xINpNt2d;
    }
}
