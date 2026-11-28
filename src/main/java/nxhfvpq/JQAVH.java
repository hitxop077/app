package nxhfvpq;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import rygu31.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JQAVH extends N1vNRFSd implements HicDZW {
    public N1vNRFSd[] rxiMtKDl = new N1vNRFSd[4];
    public int jQ1un5PA = 0;

    @Override // nxhfvpq.HicDZW
    public void aXYSYCVY() {
        this.jQ1un5PA = 0;
        Arrays.fill(this.rxiMtKDl, (Object) null);
    }

    @Override // nxhfvpq.HicDZW
    public void eLbhX59K(N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == this || n1vNRFSd == null) {
            return;
        }
        int i10 = this.jQ1un5PA + 1;
        N1vNRFSd[] n1vNRFSdArr = this.rxiMtKDl;
        if (i10 > n1vNRFSdArr.length) {
            this.rxiMtKDl = (N1vNRFSd[]) Arrays.copyOf(n1vNRFSdArr, n1vNRFSdArr.length * 2);
        }
        N1vNRFSd[] n1vNRFSdArr2 = this.rxiMtKDl;
        int i11 = this.jQ1un5PA;
        n1vNRFSdArr2[i11] = n1vNRFSd;
        this.jQ1un5PA = i11 + 1;
    }

    public int jAMNa31d(int i10) {
        int i11;
        int i12;
        for (int i13 = 0; i13 < this.jQ1un5PA; i13++) {
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[i13];
            if (i10 == 0 && (i12 = n1vNRFSd.sxIF4R1) != -1) {
                return i12;
            }
            if (i10 == 1 && (i11 = n1vNRFSd.hFmLjv) != -1) {
                return i11;
            }
        }
        return -1;
    }

    public void owktvLvb(ArrayList arrayList, int i10, U080F u080f) {
        for (int i11 = 0; i11 < this.jQ1un5PA; i11++) {
            u080f.eszJ2B0a(this.rxiMtKDl[i11]);
        }
        for (int i12 = 0; i12 < this.jQ1un5PA; i12++) {
            rygu31.HicDZW.eszJ2B0a(this.rxiMtKDl[i12], i10, arrayList, u080f);
        }
    }

    @Override // nxhfvpq.N1vNRFSd
    public void uYRSwDm(N1vNRFSd n1vNRFSd, HashMap map) {
        super.uYRSwDm(n1vNRFSd, map);
        JQAVH jqavh = (JQAVH) n1vNRFSd;
        this.jQ1un5PA = 0;
        int i10 = jqavh.jQ1un5PA;
        for (int i11 = 0; i11 < i10; i11++) {
            eLbhX59K((N1vNRFSd) map.get(jqavh.rxiMtKDl[i11]));
        }
    }

    @Override // nxhfvpq.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
    }
}
