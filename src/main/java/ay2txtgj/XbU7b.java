package ay2txtgj;

import java.util.ArrayList;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b implements SFMiYa {
    public final ArrayList aXYSYCVY = new ArrayList(1);
    public int eLbhX59K;
    public final boolean eszJ2B0a;
    public NUIvmoc zDWsfFRp;

    public XbU7b(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public final void jAM6dcNA(NUIvmoc nUIvmoc) {
        this.zDWsfFRp = nUIvmoc;
        for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
            ((I1KGSb0S) this.aXYSYCVY.get(i10)).ivfTYNl(this, nUIvmoc, this.eszJ2B0a);
        }
    }

    public final void mTWLV() {
        NUIvmoc nUIvmoc = (NUIvmoc) YcaGN.zPJpxWz(this.zDWsfFRp);
        for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
            ((I1KGSb0S) this.aXYSYCVY.get(i10)).aXYSYCVY(this, nUIvmoc, this.eszJ2B0a);
        }
        this.zDWsfFRp = null;
    }

    public final void rJCQt16(NUIvmoc nUIvmoc) {
        for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
            ((I1KGSb0S) this.aXYSYCVY.get(i10)).zDWsfFRp(this, nUIvmoc, this.eszJ2B0a);
        }
    }

    public final void yxejkub(int i10) {
        NUIvmoc nUIvmoc = (NUIvmoc) YcaGN.zPJpxWz(this.zDWsfFRp);
        for (int i11 = 0; i11 < this.eLbhX59K; i11++) {
            ((I1KGSb0S) this.aXYSYCVY.get(i11)).eszJ2B0a(this, nUIvmoc, this.eszJ2B0a, i10);
        }
    }

    @Override // ay2txtgj.SFMiYa
    public final void zDWsfFRp(I1KGSb0S i1KGSb0S) {
        t3jmd7k.MY3jR.ivfTYNl(i1KGSb0S);
        if (this.aXYSYCVY.contains(i1KGSb0S)) {
            return;
        }
        this.aXYSYCVY.add(i1KGSb0S);
        this.eLbhX59K++;
    }
}
