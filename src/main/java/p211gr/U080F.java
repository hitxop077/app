package p211gr;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class U080F extends FilterInputStream {
    public final byte[][] gmzPK;
    public final int njNibPNp;
    public final boolean vo5p9AUA;

    public U080F(InputStream inputStream) {
        this(inputStream, Sk4GIh.eszJ2B0a(inputStream));
    }

    public static RkdvoZ dUI84(int i10, MNBnd mNBnd, byte[][] bArr) throws IOException {
        try {
            switch (i10) {
                case 1:
                    return LNd998w.nyeBEo(rjljd6i(mNBnd, bArr));
                case 2:
                    return VI3TfJlk.nyeBEo(mNBnd.oZ7qYn());
                case 3:
                    return AAnYcst.nyeBEo(mNBnd.oZ7qYn());
                case 4:
                    return Jg4Z0Io9.nyeBEo(mNBnd.oZ7qYn());
                case 5:
                    return Gyx10a.nyeBEo(mNBnd.oZ7qYn());
                case 6:
                    JmXmcSi.wtGiK9b(mNBnd.osx7Pl0E());
                    return JmXmcSi.egsKh(rjljd6i(mNBnd, bArr), true);
                case 7:
                    return AXWzg4r.nyeBEo(mNBnd.oZ7qYn());
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case 29:
                default:
                    throw new IOException("unknown tag " + i10 + " encountered");
                case 10:
                    return GU39Hcg.nyeBEo(rjljd6i(mNBnd, bArr), true);
                case 12:
                    return UjGBKKw.nyeBEo(mNBnd.oZ7qYn());
                case 13:
                    PGzD6265.nyeBEo(mNBnd.osx7Pl0E());
                    return PGzD6265.fk0tr(rjljd6i(mNBnd, bArr), true);
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i10 + " encountered");
                case 18:
                    return NUIvmoc.nyeBEo(mNBnd.oZ7qYn());
                case 19:
                    return IMpOqqn.nyeBEo(mNBnd.oZ7qYn());
                case 20:
                    return EY5bX.nyeBEo(mNBnd.oZ7qYn());
                case 21:
                    return YcaGN.nyeBEo(mNBnd.oZ7qYn());
                case 22:
                    return SFMiYa.nyeBEo(mNBnd.oZ7qYn());
                case 23:
                    return I1KGSb0S.nyeBEo(mNBnd.oZ7qYn());
                case 24:
                    return Bv3FS.egsKh(mNBnd.oZ7qYn());
                case 25:
                    return VVpVRy.nyeBEo(mNBnd.oZ7qYn());
                case 26:
                    return CWlPQz9u.nyeBEo(mNBnd.oZ7qYn());
                case 27:
                    return Lx1jI.nyeBEo(mNBnd.oZ7qYn());
                case 28:
                    return QChIE25g.nyeBEo(mNBnd.oZ7qYn());
                case 30:
                    return MY3jR.wtGiK9b(oZ7qYn(mNBnd));
            }
        } catch (IllegalArgumentException e10) {
            throw new HicDZW(e10.getMessage(), e10);
        } catch (IllegalStateException e11) {
            throw new HicDZW(e11.getMessage(), e11);
        }
    }

    public static char[] oZ7qYn(MNBnd mNBnd) throws IOException {
        int iOsx7Pl0E = mNBnd.osx7Pl0E();
        if ((iOsx7Pl0E & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i10 = iOsx7Pl0E / 2;
        char[] cArr = new char[i10];
        byte[] bArr = new byte[8];
        int i11 = 0;
        int i12 = 0;
        while (iOsx7Pl0E >= 8) {
            if (AAnYcst.dUI84(mNBnd, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i12] = (char) ((bArr[0] << 8) | (bArr[1] & UByte.MAX_VALUE));
            cArr[i12 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & UByte.MAX_VALUE));
            cArr[i12 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & UByte.MAX_VALUE));
            cArr[i12 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & UByte.MAX_VALUE));
            i12 += 4;
            iOsx7Pl0E -= 8;
        }
        if (iOsx7Pl0E > 0) {
            if (AAnYcst.dUI84(mNBnd, bArr, 0, iOsx7Pl0E) != iOsx7Pl0E) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i13 = i11 + 1;
                int i14 = bArr[i11] << 8;
                i11 += 2;
                cArr[i12] = (char) ((bArr[i13] & UByte.MAX_VALUE) | i14);
                i12++;
            } while (i11 < iOsx7Pl0E);
        }
        if (mNBnd.osx7Pl0E() == 0 && i10 == i12) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    public static int q1ORKN(InputStream inputStream, int i10, boolean z10) throws IOException {
        int i11 = inputStream.read();
        if ((i11 >>> 7) == 0) {
            return i11;
        }
        if (128 == i11) {
            return -1;
        }
        if (i11 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 == i11) {
            throw new IOException("invalid long form definite-length 0xFF");
        }
        int i12 = i11 & 127;
        int i13 = 0;
        int i14 = 0;
        do {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found reading length");
            }
            if ((i13 >>> 23) != 0) {
                throw new IOException("long form definite-length more than 31 bits");
            }
            i13 = (i13 << 8) + i15;
            i14++;
        } while (i14 < i12);
        if (i13 < i10 || z10) {
            return i13;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i13 + " >= " + i10);
    }

    public static byte[] rjljd6i(MNBnd mNBnd, byte[][] bArr) throws IOException {
        int iOsx7Pl0E = mNBnd.osx7Pl0E();
        if (iOsx7Pl0E >= bArr.length) {
            return mNBnd.oZ7qYn();
        }
        byte[] bArr2 = bArr[iOsx7Pl0E];
        if (bArr2 == null) {
            bArr2 = new byte[iOsx7Pl0E];
            bArr[iOsx7Pl0E] = bArr2;
        }
        mNBnd.dUI84(bArr2);
        return bArr2;
    }

    public static int uYRSwDm(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int i12 = inputStream.read();
        if (i12 < 31) {
            if (i12 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        int i13 = i12 & 127;
        if (i13 == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        while ((i12 & 128) != 0) {
            if ((i13 >>> 24) != 0) {
                throw new IOException("Tag number more than 31 bits");
            }
            int i14 = i13 << 7;
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            i13 = i14 | (i15 & 127);
            i12 = i15;
        }
        return i13;
    }

    public AAnYcst eszJ2B0a(W7Cnq5 w7Cnq5) throws HicDZW {
        int iOsx7Pl0E = w7Cnq5.osx7Pl0E();
        AAnYcst[] aAnYcstArr = new AAnYcst[iOsx7Pl0E];
        for (int i10 = 0; i10 != iOsx7Pl0E; i10++) {
            XbU7b xbU7bZDWsfFRp = w7Cnq5.zDWsfFRp(i10);
            if (!(xbU7bZDWsfFRp instanceof AAnYcst)) {
                throw new HicDZW("unknown object encountered in constructed BIT STRING: " + xbU7bZDWsfFRp.getClass());
            }
            aAnYcstArr[i10] = (AAnYcst) xbU7bZDWsfFRp;
        }
        return new BgOcqi(aAnYcstArr);
    }

    public Jg4Z0Io9 ivfTYNl(W7Cnq5 w7Cnq5) throws HicDZW {
        int iOsx7Pl0E = w7Cnq5.osx7Pl0E();
        Jg4Z0Io9[] jg4Z0Io9Arr = new Jg4Z0Io9[iOsx7Pl0E];
        for (int i10 = 0; i10 != iOsx7Pl0E; i10++) {
            XbU7b xbU7bZDWsfFRp = w7Cnq5.zDWsfFRp(i10);
            if (!(xbU7bZDWsfFRp instanceof Jg4Z0Io9)) {
                throw new HicDZW("unknown object encountered in constructed OCTET STRING: " + xbU7bZDWsfFRp.getClass());
            }
            jg4Z0Io9Arr[i10] = (Jg4Z0Io9) xbU7bZDWsfFRp;
        }
        return new ECK8f(jg4Z0Io9Arr);
    }

    public W7Cnq5 jAM6dcNA(MNBnd mNBnd) {
        int iOsx7Pl0E = mNBnd.osx7Pl0E();
        return iOsx7Pl0E < 1 ? new W7Cnq5(0) : new U080F(mNBnd, iOsx7Pl0E, this.vo5p9AUA, this.gmzPK).rJCQt16();
    }

    public RkdvoZ osx7Pl0E(int i10, int i11, int i12) throws IOException {
        MNBnd mNBnd = new MNBnd(this, i12, this.njNibPNp);
        if ((i10 & 224) == 0) {
            return dUI84(i11, mNBnd, this.gmzPK);
        }
        int i13 = i10 & 192;
        if (i13 != 0) {
            return yxejkub(i13, i11, (i10 & 32) != 0, mNBnd);
        }
        if (i11 == 3) {
            return eszJ2B0a(jAM6dcNA(mNBnd));
        }
        if (i11 == 4) {
            return ivfTYNl(jAM6dcNA(mNBnd));
        }
        if (i11 == 8) {
            return IGmZk.eszJ2B0a(jAM6dcNA(mNBnd)).sgXstV();
        }
        if (i11 == 16) {
            if (mNBnd.osx7Pl0E() < 1) {
                return IGmZk.eszJ2B0a;
            }
            return this.vo5p9AUA ? new MkXy0K3(mNBnd.oZ7qYn()) : IGmZk.eszJ2B0a(jAM6dcNA(mNBnd));
        }
        if (i11 == 17) {
            return IGmZk.aXYSYCVY(jAM6dcNA(mNBnd));
        }
        throw new IOException("unknown tag " + i11 + " encountered");
    }

    public int qLLw0g() {
        return q1ORKN(this, this.njNibPNp, false);
    }

    public W7Cnq5 rJCQt16() {
        RkdvoZ rkdvoZUTIfLNK0 = uTIfLNK0();
        if (rkdvoZUTIfLNK0 == null) {
            return new W7Cnq5(0);
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        do {
            w7Cnq5.eszJ2B0a(rkdvoZUTIfLNK0);
            rkdvoZUTIfLNK0 = uTIfLNK0();
        } while (rkdvoZUTIfLNK0 != null);
        return w7Cnq5;
    }

    public RkdvoZ uTIfLNK0() {
        int i10 = read();
        if (i10 <= 0) {
            if (i10 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iUYRSwDm = uYRSwDm(this, i10);
        int iQLLw0g = qLLw0g();
        if (iQLLw0g >= 0) {
            try {
                return osx7Pl0E(i10, iUYRSwDm, iQLLw0g);
            } catch (IllegalArgumentException e10) {
                throw new HicDZW("corrupted stream detected", e10);
            }
        }
        if ((i10 & 32) == 0) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        GMtmhHQ gMtmhHQ = new GMtmhHQ(new F2eIDhA8(this, this.njNibPNp), this.njNibPNp, this.gmzPK);
        int i11 = i10 & 192;
        if (i11 != 0) {
            return gMtmhHQ.eLbhX59K(i11, iUYRSwDm);
        }
        if (iUYRSwDm == 3) {
            return FsJiNjAN.eszJ2B0a(gMtmhHQ);
        }
        if (iUYRSwDm == 4) {
            return ZTkvew3.eszJ2B0a(gMtmhHQ);
        }
        if (iUYRSwDm == 8) {
            return D4KLUvX.eszJ2B0a(gMtmhHQ);
        }
        if (iUYRSwDm == 16) {
            return AL02fFI.eszJ2B0a(gMtmhHQ);
        }
        if (iUYRSwDm == 17) {
            return ZnYtB8l.eszJ2B0a(gMtmhHQ);
        }
        throw new IOException("unknown BER object encountered");
    }

    public RkdvoZ yxejkub(int i10, int i11, boolean z10, MNBnd mNBnd) {
        return !z10 ? AfGFIA.d3penA(i10, i11, mNBnd.oZ7qYn()) : AfGFIA.egsKh(i10, i11, jAM6dcNA(mNBnd));
    }

    public int zPJpxWz() {
        return this.njNibPNp;
    }

    public U080F(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public U080F(InputStream inputStream, int i10, boolean z10) {
        this(inputStream, i10, z10, new byte[11][]);
    }

    public U080F(InputStream inputStream, int i10, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
        this.gmzPK = bArr;
    }

    public U080F(InputStream inputStream, boolean z10) {
        this(inputStream, Sk4GIh.eszJ2B0a(inputStream), z10);
    }

    public U080F(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public U080F(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }
}
