package p211gr;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Db8eU7XV extends InputStream {
    public InputStream fdmP9GD;
    public final GMtmhHQ njNibPNp;
    public final boolean vo5p9AUA;
    public RFQ3AA8 xINpNt2d;
    public boolean gmzPK = true;
    public int zYD7SXW6 = 0;

    public Db8eU7XV(GMtmhHQ gMtmhHQ, boolean z10) {
        this.njNibPNp = gMtmhHQ;
        this.vo5p9AUA = z10;
    }

    public final RFQ3AA8 eszJ2B0a() throws IOException {
        XbU7b xbU7bDUI84 = this.njNibPNp.dUI84();
        if (xbU7bDUI84 == null) {
            if (!this.vo5p9AUA || this.zYD7SXW6 == 0) {
                return null;
            }
            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.zYD7SXW6);
        }
        if (xbU7bDUI84 instanceof RFQ3AA8) {
            if (this.zYD7SXW6 == 0) {
                return (RFQ3AA8) xbU7bDUI84;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + xbU7bDUI84.getClass());
    }

    public int ivfTYNl() {
        return this.zYD7SXW6;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.fdmP9GD == null) {
            if (!this.gmzPK) {
                return -1;
            }
            RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
            this.xINpNt2d = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a == null) {
                return -1;
            }
            this.gmzPK = false;
            this.fdmP9GD = rfq3aa8EszJ2B0a.getBitStream();
        }
        while (true) {
            int i10 = this.fdmP9GD.read();
            if (i10 >= 0) {
                return i10;
            }
            this.zYD7SXW6 = this.xINpNt2d.getPadBits();
            RFQ3AA8 rfq3aa8EszJ2B0a2 = eszJ2B0a();
            this.xINpNt2d = rfq3aa8EszJ2B0a2;
            if (rfq3aa8EszJ2B0a2 == null) {
                this.fdmP9GD = null;
                return -1;
            }
            this.fdmP9GD = rfq3aa8EszJ2B0a2.getBitStream();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        if (this.fdmP9GD == null) {
            if (!this.gmzPK) {
                return -1;
            }
            RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
            this.xINpNt2d = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a == null) {
                return -1;
            }
            this.gmzPK = false;
            this.fdmP9GD = rfq3aa8EszJ2B0a.getBitStream();
        }
        while (true) {
            int i13 = this.fdmP9GD.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                this.zYD7SXW6 = this.xINpNt2d.getPadBits();
                RFQ3AA8 rfq3aa8EszJ2B0a2 = eszJ2B0a();
                this.xINpNt2d = rfq3aa8EszJ2B0a2;
                if (rfq3aa8EszJ2B0a2 == null) {
                    this.fdmP9GD = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.fdmP9GD = rfq3aa8EszJ2B0a2.getBitStream();
            }
        }
    }
}
