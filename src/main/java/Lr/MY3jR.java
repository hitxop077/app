package Lr;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements AAnYcst {
    public long[] eszJ2B0a;

    @Override // Lr.AAnYcst
    public void aXYSYCVY(long j10, byte[] bArr) {
        long[] jArrQ1ORKN = LNd998w.q1ORKN();
        if (j10 > 0) {
            long[] jArr = new long[2];
            LNd998w.osx7Pl0E(this.eszJ2B0a, jArr);
            do {
                if ((1 & j10) != 0) {
                    LNd998w.zPJpxWz(jArrQ1ORKN, jArr);
                }
                LNd998w.uTIfLNK0(jArr, jArr);
                j10 >>>= 1;
            } while (j10 > 0);
        }
        LNd998w.aXYSYCVY(jArrQ1ORKN, bArr);
    }

    @Override // Lr.AAnYcst
    public void eszJ2B0a(byte[] bArr) {
        this.eszJ2B0a = LNd998w.zDWsfFRp(bArr);
    }
}
