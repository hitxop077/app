package q7msg;

import l1vhbl.H8UuVVi;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements XR9Xco {
    public final int aXYSYCVY;
    public final long eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final long ivfTYNl;
    public final long zDWsfFRp;

    public N1vNRFSd(RFQ3AA8 rfq3aa8, int i10, long j10, long j11) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = i10;
        this.eLbhX59K = j10;
        long j12 = (j11 - j10) / ((long) rfq3aa8.ivfTYNl);
        this.zDWsfFRp = j12;
        this.ivfTYNl = eszJ2B0a(j12);
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        long jRJCQt16 = YcaGN.rJCQt16((((long) this.eszJ2B0a.eLbhX59K) * j10) / (((long) this.aXYSYCVY) * 1000000), 0L, this.zDWsfFRp - 1);
        long j11 = this.eLbhX59K + (((long) this.eszJ2B0a.ivfTYNl) * jRJCQt16);
        long jEszJ2B0a = eszJ2B0a(jRJCQt16);
        H8UuVVi h8UuVVi = new H8UuVVi(jEszJ2B0a, j11);
        if (jEszJ2B0a >= j10 || jRJCQt16 == this.zDWsfFRp - 1) {
            return new XR9Xco.MY3jR(h8UuVVi);
        }
        long j12 = jRJCQt16 + 1;
        return new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(eszJ2B0a(j12), this.eLbhX59K + (((long) this.eszJ2B0a.ivfTYNl) * j12)));
    }

    public final long eszJ2B0a(long j10) {
        return YcaGN.nZaGFW(j10 * ((long) this.aXYSYCVY), 1000000L, this.eszJ2B0a.eLbhX59K);
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.ivfTYNl;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }
}
