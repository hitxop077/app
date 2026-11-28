package Hr;

import Or.O0DWnU;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.N1vNRFSd;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends MY3jR {
    public AAnYcst(N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        if (n1vNRFSd.eszJ2B0a() != 16) {
            throw new IllegalArgumentException("base cipher needs to be 128 bits");
        }
        if (U080F.zDWsfFRp("org.bouncycastle.fpe.disable") || U080F.zDWsfFRp("org.bouncycastle.fpe.disable_ff1")) {
            throw new UnsupportedOperationException("FF1 encryption disabled");
        }
    }

    @Override // Hr.MY3jR
    public int aXYSYCVY(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrIvfTYNl;
        if (this.eLbhX59K.aXYSYCVY() > 256) {
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            bArrIvfTYNl = MY3jR.osx7Pl0E(LNd998w.osx7Pl0E(n1vNRFSd, null, this.eLbhX59K.zDWsfFRp(), MY3jR.dUI84(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            i13 = i11;
            bArrIvfTYNl = LNd998w.ivfTYNl(n1vNRFSd2, null, this.eLbhX59K.zDWsfFRp(), bArr, i10, i13);
        }
        System.arraycopy(bArrIvfTYNl, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // Hr.MY3jR
    public String eLbhX59K() {
        return "FF1";
    }

    @Override // Hr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrEszJ2B0a;
        if (this.eLbhX59K.aXYSYCVY() > 256) {
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            bArrEszJ2B0a = MY3jR.osx7Pl0E(LNd998w.aXYSYCVY(n1vNRFSd, null, this.eLbhX59K.zDWsfFRp(), MY3jR.dUI84(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            i13 = i11;
            bArrEszJ2B0a = LNd998w.eszJ2B0a(n1vNRFSd2, null, this.eLbhX59K.zDWsfFRp(), bArr, i10, i13);
        }
        System.arraycopy(bArrEszJ2B0a, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // Hr.MY3jR
    public void zDWsfFRp(boolean z10, JQAVH jqavh) {
        this.aXYSYCVY = z10;
        O0DWnU o0DWnU = (O0DWnU) jqavh;
        this.eLbhX59K = o0DWnU;
        this.eszJ2B0a.init(!o0DWnU.ivfTYNl(), this.eLbhX59K.eszJ2B0a());
    }
}
