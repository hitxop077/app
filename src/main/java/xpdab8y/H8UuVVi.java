package xpdab8y;

import kotlin.UByte;
import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi extends l1vhbl.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements l1vhbl.MY3jR.XbU7b {
        public final t3jmd7k.ZKBAd aXYSYCVY;
        public final QChIE25g eszJ2B0a;

        public static void zDWsfFRp(t3jmd7k.ZKBAd zKBAd) {
            int iQLLw0g;
            int iOsx7Pl0E = zKBAd.osx7Pl0E();
            if (zKBAd.eszJ2B0a() < 10) {
                zKBAd.fIz14cTt(iOsx7Pl0E);
                return;
            }
            zKBAd.sVizei(9);
            int iJdF33N = zKBAd.jdF33N() & 7;
            if (zKBAd.eszJ2B0a() < iJdF33N) {
                zKBAd.fIz14cTt(iOsx7Pl0E);
                return;
            }
            zKBAd.sVizei(iJdF33N);
            if (zKBAd.eszJ2B0a() < 4) {
                zKBAd.fIz14cTt(iOsx7Pl0E);
                return;
            }
            if (H8UuVVi.qLLw0g(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl()) == 443) {
                zKBAd.sVizei(4);
                int iD3penA = zKBAd.d3penA();
                if (zKBAd.eszJ2B0a() < iD3penA) {
                    zKBAd.fIz14cTt(iOsx7Pl0E);
                    return;
                }
                zKBAd.sVizei(iD3penA);
            }
            while (zKBAd.eszJ2B0a() >= 4 && (iQLLw0g = H8UuVVi.qLLw0g(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl())) != 442 && iQLLw0g != 441 && (iQLLw0g >>> 8) == 1) {
                zKBAd.sVizei(4);
                if (zKBAd.eszJ2B0a() < 2) {
                    zKBAd.fIz14cTt(iOsx7Pl0E);
                    return;
                }
                zKBAd.fIz14cTt(Math.min(zKBAd.osx7Pl0E(), zKBAd.ivfTYNl() + zKBAd.d3penA()));
            }
        }

        @Override // l1vhbl.MY3jR.XbU7b
        public void aXYSYCVY() {
            this.aXYSYCVY.sgXstV(YcaGN.osx7Pl0E);
        }

        public final l1vhbl.MY3jR.N1vNRFSd eLbhX59K(t3jmd7k.ZKBAd zKBAd, long j10, long j11) {
            int iIvfTYNl = -1;
            int iIvfTYNl2 = -1;
            long j12 = -9223372036854775807L;
            while (zKBAd.eszJ2B0a() >= 4) {
                if (H8UuVVi.qLLw0g(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl()) != 442) {
                    zKBAd.sVizei(1);
                } else {
                    zKBAd.sVizei(4);
                    long jQ1ORKN = LksRT6.q1ORKN(zKBAd);
                    if (jQ1ORKN != -9223372036854775807L) {
                        long jAXYSYCVY = this.eszJ2B0a.aXYSYCVY(jQ1ORKN);
                        if (jAXYSYCVY > j10) {
                            return j12 == -9223372036854775807L ? l1vhbl.MY3jR.N1vNRFSd.zDWsfFRp(jAXYSYCVY, j11) : l1vhbl.MY3jR.N1vNRFSd.ivfTYNl(j11 + ((long) iIvfTYNl2));
                        }
                        if (100000 + jAXYSYCVY > j10) {
                            return l1vhbl.MY3jR.N1vNRFSd.ivfTYNl(j11 + ((long) zKBAd.ivfTYNl()));
                        }
                        iIvfTYNl2 = zKBAd.ivfTYNl();
                        j12 = jAXYSYCVY;
                    }
                    zDWsfFRp(zKBAd);
                    iIvfTYNl = zKBAd.ivfTYNl();
                }
            }
            return j12 != -9223372036854775807L ? l1vhbl.MY3jR.N1vNRFSd.osx7Pl0E(j12, j11 + ((long) iIvfTYNl)) : l1vhbl.MY3jR.N1vNRFSd.zDWsfFRp;
        }

        @Override // l1vhbl.MY3jR.XbU7b
        public l1vhbl.MY3jR.N1vNRFSd eszJ2B0a(l1vhbl.HicDZW hicDZW, long j10) {
            long position = hicDZW.getPosition();
            int iMin = (int) Math.min(20000L, hicDZW.getLength() - position);
            this.aXYSYCVY.myMyVU(iMin);
            hicDZW.oZ7qYn(this.aXYSYCVY.zDWsfFRp(), 0, iMin);
            return eLbhX59K(this.aXYSYCVY, j10, position);
        }

        public AAnYcst(QChIE25g qChIE25g) {
            this.eszJ2B0a = qChIE25g;
            this.aXYSYCVY = new t3jmd7k.ZKBAd();
        }
    }

    public H8UuVVi(QChIE25g qChIE25g, long j10, long j11) {
        super(new l1vhbl.MY3jR.AAnYcst(), new AAnYcst(qChIE25g), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    public static int qLLw0g(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 24) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
    }
}
