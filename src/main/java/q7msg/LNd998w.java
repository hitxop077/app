package q7msg;

import android.util.Pair;
import com.google.android.exoplayer2.IGWlX;
import l1vhbl.HicDZW;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final long aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, long j10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
        }

        public static MY3jR eszJ2B0a(HicDZW hicDZW, ZKBAd zKBAd) {
            hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 8);
            zKBAd.fIz14cTt(0);
            return new MY3jR(zKBAd.uYRSwDm(), zKBAd.oyaOvpOs());
        }
    }

    public static RFQ3AA8 aXYSYCVY(HicDZW hicDZW) throws IGWlX {
        byte[] bArr;
        ZKBAd zKBAd = new ZKBAd(16);
        MY3jR mY3jRZDWsfFRp = zDWsfFRp(1718449184, hicDZW, zKBAd);
        t3jmd7k.MY3jR.osx7Pl0E(mY3jRZDWsfFRp.aXYSYCVY >= 16);
        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 16);
        zKBAd.fIz14cTt(0);
        int iBsO5Vo = zKBAd.bsO5Vo();
        int iBsO5Vo2 = zKBAd.bsO5Vo();
        int iN84TFkA9 = zKBAd.n84TFkA9();
        int iN84TFkA10 = zKBAd.n84TFkA9();
        int iBsO5Vo3 = zKBAd.bsO5Vo();
        int iBsO5Vo4 = zKBAd.bsO5Vo();
        int i10 = ((int) mY3jRZDWsfFRp.aXYSYCVY) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            hicDZW.oZ7qYn(bArr, 0, i10);
        } else {
            bArr = YcaGN.osx7Pl0E;
        }
        byte[] bArr2 = bArr;
        hicDZW.uTIfLNK0((int) (hicDZW.qLLw0g() - hicDZW.getPosition()));
        return new RFQ3AA8(iBsO5Vo, iBsO5Vo2, iN84TFkA9, iN84TFkA10, iBsO5Vo3, iBsO5Vo4, bArr2);
    }

    public static long eLbhX59K(HicDZW hicDZW) {
        ZKBAd zKBAd = new ZKBAd(8);
        MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(hicDZW, zKBAd);
        if (mY3jREszJ2B0a.eszJ2B0a != 1685272116) {
            hicDZW.zPJpxWz();
            return -1L;
        }
        hicDZW.q1ORKN(8);
        zKBAd.fIz14cTt(0);
        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 8);
        long jJAM6dcNA = zKBAd.jAM6dcNA();
        hicDZW.uTIfLNK0(((int) mY3jREszJ2B0a.aXYSYCVY) + 8);
        return jJAM6dcNA;
    }

    public static boolean eszJ2B0a(HicDZW hicDZW) {
        ZKBAd zKBAd = new ZKBAd(8);
        int i10 = MY3jR.eszJ2B0a(hicDZW, zKBAd).eszJ2B0a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, 4);
        zKBAd.fIz14cTt(0);
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (iUYRSwDm == 1463899717) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(34);
        sb2.append("Unsupported form type: ");
        sb2.append(iUYRSwDm);
        O5Z56VT6.eLbhX59K("WavHeaderReader", sb2.toString());
        return false;
    }

    public static Pair ivfTYNl(HicDZW hicDZW) throws IGWlX {
        hicDZW.zPJpxWz();
        MY3jR mY3jRZDWsfFRp = zDWsfFRp(1684108385, hicDZW, new ZKBAd(8));
        hicDZW.uTIfLNK0(8);
        return Pair.create(Long.valueOf(hicDZW.getPosition()), Long.valueOf(mY3jRZDWsfFRp.aXYSYCVY));
    }

    public static MY3jR zDWsfFRp(int i10, HicDZW hicDZW, ZKBAd zKBAd) throws IGWlX {
        MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(hicDZW, zKBAd);
        while (true) {
            int i11 = mY3jREszJ2B0a.eszJ2B0a;
            if (i11 == i10) {
                return mY3jREszJ2B0a;
            }
            StringBuilder sb2 = new StringBuilder(39);
            sb2.append("Ignoring unknown WAV chunk: ");
            sb2.append(i11);
            O5Z56VT6.rjljd6i("WavHeaderReader", sb2.toString());
            long j10 = mY3jREszJ2B0a.aXYSYCVY + 8;
            if (j10 > 2147483647L) {
                int i12 = mY3jREszJ2B0a.eszJ2B0a;
                StringBuilder sb3 = new StringBuilder(51);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i12);
                throw IGWlX.createForUnsupportedContainerFeature(sb3.toString());
            }
            hicDZW.uTIfLNK0((int) j10);
            mY3jREszJ2B0a = MY3jR.eszJ2B0a(hicDZW, zKBAd);
        }
    }
}
