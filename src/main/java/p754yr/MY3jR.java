package p754yr;

import Ac.RFQ3AA8;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import wt.AXWzg4r;
import wt.O5Z56VT6;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends InputStream implements AutoCloseable {
    public static final byte[] cOkM2 = new byte[128];
    public int bBHqyf;
    public O5Z56VT6 ca3iT;
    public boolean dNE3s;
    public boolean fdmP9GD;
    public int[] gmzPK;
    public boolean i2VlO;
    public InputStream njNibPNp;
    public String pz7TsV;
    public boolean vo5p9AUA;
    public boolean vskcqLTQ;
    public W7Cnq5 xINpNt2d;
    public boolean xnFvJEz;
    public int zYD7SXW6;
    public boolean zigsCJW;

    static {
        int i10 = 0;
        while (true) {
            byte[] bArr = cOkM2;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = -1;
            i10++;
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            cOkM2[i11] = (byte) (i11 - 65);
        }
        for (int i12 = 97; i12 <= 122; i12++) {
            cOkM2[i12] = (byte) (i12 - 71);
        }
        for (int i13 = 48; i13 <= 57; i13++) {
            cOkM2[i13] = (byte) (i13 + 4);
        }
        byte[] bArr2 = cOkM2;
        bArr2[43] = 62;
        bArr2[47] = 63;
    }

    public MY3jR(InputStream inputStream) {
        this(inputStream, true);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.njNibPNp.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    public final int eszJ2B0a(int i10, int i11, int i12, int i13, int[] iArr) throws IOException {
        if (i13 < 0) {
            throw new EOFException("unexpected end of file in armored stream.");
        }
        if (i12 == 61) {
            byte[] bArr = cOkM2;
            int i14 = bArr[i10] & UByte.MAX_VALUE;
            int i15 = bArr[i11] & UByte.MAX_VALUE;
            if ((i14 | i15) < 0) {
                throw new IOException("invalid armor");
            }
            iArr[2] = ((i14 << 2) | (i15 >> 4)) & 255;
            return 2;
        }
        if (i13 == 61) {
            byte[] bArr2 = cOkM2;
            byte b10 = bArr2[i10];
            byte b11 = bArr2[i11];
            byte b12 = bArr2[i12];
            if ((b10 | b11 | b12) < 0) {
                throw new IOException("invalid armor");
            }
            iArr[1] = ((b10 << 2) | (b11 >> 4)) & 255;
            iArr[2] = ((b11 << 4) | (b12 >> 2)) & 255;
            return 1;
        }
        byte[] bArr3 = cOkM2;
        byte b13 = bArr3[i10];
        byte b14 = bArr3[i11];
        byte b15 = bArr3[i12];
        byte b16 = bArr3[i13];
        if ((b13 | b14 | b15 | b16) < 0) {
            throw new IOException("invalid armor");
        }
        iArr[0] = ((b13 << 2) | (b14 >> 4)) & 255;
        iArr[1] = ((b14 << 4) | (b15 >> 2)) & 255;
        iArr[2] = ((b15 << 6) | b16) & 255;
        return 0;
    }

    public final boolean ivfTYNl() throws IOException {
        int i10;
        boolean z10;
        this.pz7TsV = null;
        this.ca3iT = AXWzg4r.ivfTYNl();
        if (!this.zigsCJW) {
            i10 = 0;
            while (true) {
                int i11 = this.njNibPNp.read();
                if (i11 < 0) {
                    z10 = false;
                    break;
                }
                if (i11 == 45 && (i10 == 0 || i10 == 10 || i10 == 13)) {
                    z10 = true;
                    break;
                }
                i10 = i11;
            }
        } else {
            z10 = true;
            i10 = 0;
        }
        if (z10) {
            StringBuffer stringBuffer = new StringBuffer(RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            if (this.zigsCJW) {
                stringBuffer.append('-');
            }
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                int i12 = this.njNibPNp.read();
                if (i12 >= 0) {
                    if (i10 == 13 && i12 == 10) {
                        z12 = true;
                    }
                    if ((z11 && i10 != 13 && i12 == 10) || (z11 && i12 == 13)) {
                        break;
                    }
                    if (i12 == 13 || (i10 != 13 && i12 == 10)) {
                        String string = stringBuffer.toString();
                        if (string.trim().length() == 0) {
                            break;
                        }
                        this.ca3iT.add(string);
                        stringBuffer.setLength(0);
                    }
                    if (i12 != 10 && i12 != 13) {
                        stringBuffer.append((char) i12);
                        z11 = false;
                    } else if (i12 == 13 || (i10 != 13 && i12 == 10)) {
                        z11 = true;
                    }
                    i10 = i12;
                } else {
                    break;
                }
            }
            if (z12) {
                this.njNibPNp.read();
            }
        }
        if (this.ca3iT.size() > 0) {
            this.pz7TsV = this.ca3iT.get(0);
        }
        this.i2VlO = "-----BEGIN PGP SIGNED MESSAGE-----".equals(this.pz7TsV);
        this.dNE3s = true;
        return z10;
    }

    public final int osx7Pl0E() throws IOException {
        int i10;
        while (true) {
            i10 = this.njNibPNp.read();
            if (i10 != 32 && i10 != 9) {
                break;
            }
        }
        if (i10 < 128) {
            return i10;
        }
        throw new IOException("invalid armor");
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        MY3jR mY3jR;
        int iOsx7Pl0E;
        int iEszJ2B0a;
        int i10;
        if (this.vo5p9AUA) {
            if (this.vskcqLTQ) {
                ivfTYNl();
            }
            this.xINpNt2d.aXYSYCVY();
            this.vo5p9AUA = false;
        }
        if (this.i2VlO) {
            int i11 = this.njNibPNp.read();
            if (i11 == 13 || (i11 == 10 && this.bBHqyf != 13)) {
                this.dNE3s = true;
            } else {
                if (this.dNE3s && i11 == 45) {
                    i11 = this.njNibPNp.read();
                    if (i11 == 45) {
                        this.i2VlO = false;
                        this.vo5p9AUA = true;
                        this.zigsCJW = true;
                    } else {
                        i11 = this.njNibPNp.read();
                    }
                } else if (i11 != 10 && this.bBHqyf != 13) {
                }
                this.dNE3s = false;
            }
            this.bBHqyf = i11;
            if (i11 < 0) {
                this.xnFvJEz = true;
            }
            return i11;
        }
        if (this.zYD7SXW6 > 2 || this.fdmP9GD) {
            int iOsx7Pl0E2 = osx7Pl0E();
            if (iOsx7Pl0E2 == 13 || iOsx7Pl0E2 == 10) {
                mY3jR = this;
                while (true) {
                    iOsx7Pl0E = osx7Pl0E();
                    if (iOsx7Pl0E != 10 && iOsx7Pl0E != 13) {
                        break;
                    }
                }
                if (iOsx7Pl0E < 0) {
                    mY3jR.xnFvJEz = true;
                    return -1;
                }
                if (iOsx7Pl0E == 61) {
                    int iEszJ2B0a2 = mY3jR.eszJ2B0a(osx7Pl0E(), osx7Pl0E(), osx7Pl0E(), osx7Pl0E(), mY3jR.gmzPK);
                    mY3jR.zYD7SXW6 = iEszJ2B0a2;
                    if (iEszJ2B0a2 != 0) {
                        throw new IOException("no crc found in armored message.");
                    }
                    int[] iArr = mY3jR.gmzPK;
                    int i12 = (iArr[2] & 255) | ((iArr[0] & 255) << 16) | ((iArr[1] & 255) << 8);
                    mY3jR.fdmP9GD = true;
                    if (i12 == mY3jR.xINpNt2d.eszJ2B0a()) {
                        return read();
                    }
                    throw new IOException("crc check failed in armored message.");
                }
                if (iOsx7Pl0E == 45) {
                    do {
                        i10 = mY3jR.njNibPNp.read();
                        if (i10 < 0 || i10 == 10) {
                            break;
                        }
                    } while (i10 != 13);
                    if (!mY3jR.fdmP9GD) {
                        throw new IOException("crc check not found.");
                    }
                    mY3jR.fdmP9GD = false;
                    mY3jR.vo5p9AUA = true;
                    mY3jR.zYD7SXW6 = 3;
                    if (i10 < 0) {
                        mY3jR.xnFvJEz = true;
                    }
                    return -1;
                }
                iEszJ2B0a = mY3jR.eszJ2B0a(iOsx7Pl0E, osx7Pl0E(), osx7Pl0E(), osx7Pl0E(), mY3jR.gmzPK);
            } else {
                if (iOsx7Pl0E2 < 0) {
                    this.xnFvJEz = true;
                    return -1;
                }
                mY3jR = this;
                iEszJ2B0a = mY3jR.eszJ2B0a(iOsx7Pl0E2, osx7Pl0E(), osx7Pl0E(), osx7Pl0E(), this.gmzPK);
            }
            mY3jR.zYD7SXW6 = iEszJ2B0a;
        } else {
            mY3jR = this;
        }
        int[] iArr2 = mY3jR.gmzPK;
        int i13 = mY3jR.zYD7SXW6;
        mY3jR.zYD7SXW6 = i13 + 1;
        int i14 = iArr2[i13];
        mY3jR.xINpNt2d.eLbhX59K(i14);
        return i14;
    }

    public MY3jR(InputStream inputStream, boolean z10) throws IOException {
        this.vo5p9AUA = true;
        this.gmzPK = new int[3];
        this.zYD7SXW6 = 3;
        this.xINpNt2d = new W7Cnq5();
        this.fdmP9GD = false;
        this.vskcqLTQ = true;
        this.pz7TsV = null;
        this.dNE3s = false;
        this.i2VlO = false;
        this.zigsCJW = false;
        this.ca3iT = AXWzg4r.ivfTYNl();
        this.bBHqyf = 0;
        this.njNibPNp = inputStream;
        this.vskcqLTQ = z10;
        if (z10) {
            ivfTYNl();
        }
        this.vo5p9AUA = false;
    }
}
