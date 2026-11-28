package j5fm6f;

import l1vhbl.H8UuVVi;
import l1vhbl.XR9Xco;
import t3jmd7k.AXWzg4r;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements W7Cnq5 {
    public final AXWzg4r aXYSYCVY;
    public final AXWzg4r eLbhX59K;
    public final long eszJ2B0a;
    public long zDWsfFRp;

    public AAnYcst(long j10, long j11, long j12) {
        this.zDWsfFRp = j10;
        this.eszJ2B0a = j12;
        AXWzg4r aXWzg4r = new AXWzg4r();
        this.aXYSYCVY = aXWzg4r;
        AXWzg4r aXWzg4r2 = new AXWzg4r();
        this.eLbhX59K = aXWzg4r2;
        aXWzg4r.eszJ2B0a(0L);
        aXWzg4r2.eszJ2B0a(j11);
    }

    public void aXYSYCVY(long j10, long j11) {
        if (eszJ2B0a(j10)) {
            return;
        }
        this.aXYSYCVY.eszJ2B0a(j10);
        this.eLbhX59K.eszJ2B0a(j11);
    }

    @Override // j5fm6f.W7Cnq5
    public long dUI84() {
        return this.eszJ2B0a;
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        int iDUI84 = YcaGN.dUI84(this.aXYSYCVY, j10, true, true);
        H8UuVVi h8UuVVi = new H8UuVVi(this.aXYSYCVY.aXYSYCVY(iDUI84), this.eLbhX59K.aXYSYCVY(iDUI84));
        if (h8UuVVi.eszJ2B0a == j10 || iDUI84 == this.aXYSYCVY.eLbhX59K() - 1) {
            return new XR9Xco.MY3jR(h8UuVVi);
        }
        int i10 = iDUI84 + 1;
        return new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(this.aXYSYCVY.aXYSYCVY(i10), this.eLbhX59K.aXYSYCVY(i10)));
    }

    public boolean eszJ2B0a(long j10) {
        AXWzg4r aXWzg4r = this.aXYSYCVY;
        return j10 - aXWzg4r.aXYSYCVY(aXWzg4r.eLbhX59K() - 1) < 100000;
    }

    public void ivfTYNl(long j10) {
        this.zDWsfFRp = j10;
    }

    @Override // j5fm6f.W7Cnq5
    public long oZ7qYn(long j10) {
        return this.aXYSYCVY.aXYSYCVY(YcaGN.dUI84(this.eLbhX59K, j10, true, true));
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.zDWsfFRp;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }
}
