package p432o1;

import com.google.zxing.GU39Hcg;
import com.google.zxing.MY3jR;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.VI3TfJlk;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r extends LksRT6 {
    public final LksRT6 rjljd6i = new HicDZW();

    public static VI3TfJlk jAM6dcNA(VI3TfJlk vI3TfJlk) throws GU39Hcg {
        String strOsx7Pl0E = vI3TfJlk.osx7Pl0E();
        if (strOsx7Pl0E.charAt(0) != '0') {
            throw GU39Hcg.getFormatInstance();
        }
        VI3TfJlk vI3TfJlk2 = new VI3TfJlk(strOsx7Pl0E.substring(1), null, vI3TfJlk.ivfTYNl(), MY3jR.UPC_A);
        if (vI3TfJlk.zDWsfFRp() != null) {
            vI3TfJlk2.dUI84(vI3TfJlk.zDWsfFRp());
        }
        return vI3TfJlk2;
    }

    @Override // p432o1.LksRT6, p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, p095d1.MY3jR mY3jR, Map map) {
        return jAM6dcNA(this.rjljd6i.aXYSYCVY(i10, mY3jR, map));
    }

    @Override // p432o1.NUIvmoc, com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(RFQ3AA8 rfq3aa8, Map map) {
        return jAM6dcNA(this.rjljd6i.eszJ2B0a(rfq3aa8, map));
    }

    @Override // p432o1.LksRT6
    public MY3jR mTWLV() {
        return MY3jR.UPC_A;
    }

    @Override // p432o1.LksRT6
    public VI3TfJlk q1ORKN(int i10, p095d1.MY3jR mY3jR, int[] iArr, Map map) {
        return jAM6dcNA(this.rjljd6i.q1ORKN(i10, mY3jR, iArr, map));
    }

    @Override // p432o1.LksRT6
    public int qLLw0g(p095d1.MY3jR mY3jR, int[] iArr, StringBuilder sb2) {
        return this.rjljd6i.qLLw0g(mY3jR, iArr, sb2);
    }
}
