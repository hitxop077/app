package u60zgr;

import l1vhbl.HicDZW;
import l1vhbl.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends NUIvmoc {
    public final long aXYSYCVY;

    public RFQ3AA8(HicDZW hicDZW, long j10) {
        super(hicDZW);
        t3jmd7k.MY3jR.eszJ2B0a(hicDZW.getPosition() >= j10);
        this.aXYSYCVY = j10;
    }

    @Override // l1vhbl.NUIvmoc, l1vhbl.HicDZW
    public long getLength() {
        return super.getLength() - this.aXYSYCVY;
    }

    @Override // l1vhbl.NUIvmoc, l1vhbl.HicDZW
    public long getPosition() {
        return super.getPosition() - this.aXYSYCVY;
    }

    @Override // l1vhbl.NUIvmoc, l1vhbl.HicDZW
    public long qLLw0g() {
        return super.qLLw0g() - this.aXYSYCVY;
    }
}
