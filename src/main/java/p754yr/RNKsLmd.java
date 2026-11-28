package p754yr;

import Ar.SFMiYa;
import Ar.XbU7b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class RNKsLmd extends HicDZW {
    public I1KGSb0S[] dNE3s;
    public int fdmP9GD;
    public long gmzPK;
    public I1KGSb0S[] i2VlO;
    public int njNibPNp;
    public byte[] pz7TsV;
    public int vo5p9AUA;
    public XR9Xco[] vskcqLTQ;
    public int xINpNt2d;
    public long zYD7SXW6;
    public byte[] zigsCJW;

    public RNKsLmd(int i10, int i11, long j10, int i12, int i13, I1KGSb0S[] i1KGSb0SArr, I1KGSb0S[] i1KGSb0SArr2, byte[] bArr, XR9Xco[] xR9XcoArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = i12;
        this.fdmP9GD = i13;
        this.dNE3s = i1KGSb0SArr;
        this.i2VlO = i1KGSb0SArr2;
        this.pz7TsV = bArr;
        this.vskcqLTQ = xR9XcoArr;
        if (i1KGSb0SArr != null) {
            qLLw0g();
        }
    }

    public int aXYSYCVY() {
        return this.fdmP9GD;
    }

    public byte[] dUI84() {
        byte[] bArr = this.zigsCJW;
        if (bArr != null) {
            return MY3jR.oZ7qYn(bArr);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b = new XbU7b(byteArrayOutputStream);
        int i10 = 0;
        while (true) {
            XR9Xco[] xR9XcoArr = this.vskcqLTQ;
            if (i10 == xR9XcoArr.length) {
                return byteArrayOutputStream.toByteArray();
            }
            try {
                xbU7b.oZ7qYn(xR9XcoArr[i10]);
                i10++;
            } catch (IOException e10) {
                throw new RuntimeException("internal error: " + e10);
            }
        }
    }

    public I1KGSb0S[] eLbhX59K() {
        return this.dNE3s;
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b2 = new XbU7b(byteArrayOutputStream);
        xbU7b2.write(this.njNibPNp);
        int i10 = this.njNibPNp;
        int i11 = 0;
        if (i10 == 3 || i10 == 2) {
            xbU7b2.write(5);
            long j10 = this.gmzPK / 1000;
            xbU7b2.write(this.vo5p9AUA);
            xbU7b2.write((byte) (j10 >> 24));
            xbU7b2.write((byte) (j10 >> 16));
            xbU7b2.write((byte) (j10 >> 8));
            xbU7b2.write((byte) j10);
            xbU7b2.write((byte) (this.zYD7SXW6 >> 56));
            xbU7b2.write((byte) (this.zYD7SXW6 >> 48));
            xbU7b2.write((byte) (this.zYD7SXW6 >> 40));
            xbU7b2.write((byte) (this.zYD7SXW6 >> 32));
            xbU7b2.write((byte) (this.zYD7SXW6 >> 24));
            xbU7b2.write((byte) (this.zYD7SXW6 >> 16));
            xbU7b2.write((byte) (this.zYD7SXW6 >> 8));
            xbU7b2.write((byte) this.zYD7SXW6);
            xbU7b2.write(this.xINpNt2d);
            xbU7b2.write(this.fdmP9GD);
        } else {
            if (i10 != 4) {
                throw new IOException("unknown version: " + this.njNibPNp);
            }
            xbU7b2.write(this.vo5p9AUA);
            xbU7b2.write(this.xINpNt2d);
            xbU7b2.write(this.fdmP9GD);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i12 = 0;
            while (true) {
                I1KGSb0S[] i1KGSb0SArr = this.dNE3s;
                if (i12 == i1KGSb0SArr.length) {
                    break;
                }
                i1KGSb0SArr[i12].eszJ2B0a(byteArrayOutputStream2);
                i12++;
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            xbU7b2.write(byteArray.length >> 8);
            xbU7b2.write(byteArray.length);
            xbU7b2.write(byteArray);
            byteArrayOutputStream2.reset();
            int i13 = 0;
            while (true) {
                I1KGSb0S[] i1KGSb0SArr2 = this.i2VlO;
                if (i13 == i1KGSb0SArr2.length) {
                    break;
                }
                i1KGSb0SArr2[i13].eszJ2B0a(byteArrayOutputStream2);
                i13++;
            }
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            xbU7b2.write(byteArray2.length >> 8);
            xbU7b2.write(byteArray2.length);
            xbU7b2.write(byteArray2);
        }
        xbU7b2.write(this.pz7TsV);
        if (this.vskcqLTQ != null) {
            while (true) {
                XR9Xco[] xR9XcoArr = this.vskcqLTQ;
                if (i11 == xR9XcoArr.length) {
                    break;
                }
                xbU7b2.oZ7qYn(xR9XcoArr[i11]);
                i11++;
            }
        } else {
            xbU7b2.write(this.zigsCJW);
        }
        xbU7b2.close();
        xbU7b.rjljd6i(2, byteArrayOutputStream.toByteArray(), true);
    }

    public long ivfTYNl() {
        return this.zYD7SXW6;
    }

    public byte[] oZ7qYn() {
        int i10 = this.njNibPNp;
        if (i10 == 3 || i10 == 2) {
            long j10 = this.gmzPK / 1000;
            return new byte[]{(byte) this.vo5p9AUA, (byte) (j10 >> 24), (byte) (j10 >> 16), (byte) (j10 >> 8), (byte) j10};
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) zPJpxWz());
            byteArrayOutputStream.write((byte) rjljd6i());
            byteArrayOutputStream.write((byte) zDWsfFRp());
            byteArrayOutputStream.write((byte) aXYSYCVY());
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            I1KGSb0S[] i1KGSb0SArrELbhX59K = eLbhX59K();
            for (int i11 = 0; i11 != i1KGSb0SArrELbhX59K.length; i11++) {
                i1KGSb0SArrELbhX59K[i11].eszJ2B0a(byteArrayOutputStream2);
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream.write((byte) (byteArray.length >> 8));
            byteArrayOutputStream.write((byte) byteArray.length);
            byteArrayOutputStream.write(byteArray);
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.write((byte) zPJpxWz());
            byteArrayOutputStream.write(-1);
            byteArrayOutputStream.write((byte) (byteArray2.length >> 24));
            byteArrayOutputStream.write((byte) (byteArray2.length >> 16));
            byteArrayOutputStream.write((byte) (byteArray2.length >> 8));
            byteArrayOutputStream.write((byte) byteArray2.length);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException("exception generating trailer: " + e10);
        }
    }

    public XR9Xco[] osx7Pl0E() {
        return this.vskcqLTQ;
    }

    public final void qLLw0g() {
        int i10 = 0;
        while (true) {
            I1KGSb0S[] i1KGSb0SArr = this.dNE3s;
            if (i10 == i1KGSb0SArr.length) {
                return;
            }
            I1KGSb0S i1KGSb0S = i1KGSb0SArr[i10];
            if (i1KGSb0S instanceof SFMiYa) {
                this.gmzPK = ((SFMiYa) i1KGSb0S).eLbhX59K().getTime();
                return;
            }
            i10++;
        }
    }

    public int rjljd6i() {
        return this.vo5p9AUA;
    }

    public int zDWsfFRp() {
        return this.xINpNt2d;
    }

    public int zPJpxWz() {
        return this.njNibPNp;
    }

    public RNKsLmd(int i10, long j10, int i11, int i12, I1KGSb0S[] i1KGSb0SArr, I1KGSb0S[] i1KGSb0SArr2, byte[] bArr, XR9Xco[] xR9XcoArr) {
        this(4, i10, j10, i11, i12, i1KGSb0SArr, i1KGSb0SArr2, bArr, xR9XcoArr);
    }

    public RNKsLmd(RFQ3AA8 rfq3aa8) throws IOException {
        int i10 = rfq3aa8.read();
        this.njNibPNp = i10;
        if (i10 == 3 || i10 == 2) {
            rfq3aa8.read();
            this.vo5p9AUA = rfq3aa8.read();
            this.gmzPK = ((((long) rfq3aa8.read()) << 24) | ((long) (rfq3aa8.read() << 16)) | ((long) (rfq3aa8.read() << 8)) | ((long) rfq3aa8.read())) * 1000;
            long j10 = this.zYD7SXW6 | (((long) rfq3aa8.read()) << 56);
            this.zYD7SXW6 = j10;
            long j11 = j10 | (((long) rfq3aa8.read()) << 48);
            this.zYD7SXW6 = j11;
            long j12 = j11 | (((long) rfq3aa8.read()) << 40);
            this.zYD7SXW6 = j12;
            long j13 = j12 | (((long) rfq3aa8.read()) << 32);
            this.zYD7SXW6 = j13;
            long j14 = j13 | (((long) rfq3aa8.read()) << 24);
            this.zYD7SXW6 = j14;
            long j15 = j14 | (((long) rfq3aa8.read()) << 16);
            this.zYD7SXW6 = j15;
            long j16 = j15 | (((long) rfq3aa8.read()) << 8);
            this.zYD7SXW6 = j16;
            this.zYD7SXW6 = j16 | ((long) rfq3aa8.read());
            this.xINpNt2d = rfq3aa8.read();
            this.fdmP9GD = rfq3aa8.read();
        } else {
            if (i10 != 4) {
                throw new RuntimeException("unsupported version: " + this.njNibPNp);
            }
            this.vo5p9AUA = rfq3aa8.read();
            this.xINpNt2d = rfq3aa8.read();
            this.fdmP9GD = rfq3aa8.read();
            byte[] bArr = new byte[(rfq3aa8.read() << 8) | rfq3aa8.read()];
            rfq3aa8.readFully(bArr);
            UjGBKKw ujGBKKw = new UjGBKKw(new ByteArrayInputStream(bArr));
            Vector vector = new Vector();
            while (true) {
                I1KGSb0S i1KGSb0SIvfTYNl = ujGBKKw.ivfTYNl();
                if (i1KGSb0SIvfTYNl == null) {
                    break;
                } else {
                    vector.addElement(i1KGSb0SIvfTYNl);
                }
            }
            this.dNE3s = new I1KGSb0S[vector.size()];
            for (int i11 = 0; i11 != this.dNE3s.length; i11++) {
                I1KGSb0S i1KGSb0S = (I1KGSb0S) vector.elementAt(i11);
                if (i1KGSb0S instanceof XbU7b) {
                    this.zYD7SXW6 = ((XbU7b) i1KGSb0S).eLbhX59K();
                } else if (i1KGSb0S instanceof SFMiYa) {
                    this.gmzPK = ((SFMiYa) i1KGSb0S).eLbhX59K().getTime();
                }
                this.dNE3s[i11] = i1KGSb0S;
            }
            byte[] bArr2 = new byte[(rfq3aa8.read() << 8) | rfq3aa8.read()];
            rfq3aa8.readFully(bArr2);
            UjGBKKw ujGBKKw2 = new UjGBKKw(new ByteArrayInputStream(bArr2));
            vector.removeAllElements();
            while (true) {
                I1KGSb0S i1KGSb0SIvfTYNl2 = ujGBKKw2.ivfTYNl();
                if (i1KGSb0SIvfTYNl2 == null) {
                    break;
                } else {
                    vector.addElement(i1KGSb0SIvfTYNl2);
                }
            }
            this.i2VlO = new I1KGSb0S[vector.size()];
            for (int i12 = 0; i12 != this.i2VlO.length; i12++) {
                I1KGSb0S i1KGSb0S2 = (I1KGSb0S) vector.elementAt(i12);
                if (i1KGSb0S2 instanceof XbU7b) {
                    this.zYD7SXW6 = ((XbU7b) i1KGSb0S2).eLbhX59K();
                }
                this.i2VlO[i12] = i1KGSb0S2;
            }
        }
        byte[] bArr3 = new byte[2];
        this.pz7TsV = bArr3;
        rfq3aa8.readFully(bArr3);
        int i13 = this.xINpNt2d;
        if (i13 == 1 || i13 == 3) {
            this.vskcqLTQ = new XR9Xco[]{new XR9Xco(rfq3aa8)};
            return;
        }
        if (i13 == 22) {
            this.vskcqLTQ = new XR9Xco[]{new XR9Xco(rfq3aa8), new XR9Xco(rfq3aa8)};
            return;
        }
        if (i13 != 16) {
            if (i13 == 17) {
                this.vskcqLTQ = new XR9Xco[]{new XR9Xco(rfq3aa8), new XR9Xco(rfq3aa8)};
                return;
            }
            if (i13 == 19) {
                this.vskcqLTQ = new XR9Xco[]{new XR9Xco(rfq3aa8), new XR9Xco(rfq3aa8)};
                return;
            }
            if (i13 != 20) {
                if (i13 < 100 || i13 > 110) {
                    throw new IOException("unknown signature key algorithm: " + this.xINpNt2d);
                }
                this.vskcqLTQ = null;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i14 = rfq3aa8.read();
                    if (i14 < 0) {
                        this.zigsCJW = byteArrayOutputStream.toByteArray();
                        return;
                    }
                    byteArrayOutputStream.write(i14);
                }
            }
        }
        this.vskcqLTQ = new XR9Xco[]{new XR9Xco(rfq3aa8), new XR9Xco(rfq3aa8), new XR9Xco(rfq3aa8)};
    }
}
