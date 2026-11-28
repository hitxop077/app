package j5fm6f;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import l1vhbl.H8UuVVi;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements W7Cnq5 {
    public final long[] aXYSYCVY;
    public final long eLbhX59K;
    public final long[] eszJ2B0a;

    public RFQ3AA8(long[] jArr, long[] jArr2, long j10) {
        this.eszJ2B0a = jArr;
        this.aXYSYCVY = jArr2;
        this.eLbhX59K = j10 == -9223372036854775807L ? YcaGN.asrpyB(jArr2[jArr2.length - 1]) : j10;
    }

    public static Pair aXYSYCVY(long j10, long[] jArr, long[] jArr2) {
        int iRjljd6i = YcaGN.rjljd6i(jArr, j10, true, true);
        long j11 = jArr[iRjljd6i];
        long j12 = jArr2[iRjljd6i];
        int i10 = iRjljd6i + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    public static RFQ3AA8 eszJ2B0a(long j10, MlltFrame mlltFrame, long j11) {
        int length = mlltFrame.xINpNt2d.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (mlltFrame.gmzPK + mlltFrame.xINpNt2d[i12]);
            j12 += (long) (mlltFrame.zYD7SXW6 + mlltFrame.fdmP9GD[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new RFQ3AA8(jArr, jArr2, j11);
    }

    @Override // j5fm6f.W7Cnq5
    public long dUI84() {
        return -1L;
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        Pair pairAXYSYCVY = aXYSYCVY(YcaGN.rD35B(YcaGN.rJCQt16(j10, 0L, this.eLbhX59K)), this.aXYSYCVY, this.eszJ2B0a);
        return new XR9Xco.MY3jR(new H8UuVVi(YcaGN.asrpyB(((Long) pairAXYSYCVY.first).longValue()), ((Long) pairAXYSYCVY.second).longValue()));
    }

    @Override // j5fm6f.W7Cnq5
    public long oZ7qYn(long j10) {
        return YcaGN.asrpyB(((Long) aXYSYCVY(j10, this.eszJ2B0a, this.aXYSYCVY).second).longValue());
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.eLbhX59K;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }
}
