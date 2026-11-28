package Hr;

import Or.O0DWnU;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.N1vNRFSd;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends MY3jR {
    public RFQ3AA8(N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        if (n1vNRFSd.eszJ2B0a() != 16) {
            throw new IllegalArgumentException("base cipher needs to be 128 bits");
        }
        if (U080F.zDWsfFRp("org.bouncycastle.fpe.disable")) {
            throw new UnsupportedOperationException("FPE disabled");
        }
    }

    @Override // Hr.MY3jR
    public int aXYSYCVY(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrDUI84;
        if (this.eLbhX59K.aXYSYCVY() > 256) {
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            bArrDUI84 = MY3jR.osx7Pl0E(LNd998w.oZ7qYn(n1vNRFSd, null, this.eLbhX59K.zDWsfFRp(), MY3jR.dUI84(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            i13 = i11;
            bArrDUI84 = LNd998w.dUI84(n1vNRFSd2, null, this.eLbhX59K.zDWsfFRp(), bArr, i10, i13);
        }
        System.arraycopy(bArrDUI84, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // Hr.MY3jR
    public String eLbhX59K() {
        return "FF3-1";
    }

    @Override // Hr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrELbhX59K;
        if (this.eLbhX59K.aXYSYCVY() > 256) {
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            bArrELbhX59K = MY3jR.osx7Pl0E(LNd998w.zDWsfFRp(n1vNRFSd, null, this.eLbhX59K.zDWsfFRp(), MY3jR.dUI84(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
            this.eLbhX59K.eLbhX59K();
            i13 = i11;
            bArrELbhX59K = LNd998w.eLbhX59K(n1vNRFSd2, null, this.eLbhX59K.zDWsfFRp(), bArr, i10, i13);
        }
        System.arraycopy(bArrELbhX59K, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // Hr.MY3jR
    public void zDWsfFRp(boolean z10, JQAVH jqavh) {
        this.aXYSYCVY = z10;
        O0DWnU o0DWnU = (O0DWnU) jqavh;
        this.eLbhX59K = o0DWnU;
        this.eszJ2B0a.init(!o0DWnU.ivfTYNl(), this.eLbhX59K.eszJ2B0a().zDWsfFRp());
        if (this.eLbhX59K.zDWsfFRp().length != 7) {
            throw new IllegalArgumentException("tweak should be 56 bits");
        }
    }
}
