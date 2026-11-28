package xpdab8y;

import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ extends l1vhbl.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements l1vhbl.MY3jR.XbU7b {
        public final t3jmd7k.ZKBAd aXYSYCVY = new t3jmd7k.ZKBAd();
        public final int eLbhX59K;
        public final QChIE25g eszJ2B0a;
        public final int zDWsfFRp;

        public MY3jR(int i10, QChIE25g qChIE25g, int i11) {
            this.eLbhX59K = i10;
            this.eszJ2B0a = qChIE25g;
            this.zDWsfFRp = i11;
        }

        @Override // l1vhbl.MY3jR.XbU7b
        public void aXYSYCVY() {
            this.aXYSYCVY.sgXstV(YcaGN.osx7Pl0E);
        }

        public final l1vhbl.MY3jR.N1vNRFSd eLbhX59K(t3jmd7k.ZKBAd zKBAd, long j10, long j11) {
            int iEszJ2B0a;
            int iEszJ2B0a2;
            int iOsx7Pl0E = zKBAd.osx7Pl0E();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (zKBAd.eszJ2B0a() >= 188 && (iEszJ2B0a2 = (iEszJ2B0a = RNKsLmd.eszJ2B0a(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), iOsx7Pl0E)) + 188) <= iOsx7Pl0E) {
                long jELbhX59K = RNKsLmd.eLbhX59K(zKBAd, iEszJ2B0a, this.eLbhX59K);
                if (jELbhX59K != -9223372036854775807L) {
                    long jAXYSYCVY = this.eszJ2B0a.aXYSYCVY(jELbhX59K);
                    if (jAXYSYCVY > j10) {
                        return j14 == -9223372036854775807L ? l1vhbl.MY3jR.N1vNRFSd.zDWsfFRp(jAXYSYCVY, j11) : l1vhbl.MY3jR.N1vNRFSd.ivfTYNl(j11 + j13);
                    }
                    if (100000 + jAXYSYCVY > j10) {
                        return l1vhbl.MY3jR.N1vNRFSd.ivfTYNl(j11 + ((long) iEszJ2B0a));
                    }
                    j13 = iEszJ2B0a;
                    j14 = jAXYSYCVY;
                }
                zKBAd.fIz14cTt(iEszJ2B0a2);
                j12 = iEszJ2B0a2;
            }
            return j14 != -9223372036854775807L ? l1vhbl.MY3jR.N1vNRFSd.osx7Pl0E(j14, j11 + j12) : l1vhbl.MY3jR.N1vNRFSd.zDWsfFRp;
        }

        @Override // l1vhbl.MY3jR.XbU7b
        public l1vhbl.MY3jR.N1vNRFSd eszJ2B0a(l1vhbl.HicDZW hicDZW, long j10) {
            long position = hicDZW.getPosition();
            int iMin = (int) Math.min(this.zDWsfFRp, hicDZW.getLength() - position);
            this.aXYSYCVY.myMyVU(iMin);
            hicDZW.oZ7qYn(this.aXYSYCVY.zDWsfFRp(), 0, iMin);
            return eLbhX59K(this.aXYSYCVY, j10, position);
        }
    }

    public GMtmhHQ(QChIE25g qChIE25g, long j10, long j11, int i10, int i11) {
        super(new l1vhbl.MY3jR.AAnYcst(), new MY3jR(i10, qChIE25g, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
