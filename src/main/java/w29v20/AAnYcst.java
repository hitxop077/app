package w29v20;

import java.util.Objects;
import l1vhbl.Gyx10a;
import l1vhbl.HicDZW;
import l1vhbl.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends l1vhbl.MY3jR {

    /* JADX INFO: renamed from: w29v20.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2308AAnYcst implements l1vhbl.MY3jR.XbU7b {
        public final int aXYSYCVY;
        public final SFMiYa.MY3jR eLbhX59K;
        public final Gyx10a eszJ2B0a;

        public final long eLbhX59K(HicDZW hicDZW) {
            while (hicDZW.qLLw0g() < hicDZW.getLength() - 6 && !SFMiYa.oZ7qYn(hicDZW, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K)) {
                hicDZW.q1ORKN(1);
            }
            if (hicDZW.qLLw0g() < hicDZW.getLength() - 6) {
                return this.eLbhX59K.eszJ2B0a;
            }
            hicDZW.q1ORKN((int) (hicDZW.getLength() - hicDZW.qLLw0g()));
            return this.eszJ2B0a.zPJpxWz;
        }

        @Override // l1vhbl.MY3jR.XbU7b
        public l1vhbl.MY3jR.N1vNRFSd eszJ2B0a(HicDZW hicDZW, long j10) {
            long position = hicDZW.getPosition();
            long jELbhX59K = eLbhX59K(hicDZW);
            long jQLLw0g = hicDZW.qLLw0g();
            hicDZW.q1ORKN(Math.max(6, this.eszJ2B0a.eLbhX59K));
            long jELbhX59K2 = eLbhX59K(hicDZW);
            long jQLLw0g2 = hicDZW.qLLw0g();
            if (jELbhX59K > j10 || jELbhX59K2 <= j10) {
                return jELbhX59K2 <= j10 ? l1vhbl.MY3jR.N1vNRFSd.osx7Pl0E(jELbhX59K2, jQLLw0g2) : l1vhbl.MY3jR.N1vNRFSd.zDWsfFRp(jELbhX59K, position);
            }
            return l1vhbl.MY3jR.N1vNRFSd.ivfTYNl(jQLLw0g);
        }

        public C2308AAnYcst(Gyx10a gyx10a, int i10) {
            this.eszJ2B0a = gyx10a;
            this.aXYSYCVY = i10;
            this.eLbhX59K = new SFMiYa.MY3jR();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(final Gyx10a gyx10a, int i10, long j10, long j11) {
        super(new l1vhbl.MY3jR.LNd998w() { // from class: w29v20.MY3jR
            @Override // l1vhbl.MY3jR.LNd998w
            public final long eszJ2B0a(long j12) {
                return gyx10a.rjljd6i(j12);
            }
        }, new C2308AAnYcst(gyx10a, i10), gyx10a.osx7Pl0E(), 0L, gyx10a.zPJpxWz, j10, j11, gyx10a.zDWsfFRp(), Math.max(6, gyx10a.eLbhX59K));
        Objects.requireNonNull(gyx10a);
    }
}
