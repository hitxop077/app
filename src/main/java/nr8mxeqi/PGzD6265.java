package nr8mxeqi;

import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.PxxW8Q1;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PGzD6265 {
    public final PxxW8Q1[] aXYSYCVY;
    public final Gyx10a[] eLbhX59K;
    public final int eszJ2B0a;
    public final Object ivfTYNl;
    public final Kb9URZ zDWsfFRp;

    public PGzD6265(PxxW8Q1[] pxxW8Q1Arr, Gyx10a[] gyx10aArr, Kb9URZ kb9URZ, Object obj) {
        this.aXYSYCVY = pxxW8Q1Arr;
        this.eLbhX59K = (Gyx10a[]) gyx10aArr.clone();
        this.zDWsfFRp = kb9URZ;
        this.ivfTYNl = obj;
        this.eszJ2B0a = pxxW8Q1Arr.length;
    }

    public boolean aXYSYCVY(PGzD6265 pGzD6265, int i10) {
        return pGzD6265 != null && YcaGN.eLbhX59K(this.aXYSYCVY[i10], pGzD6265.aXYSYCVY[i10]) && YcaGN.eLbhX59K(this.eLbhX59K[i10], pGzD6265.eLbhX59K[i10]);
    }

    public boolean eLbhX59K(int i10) {
        return this.aXYSYCVY[i10] != null;
    }

    public boolean eszJ2B0a(PGzD6265 pGzD6265) {
        if (pGzD6265 == null || pGzD6265.eLbhX59K.length != this.eLbhX59K.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.eLbhX59K.length; i10++) {
            if (!aXYSYCVY(pGzD6265, i10)) {
                return false;
            }
        }
        return true;
    }
}
