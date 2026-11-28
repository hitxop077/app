package byve9e8;

import com.google.android.exoplayer2.IGWlX;
import l1vhbl.Lx1jI;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public int aXYSYCVY;
    public int dUI84;
    public long eLbhX59K;
    public int eszJ2B0a;
    public long ivfTYNl;
    public int oZ7qYn;
    public long osx7Pl0E;
    public int rjljd6i;
    public long zDWsfFRp;
    public final int[] zPJpxWz = new int[255];
    public final ZKBAd qLLw0g = new ZKBAd(255);

    public void aXYSYCVY() {
        this.eszJ2B0a = 0;
        this.aXYSYCVY = 0;
        this.eLbhX59K = 0L;
        this.zDWsfFRp = 0L;
        this.ivfTYNl = 0L;
        this.osx7Pl0E = 0L;
        this.dUI84 = 0;
        this.oZ7qYn = 0;
        this.rjljd6i = 0;
    }

    public boolean eLbhX59K(l1vhbl.HicDZW hicDZW) {
        return zDWsfFRp(hicDZW, -1L);
    }

    public boolean eszJ2B0a(l1vhbl.HicDZW hicDZW, boolean z10) throws IGWlX {
        aXYSYCVY();
        this.qLLw0g.myMyVU(27);
        if (!Lx1jI.aXYSYCVY(hicDZW, this.qLLw0g.zDWsfFRp(), 0, 27, z10) || this.qLLw0g.fk0tr() != 1332176723) {
            return false;
        }
        int iJdF33N = this.qLLw0g.jdF33N();
        this.eszJ2B0a = iJdF33N;
        if (iJdF33N != 0) {
            if (z10) {
                return false;
            }
            throw IGWlX.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.aXYSYCVY = this.qLLw0g.jdF33N();
        this.eLbhX59K = this.qLLw0g.jAM6dcNA();
        this.zDWsfFRp = this.qLLw0g.oyaOvpOs();
        this.ivfTYNl = this.qLLw0g.oyaOvpOs();
        this.osx7Pl0E = this.qLLw0g.oyaOvpOs();
        int iJdF33N2 = this.qLLw0g.jdF33N();
        this.dUI84 = iJdF33N2;
        this.oZ7qYn = iJdF33N2 + 27;
        this.qLLw0g.myMyVU(iJdF33N2);
        if (!Lx1jI.aXYSYCVY(hicDZW, this.qLLw0g.zDWsfFRp(), 0, this.dUI84, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.dUI84; i10++) {
            this.zPJpxWz[i10] = this.qLLw0g.jdF33N();
            this.rjljd6i += this.zPJpxWz[i10];
        }
        return true;
    }

    public boolean zDWsfFRp(l1vhbl.HicDZW hicDZW, long j10) {
        t3jmd7k.MY3jR.eszJ2B0a(hicDZW.getPosition() == hicDZW.qLLw0g());
        this.qLLw0g.myMyVU(4);
        while (true) {
            if ((j10 != -1 && hicDZW.getPosition() + 4 >= j10) || !Lx1jI.aXYSYCVY(hicDZW, this.qLLw0g.zDWsfFRp(), 0, 4, true)) {
                break;
            }
            this.qLLw0g.fIz14cTt(0);
            if (this.qLLw0g.fk0tr() == 1332176723) {
                hicDZW.zPJpxWz();
                return true;
            }
            hicDZW.uTIfLNK0(1);
        }
        do {
            if (j10 != -1 && hicDZW.getPosition() >= j10) {
                break;
            }
        } while (hicDZW.eszJ2B0a(1) != -1);
        return false;
    }
}
