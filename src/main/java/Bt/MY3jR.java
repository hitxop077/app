package Bt;

import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public int dUI84;
    public boolean ivfTYNl;
    public int oZ7qYn;
    public long osx7Pl0E;
    public InputStream zDWsfFRp;
    public final byte[] eszJ2B0a = new byte[4160];
    public final int[] aXYSYCVY = new int[1040];
    public final HicDZW eLbhX59K = new HicDZW();
    public int rjljd6i = 0;

    public static void aXYSYCVY(MY3jR mY3jR) throws IOException {
        InputStream inputStream = mY3jR.zDWsfFRp;
        mY3jR.zDWsfFRp = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public static void dUI84(MY3jR mY3jR) {
        int i10 = (64 - mY3jR.dUI84) & 7;
        if (i10 != 0 && rjljd6i(mY3jR, i10) != 0) {
            throw new RFQ3AA8("Corrupted padding bits");
        }
    }

    public static void eLbhX59K(MY3jR mY3jR, byte[] bArr, int i10, int i11) {
        if ((mY3jR.dUI84 & 7) != 0) {
            throw new RFQ3AA8("Unaligned copyBytes");
        }
        while (true) {
            int i12 = mY3jR.dUI84;
            if (i12 == 64 || i11 == 0) {
                break;
            }
            bArr[i10] = (byte) (mY3jR.osx7Pl0E >>> i12);
            mY3jR.dUI84 = i12 + 8;
            i11--;
            i10++;
        }
        if (i11 == 0) {
            return;
        }
        int iMin = Math.min(osx7Pl0E(mY3jR), i11 >> 2);
        if (iMin > 0) {
            int i13 = iMin << 2;
            System.arraycopy(mY3jR.eszJ2B0a, mY3jR.oZ7qYn << 2, bArr, i10, i13);
            i10 += i13;
            i11 -= i13;
            mY3jR.oZ7qYn += iMin;
        }
        if (i11 == 0) {
            return;
        }
        if (osx7Pl0E(mY3jR) <= 0) {
            while (i11 > 0) {
                try {
                    int i14 = mY3jR.zDWsfFRp.read(bArr, i10, i11);
                    if (i14 == -1) {
                        throw new RFQ3AA8("Unexpected end of input");
                    }
                    i10 += i14;
                    i11 -= i14;
                } catch (IOException e10) {
                    throw new RFQ3AA8("Failed to read input", e10);
                }
            }
            return;
        }
        zDWsfFRp(mY3jR);
        while (i11 != 0) {
            long j10 = mY3jR.osx7Pl0E;
            int i15 = mY3jR.dUI84;
            bArr[i10] = (byte) (j10 >>> i15);
            mY3jR.dUI84 = i15 + 8;
            i11--;
            i10++;
        }
        eszJ2B0a(mY3jR, false);
    }

    public static void eszJ2B0a(MY3jR mY3jR, boolean z10) {
        if (mY3jR.ivfTYNl) {
            int i10 = ((mY3jR.oZ7qYn << 2) + ((mY3jR.dUI84 + 7) >> 3)) - 8;
            int i11 = mY3jR.rjljd6i;
            if (i10 > i11) {
                throw new RFQ3AA8("Read after end");
            }
            if (z10 && i10 != i11) {
                throw new RFQ3AA8("Unused bytes after end");
            }
        }
    }

    public static void ivfTYNl(MY3jR mY3jR, InputStream inputStream) {
        if (mY3jR.zDWsfFRp != null) {
            throw new IllegalStateException("Bit reader already has associated input stream");
        }
        HicDZW.aXYSYCVY(mY3jR.eLbhX59K, mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
        mY3jR.zDWsfFRp = inputStream;
        mY3jR.osx7Pl0E = 0L;
        mY3jR.dUI84 = 64;
        mY3jR.oZ7qYn = RedirectTrail.MAX_SERIALIZED_LEN;
        mY3jR.ivfTYNl = false;
        oZ7qYn(mY3jR);
    }

    public static void oZ7qYn(MY3jR mY3jR) {
        zPJpxWz(mY3jR);
        eszJ2B0a(mY3jR, false);
        zDWsfFRp(mY3jR);
        zDWsfFRp(mY3jR);
    }

    public static int osx7Pl0E(MY3jR mY3jR) {
        return (mY3jR.ivfTYNl ? (mY3jR.rjljd6i + 3) >> 2 : RedirectTrail.MAX_SERIALIZED_LEN) - mY3jR.oZ7qYn;
    }

    public static void qLLw0g(MY3jR mY3jR) {
        if (mY3jR.dUI84 == 64) {
            oZ7qYn(mY3jR);
        }
    }

    public static int rjljd6i(MY3jR mY3jR, int i10) {
        zDWsfFRp(mY3jR);
        long j10 = mY3jR.osx7Pl0E;
        int i11 = mY3jR.dUI84;
        int i12 = ((int) (j10 >>> i11)) & ((1 << i10) - 1);
        mY3jR.dUI84 = i11 + i10;
        return i12;
    }

    public static void zDWsfFRp(MY3jR mY3jR) {
        int i10 = mY3jR.dUI84;
        if (i10 >= 32) {
            int[] iArr = mY3jR.aXYSYCVY;
            int i11 = mY3jR.oZ7qYn;
            mY3jR.oZ7qYn = i11 + 1;
            mY3jR.osx7Pl0E = (((long) iArr[i11]) << 32) | (mY3jR.osx7Pl0E >>> 32);
            mY3jR.dUI84 = i10 - 32;
        }
    }

    public static void zPJpxWz(MY3jR mY3jR) {
        int i10 = mY3jR.oZ7qYn;
        if (i10 <= 1015) {
            return;
        }
        if (mY3jR.ivfTYNl) {
            if (osx7Pl0E(mY3jR) < -2) {
                throw new RFQ3AA8("No more input");
            }
            return;
        }
        int i11 = i10 << 2;
        int i12 = 4096 - i11;
        byte[] bArr = mY3jR.eszJ2B0a;
        System.arraycopy(bArr, i11, bArr, 0, i12);
        mY3jR.oZ7qYn = 0;
        while (i12 < 4096) {
            try {
                int i13 = mY3jR.zDWsfFRp.read(mY3jR.eszJ2B0a, i12, 4096 - i12);
                if (i13 <= 0) {
                    mY3jR.ivfTYNl = true;
                    mY3jR.rjljd6i = i12;
                    i12 += 3;
                    break;
                }
                i12 += i13;
            } catch (IOException e10) {
                throw new RFQ3AA8("Failed to read input", e10);
            }
        }
        HicDZW.eszJ2B0a(mY3jR.eLbhX59K, i12 >> 2);
    }
}
