package p754yr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends InputStream implements AutoCloseable {
    public int gmzPK;
    public InputStream njNibPNp;
    public boolean vo5p9AUA = false;

    public static class MY3jR extends InputStream {
        public int gmzPK;
        public RFQ3AA8 njNibPNp;
        public boolean vo5p9AUA;

        public MY3jR(RFQ3AA8 rfq3aa8, boolean z10, int i10) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = z10;
            this.gmzPK = i10;
        }

        @Override // java.io.InputStream
        public int available() {
            int iAvailable = this.njNibPNp.available();
            int i10 = this.gmzPK;
            if (iAvailable <= i10 || i10 < 0) {
                return iAvailable;
            }
            if (this.vo5p9AUA && i10 == 0) {
                return 1;
            }
            return i10;
        }

        public final int eszJ2B0a() {
            int i10 = this.njNibPNp.read();
            if (i10 < 0) {
                return -1;
            }
            this.vo5p9AUA = false;
            if (i10 >= 192) {
                if (i10 <= 223) {
                    i10 = ((i10 - 192) << 8) + this.njNibPNp.read() + 192;
                } else if (i10 == 255) {
                    i10 = (this.njNibPNp.read() << 24) | (this.njNibPNp.read() << 16) | (this.njNibPNp.read() << 8) | this.njNibPNp.read();
                } else {
                    this.vo5p9AUA = true;
                    i10 = 1 << (i10 & 31);
                }
            }
            this.gmzPK = i10;
            return this.gmzPK;
        }

        @Override // java.io.InputStream
        public int read() throws EOFException {
            while (this.gmzPK == 0) {
                if (!this.vo5p9AUA || eszJ2B0a() < 0) {
                    return -1;
                }
            }
            int i10 = this.njNibPNp.read();
            if (i10 < 0) {
                throw new EOFException("premature end of stream in PartialInputStream");
            }
            this.gmzPK--;
            return i10;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws EOFException {
            do {
                int i12 = this.gmzPK;
                if (i12 != 0) {
                    if (i12 <= i11 && i12 >= 0) {
                        i11 = i12;
                    }
                    int i13 = this.njNibPNp.read(bArr, i10, i11);
                    if (i13 < 0) {
                        throw new EOFException("premature end of stream in PartialInputStream");
                    }
                    this.gmzPK -= i13;
                    return i13;
                }
                if (!this.vo5p9AUA) {
                    return -1;
                }
            } while (eszJ2B0a() >= 0);
            return -1;
        }
    }

    public RFQ3AA8(InputStream inputStream) {
        this.njNibPNp = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.njNibPNp.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    public IMpOqqn dUI84() throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = read();
        if (i14 < 0) {
            return null;
        }
        if ((i14 & 128) == 0) {
            throw new IOException("invalid header encountered");
        }
        int i15 = 0;
        boolean z10 = true;
        if ((i14 & 64) != 0) {
            i10 = i14 & 63;
            i11 = read();
            if (i11 < 192) {
                z10 = false;
            } else if (i11 <= 223) {
                i11 = ((i11 - 192) << 8) + this.njNibPNp.read() + 192;
                z10 = false;
            } else if (i11 == 255) {
                i12 = (this.njNibPNp.read() << 24) | (this.njNibPNp.read() << 16) | (this.njNibPNp.read() << 8);
                i13 = this.njNibPNp.read();
                i11 = i12 | i13;
                z10 = false;
            } else {
                i11 = 1 << (i11 & 31);
            }
            i15 = i11;
        } else {
            int i16 = i14 & 3;
            i10 = (i14 & 63) >> 2;
            if (i16 != 0) {
                if (i16 == 1) {
                    i12 = read() << 8;
                } else if (i16 == 2) {
                    i12 = (read() << 24) | (read() << 16) | (read() << 8);
                } else if (i16 != 3) {
                    throw new IOException("unknown length type encountered");
                }
                i13 = read();
                i11 = i12 | i13;
                z10 = false;
                i15 = i11;
            } else {
                i11 = read();
                z10 = false;
                i15 = i11;
            }
        }
        RFQ3AA8 rfq3aa8 = (i15 == 0 && z10) ? this : new RFQ3AA8(new MY3jR(this, z10, i15));
        switch (i10) {
            case 0:
                return new JmXmcSi(rfq3aa8);
            case 1:
                return new PGzD6265(rfq3aa8);
            case 2:
                return new RNKsLmd(rfq3aa8);
            case 3:
                return new QLaNltKD(rfq3aa8);
            case 4:
                return new RkdvoZ(rfq3aa8);
            case 5:
                return new Qq2TyU2J(rfq3aa8);
            case 6:
                return new AliKj1I(rfq3aa8);
            case 7:
                return new AfGFIA(rfq3aa8);
            case 8:
                return new GU39Hcg(rfq3aa8);
            case 9:
                return new UvR31Td(rfq3aa8);
            case 10:
                return new H8UuVVi(rfq3aa8);
            case 11:
                return new Jg4Z0Io9(rfq3aa8);
            case 12:
                return new YcaGN(rfq3aa8);
            case 13:
                return new Kuh1mAB7(rfq3aa8);
            case 14:
                return new ItX6BnZf(rfq3aa8);
            default:
                switch (i10) {
                    case 17:
                        return new CWlPQz9u(rfq3aa8);
                    case 18:
                        return new O0DWnU(rfq3aa8);
                    case 19:
                        return new LksRT6(rfq3aa8);
                    default:
                        switch (i10) {
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                                return new AXWzg4r(i10, rfq3aa8);
                            default:
                                throw new IOException("unknown packet type encountered: " + i10);
                        }
                }
        }
    }

    public int eszJ2B0a() {
        if (!this.vo5p9AUA) {
            try {
                this.gmzPK = this.njNibPNp.read();
            } catch (EOFException unused) {
                this.gmzPK = -1;
            }
            this.vo5p9AUA = true;
        }
        int i10 = this.gmzPK;
        if (i10 < 0) {
            return i10;
        }
        int i11 = i10 & 63;
        return (i10 & 64) == 0 ? i11 >> 2 : i11;
    }

    public byte[] ivfTYNl() {
        return AAnYcst.zDWsfFRp(this);
    }

    public void osx7Pl0E(byte[] bArr, int i10, int i11) throws EOFException {
        if (AAnYcst.dUI84(this, bArr, i10, i11) < i11) {
            throw new EOFException();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (!this.vo5p9AUA) {
            return this.njNibPNp.read();
        }
        this.vo5p9AUA = false;
        return this.gmzPK;
    }

    public void readFully(byte[] bArr) throws EOFException {
        osx7Pl0E(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (!this.vo5p9AUA) {
            return this.njNibPNp.read(bArr, i10, i11);
        }
        int i12 = this.gmzPK;
        if (i12 < 0) {
            return -1;
        }
        bArr[i10] = (byte) i12;
        this.vo5p9AUA = false;
        return 1;
    }
}
