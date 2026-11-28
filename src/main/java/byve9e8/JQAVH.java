package byve9e8;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.Arrays;
import l1vhbl.PGzD6265;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends HicDZW {
    public PGzD6265.AAnYcst jAM6dcNA;
    public boolean mTWLV;
    public PGzD6265.LNd998w rJCQt16;
    public MY3jR uYRSwDm;
    public int yxejkub;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final PGzD6265.AAnYcst aXYSYCVY;
        public final byte[] eLbhX59K;
        public final PGzD6265.LNd998w eszJ2B0a;
        public final int ivfTYNl;
        public final PGzD6265.RFQ3AA8[] zDWsfFRp;

        public MY3jR(PGzD6265.LNd998w lNd998w, PGzD6265.AAnYcst aAnYcst, byte[] bArr, PGzD6265.RFQ3AA8[] rfq3aa8Arr, int i10) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = bArr;
            this.zDWsfFRp = rfq3aa8Arr;
            this.ivfTYNl = i10;
        }
    }

    public static boolean jAM6dcNA(ZKBAd zKBAd) {
        try {
            return PGzD6265.uTIfLNK0(1, zKBAd, true);
        } catch (IGWlX unused) {
            return false;
        }
    }

    public static int mTWLV(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static void uYRSwDm(ZKBAd zKBAd, long j10) {
        if (zKBAd.aXYSYCVY() < zKBAd.osx7Pl0E() + 4) {
            zKBAd.sgXstV(Arrays.copyOf(zKBAd.zDWsfFRp(), zKBAd.osx7Pl0E() + 4));
        } else {
            zKBAd.aNB31q(zKBAd.osx7Pl0E() + 4);
        }
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        bArrZDWsfFRp[zKBAd.osx7Pl0E() - 4] = (byte) (j10 & 255);
        bArrZDWsfFRp[zKBAd.osx7Pl0E() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrZDWsfFRp[zKBAd.osx7Pl0E() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrZDWsfFRp[zKBAd.osx7Pl0E() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    public static int yxejkub(byte b10, MY3jR mY3jR) {
        return !mY3jR.zDWsfFRp[mTWLV(b10, mY3jR.ivfTYNl, 1)].eszJ2B0a ? mY3jR.eszJ2B0a.dUI84 : mY3jR.eszJ2B0a.oZ7qYn;
    }

    @Override // byve9e8.HicDZW
    public void ivfTYNl(long j10) {
        super.ivfTYNl(j10);
        this.mTWLV = j10 != 0;
        PGzD6265.LNd998w lNd998w = this.rJCQt16;
        this.yxejkub = lNd998w != null ? lNd998w.dUI84 : 0;
    }

    @Override // byve9e8.HicDZW
    public long osx7Pl0E(ZKBAd zKBAd) {
        if ((zKBAd.zDWsfFRp()[0] & 1) == 1) {
            return -1L;
        }
        int iYxejkub = yxejkub(zKBAd.zDWsfFRp()[0], (MY3jR) t3jmd7k.MY3jR.oZ7qYn(this.uYRSwDm));
        long j10 = this.mTWLV ? (this.yxejkub + iYxejkub) / 4 : 0;
        uYRSwDm(zKBAd, j10);
        this.mTWLV = true;
        this.yxejkub = iYxejkub;
        return j10;
    }

    @Override // byve9e8.HicDZW
    public void q1ORKN(boolean z10) {
        super.q1ORKN(z10);
        if (z10) {
            this.uYRSwDm = null;
            this.rJCQt16 = null;
            this.jAM6dcNA = null;
        }
        this.yxejkub = 0;
        this.mTWLV = false;
    }

    public MY3jR rJCQt16(ZKBAd zKBAd) throws IGWlX {
        PGzD6265.LNd998w lNd998w = this.rJCQt16;
        if (lNd998w == null) {
            this.rJCQt16 = PGzD6265.qLLw0g(zKBAd);
            return null;
        }
        PGzD6265.AAnYcst aAnYcst = this.jAM6dcNA;
        if (aAnYcst == null) {
            this.jAM6dcNA = PGzD6265.rjljd6i(zKBAd);
            return null;
        }
        byte[] bArr = new byte[zKBAd.osx7Pl0E()];
        System.arraycopy(zKBAd.zDWsfFRp(), 0, bArr, 0, zKBAd.osx7Pl0E());
        PGzD6265.RFQ3AA8[] rfq3aa8ArrQ1ORKN = PGzD6265.q1ORKN(zKBAd, lNd998w.aXYSYCVY);
        return new MY3jR(lNd998w, aAnYcst, bArr, rfq3aa8ArrQ1ORKN, PGzD6265.eszJ2B0a(rfq3aa8ArrQ1ORKN.length - 1));
    }

    @Override // byve9e8.HicDZW
    public boolean rjljd6i(ZKBAd zKBAd, long j10, HicDZW.AAnYcst aAnYcst) throws IGWlX {
        if (this.uYRSwDm != null) {
            t3jmd7k.MY3jR.ivfTYNl(aAnYcst.eszJ2B0a);
            return false;
        }
        MY3jR mY3jRRJCQt16 = rJCQt16(zKBAd);
        this.uYRSwDm = mY3jRRJCQt16;
        if (mY3jRRJCQt16 == null) {
            return true;
        }
        PGzD6265.LNd998w lNd998w = mY3jRRJCQt16.eszJ2B0a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(lNd998w.zPJpxWz);
        arrayList.add(mY3jRRJCQt16.eLbhX59K);
        aAnYcst.eszJ2B0a = new LzHtV.AAnYcst().pXVfQS("audio/vorbis").z3luKc(lNd998w.ivfTYNl).wZvYQ(lNd998w.zDWsfFRp).egsKh(lNd998w.aXYSYCVY).baBvqf(lNd998w.eLbhX59K).hOK23P5(arrayList).jNLC3lHE(PGzD6265.eLbhX59K(UhFXwfhx.copyOf(mY3jRRJCQt16.aXYSYCVY.aXYSYCVY))).gA0EO();
        return true;
    }
}
