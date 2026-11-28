package l1vhbl;

import com.google.android.exoplayer2.OhhnIqrf;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements HicDZW {
    public final ay2txtgj.Bv3FS aXYSYCVY;
    public int dUI84;
    public final long eLbhX59K;
    public int osx7Pl0E;
    public long zDWsfFRp;
    public byte[] ivfTYNl = new byte[65536];
    public final byte[] eszJ2B0a = new byte[4096];

    static {
        OhhnIqrf.eszJ2B0a("goog.exo.extractor");
    }

    public N1vNRFSd(ay2txtgj.Bv3FS bv3FS, long j10, long j11) {
        this.aXYSYCVY = bv3FS;
        this.zDWsfFRp = j10;
        this.eLbhX59K = j11;
    }

    @Override // l1vhbl.HicDZW
    public int eszJ2B0a(int i10) throws EOFException, InterruptedIOException {
        int iRtsRj = rtsRj(i10);
        if (iRtsRj == 0) {
            byte[] bArr = this.eszJ2B0a;
            iRtsRj = jAM6dcNA(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        yxejkub(iRtsRj);
        return iRtsRj;
    }

    @Override // l1vhbl.HicDZW
    public long getLength() {
        return this.eLbhX59K;
    }

    @Override // l1vhbl.HicDZW
    public long getPosition() {
        return this.zDWsfFRp;
    }

    @Override // l1vhbl.HicDZW
    public boolean ivfTYNl(byte[] bArr, int i10, int i11, boolean z10) throws EOFException, InterruptedIOException {
        int iRJCQt16 = rJCQt16(bArr, i10, i11);
        while (iRJCQt16 < i11 && iRJCQt16 != -1) {
            iRJCQt16 = jAM6dcNA(bArr, i10, i11, iRJCQt16, z10);
        }
        yxejkub(iRJCQt16);
        return iRJCQt16 != -1;
    }

    public final int jAM6dcNA(byte[] bArr, int i10, int i11, int i12, boolean z10) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.aXYSYCVY.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    public final void mTWLV(int i10) {
        int i11 = this.osx7Pl0E + i10;
        byte[] bArr = this.ivfTYNl;
        if (i11 > bArr.length) {
            this.ivfTYNl = Arrays.copyOf(this.ivfTYNl, YcaGN.mTWLV(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    public final void n84TFkA9(int i10) {
        int i11 = this.dUI84 - i10;
        this.dUI84 = i11;
        this.osx7Pl0E = 0;
        byte[] bArr = this.ivfTYNl;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.ivfTYNl = bArr2;
    }

    @Override // l1vhbl.HicDZW
    public void oZ7qYn(byte[] bArr, int i10, int i11) {
        rjljd6i(bArr, i10, i11, false);
    }

    @Override // l1vhbl.HicDZW
    public int osx7Pl0E(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        N1vNRFSd n1vNRFSd;
        int iMin;
        mTWLV(i11);
        int i12 = this.dUI84;
        int i13 = this.osx7Pl0E;
        int i14 = i12 - i13;
        if (i14 == 0) {
            n1vNRFSd = this;
            iMin = n1vNRFSd.jAM6dcNA(this.ivfTYNl, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            n1vNRFSd.dUI84 += iMin;
        } else {
            n1vNRFSd = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(n1vNRFSd.ivfTYNl, n1vNRFSd.osx7Pl0E, bArr, i10, iMin);
        n1vNRFSd.osx7Pl0E += iMin;
        return iMin;
    }

    public boolean oyaOvpOs(int i10, boolean z10) throws EOFException, InterruptedIOException {
        int iRtsRj = rtsRj(i10);
        while (iRtsRj < i10 && iRtsRj != -1) {
            iRtsRj = jAM6dcNA(this.eszJ2B0a, -iRtsRj, Math.min(i10, this.eszJ2B0a.length + iRtsRj), iRtsRj, z10);
        }
        yxejkub(iRtsRj);
        return iRtsRj != -1;
    }

    @Override // l1vhbl.HicDZW
    public void q1ORKN(int i10) throws EOFException, InterruptedIOException {
        uYRSwDm(i10, false);
    }

    @Override // l1vhbl.HicDZW
    public long qLLw0g() {
        return this.zDWsfFRp + ((long) this.osx7Pl0E);
    }

    public final int rJCQt16(byte[] bArr, int i10, int i11) {
        int i12 = this.dUI84;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.ivfTYNl, 0, bArr, i10, iMin);
        n84TFkA9(iMin);
        return iMin;
    }

    @Override // l1vhbl.HicDZW, ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        int iRJCQt16 = rJCQt16(bArr, i10, i11);
        if (iRJCQt16 == 0) {
            iRJCQt16 = jAM6dcNA(bArr, i10, i11, 0, true);
        }
        yxejkub(iRJCQt16);
        return iRJCQt16;
    }

    @Override // l1vhbl.HicDZW
    public void readFully(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        ivfTYNl(bArr, i10, i11, false);
    }

    @Override // l1vhbl.HicDZW
    public boolean rjljd6i(byte[] bArr, int i10, int i11, boolean z10) {
        if (!uYRSwDm(i11, z10)) {
            return false;
        }
        System.arraycopy(this.ivfTYNl, this.osx7Pl0E - i11, bArr, i10, i11);
        return true;
    }

    public final int rtsRj(int i10) {
        int iMin = Math.min(this.dUI84, i10);
        n84TFkA9(iMin);
        return iMin;
    }

    @Override // l1vhbl.HicDZW
    public void uTIfLNK0(int i10) throws EOFException, InterruptedIOException {
        oyaOvpOs(i10, false);
    }

    @Override // l1vhbl.HicDZW
    public boolean uYRSwDm(int i10, boolean z10) throws EOFException, InterruptedIOException {
        mTWLV(i10);
        int iJAM6dcNA = this.dUI84 - this.osx7Pl0E;
        while (iJAM6dcNA < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iJAM6dcNA = jAM6dcNA(this.ivfTYNl, this.osx7Pl0E, i11, iJAM6dcNA, z11);
            if (iJAM6dcNA == -1) {
                return false;
            }
            this.dUI84 = this.osx7Pl0E + iJAM6dcNA;
            i10 = i11;
            z10 = z11;
        }
        this.osx7Pl0E += i10;
        return true;
    }

    public final void yxejkub(int i10) {
        if (i10 != -1) {
            this.zDWsfFRp += (long) i10;
        }
    }

    @Override // l1vhbl.HicDZW
    public void zPJpxWz() {
        this.osx7Pl0E = 0;
    }
}
